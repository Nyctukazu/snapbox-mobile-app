package com.example.snapboxmobileapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

data class AssetListItem(
    val id: Long,
    val name: String,
    val labelCode: String?,
    val status: AssetStatus,
    val condition: AssetCondition,
    val location: String?,
    val categoryName: String?,
    val holderName: String?,
    val photoUri: String?
)
@Dao
interface AssetDao {
    // View / Check in / Check out / Verify all start with a lookup
    @Query("SELECT * FROM assets WHERE labelCode = :code AND isArchived = 0")
    suspend fun findByLabel(code: String): AssetEntity?

    @Query("SELECT * FROM assets WHERE isArchived = 0 ORDER BY unitNumber")
    fun observeAll(): Flow<List<AssetEntity>>

    @Query("SELECT * FROM assets WHERE id = :assetId LIMIT 1")
    fun observeAsset(assetId: Long): Flow<AssetEntity?>

    @Query("SELECT * FROM assets WHERE id = :id")
    suspend fun getById(id: Long): AssetEntity?

    @Query("SELECT * FROM assets WHERE id = :id")
    fun observeById(id: Long): Flow<AssetEntity?>

    @Upsert suspend fun upsert(asset: AssetEntity): Long

    // Encode: link a scanned label to an asset
    @Query("UPDATE assets SET labelCode = :code WHERE id = :assetId")
    suspend fun linkLabel(assetId: Long, code: String)

    // Verify
    @Query("UPDATE assets SET lastVerifiedAt = :time WHERE id = :assetId")
    suspend fun markVerified(assetId: Long, time: Long = System.currentTimeMillis())

    @Query("UPDATE assets SET status = :status WHERE id = :assetId")
    suspend fun setStatus(assetId: Long, status: AssetStatus)

    @Query("""
    SELECT a.id, a.name, a.labelCode, a.status, a.condition, a.location, a.photoUri,
           c.name AS categoryName,
           (h.firstName || ' ' || h.lastName) AS holderName
    FROM assets a
    LEFT JOIN categories c ON c.id = a.categoryId
    LEFT JOIN assignments s ON s.assetId = a.id AND s.returnedAt IS NULL
    LEFT JOIN holders h ON h.id = s.holderId
    WHERE a.isArchived = 0
    ORDER BY a.name
""")
    fun observeListItems(): Flow<List<AssetListItem>>

    data class UsedLabelRow(val labelCode: String, val name: String)

    @Query("SELECT labelCode, name FROM assets WHERE labelCode IS NOT NULL")
    fun observeUsedLabels(): Flow<List<UsedLabelRow>>
}
data class AssetAssignmentDetail(
    val id: Long,
    val holderId: Long,
    val holderFirstName: String,
    val holderLastName: String,
    val assignedAt: Long,
    val dueDate: Long?,
    val returnedAt: Long?,
    val returnCondition: AssetCondition?
)

data class ActiveAssignmentDetails(
    val id: Long,
    val assignedAt: Long,
    val dueDate: Long?,
    val note: String?,
    val holderId: Long,
    val firstName: String,
    val lastName: String,
    val ministry: String?,
    val email: String?,
    val contactNumber: String?
)

data class PastAssignmentItem(
    val id: Long,
    val assignedAt: Long,
    val returnedAt: Long?,
    val returnCondition: AssetCondition?,
    val holderId: Long,
    val holderName: String
)

@Dao
interface AssignmentDao {
    @Insert suspend fun insert(a: AssignmentEntity): Long

    @Query("""SELECT s.id, h.id AS holderId, h.firstName AS holderFirstName,
        h.lastName AS holderLastName, s.assignedAt, s.dueDate, s.returnedAt, s.returnCondition
        FROM assignments s JOIN holders h ON h.id = s.holderId
        WHERE s.assetId = :assetId ORDER BY s.assignedAt DESC""")
    fun observeAssetAssignments(assetId: Long): Flow<List<AssetAssignmentDetail>>

    @Query("SELECT * FROM assignments WHERE assetId = :assetId AND returnedAt IS NULL LIMIT 1")
    suspend fun openAssignmentFor(assetId: Long): AssignmentEntity?

    @Query("""
        SELECT s.id, s.assignedAt, s.dueDate, s.note,
               h.id AS holderId, h.firstName, h.lastName, h.ministry, h.email, h.contactNumber
        FROM assignments s
        JOIN holders h ON h.id = s.holderId
        WHERE s.assetId = :assetId AND s.returnedAt IS NULL
        LIMIT 1
    """)
    suspend fun getActiveAssignmentDetails(assetId: Long): ActiveAssignmentDetails?

    @Query("""
    SELECT s.id, s.assignedAt, s.dueDate, s.note,
           h.id AS holderId, h.firstName, h.lastName, h.ministry, h.email, h.contactNumber
    FROM assignments s
    JOIN holders h ON h.id = s.holderId
    WHERE s.assetId = :assetId AND s.returnedAt IS NULL
    LIMIT 1
    """)
    fun observeActiveAssignmentDetails(assetId: Long): Flow<ActiveAssignmentDetails?>

    @Query("""
        SELECT s.id, s.assignedAt, s.returnedAt, s.returnCondition, h.id AS holderId,
               (h.firstName || ' ' || h.lastName) AS holderName
        FROM assignments s
        JOIN holders h ON h.id = s.holderId
        WHERE s.assetId = :assetId AND s.returnedAt IS NOT NULL
        ORDER BY s.returnedAt DESC
    """)
    fun observePastAssignments(assetId: Long): Flow<List<PastAssignmentItem>>

    @Query("""UPDATE assignments SET returnedAt = :time, returnCondition = :condition
              WHERE id = :id""")
    suspend fun close(id: Long, time: Long, condition: AssetCondition)

    @Query("""
        SELECT s.id AS assignmentId, a.id AS assetId, a.name AS assetName, a.labelCode,
               s.assignedAt, s.dueDate, a.condition
        FROM assignments s
        JOIN assets a ON a.id = s.assetId
        WHERE s.holderId = :holderId AND s.returnedAt IS NULL
        ORDER BY s.assignedAt DESC
    """)
    fun observeHoldingAssetsForHolder(holderId: Long): Flow<List<CustodianHoldingItem>>

    @Query("""
        SELECT s.id AS assignmentId, a.id AS assetId, a.name AS assetName,
               s.assignedAt, s.returnedAt, s.returnCondition
        FROM assignments s
        JOIN assets a ON a.id = s.assetId
        WHERE s.holderId = :holderId AND s.returnedAt IS NOT NULL
        ORDER BY s.returnedAt DESC
    """)
    fun observePastAssetsForHolder(holderId: Long): Flow<List<CustodianPastItem>>

    @Query("""
        SELECT COUNT(*) FROM assignments
        WHERE holderId = :holderId AND returnedAt IS NOT NULL
    """)
    fun observeReturnedCountForHolder(holderId: Long): Flow<Int>
}

data class CustodianHoldingItem(
    val assignmentId: Long,
    val assetId: Long,
    val assetName: String,
    val labelCode: String?,
    val assignedAt: Long,
    val dueDate: Long?,
    val condition: AssetCondition
)

data class CustodianPastItem(
    val assignmentId: Long,
    val assetId: Long,
    val assetName: String,
    val assignedAt: Long,
    val returnedAt: Long?,
    val returnCondition: AssetCondition?
)

@Dao
interface RepairLogDao {
    @Query("SELECT * FROM repair_logs WHERE assetId = :assetId ORDER BY reportedAt DESC")
    fun observeRepairLogs(assetId: Long): Flow<List<RepairLogEntity>>

    @Upsert suspend fun upsert(log: RepairLogEntity): Long
}

data class HolderAssetItem(
    val assetId: Long,
    val name: String,
    val labelCode: String?,
    val assignedAt: Long,
    val dueDate: Long?,
    val returnedAt: Long?,
    val condition: AssetCondition
)

data class HolderListItem(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val email: String?,
    val ministry: String?,
    val contactNumber: String?,
    val assetCount: Int
)

@Dao
interface HolderDao {
    @Query("""
        SELECT h.id, h.firstName, h.lastName, h.email, h.ministry, h.contactNumber,
               (SELECT COUNT(*) FROM assignments s WHERE s.holderId = h.id AND s.returnedAt IS NULL) AS assetCount
        FROM holders h
        ORDER BY h.lastName, h.firstName
    """)
    fun observeHolders(): Flow<List<HolderListItem>>

    @Query("SELECT * FROM holders WHERE id = :id")
    fun observeById(id: Long): Flow<HolderEntity?>

    @Query("SELECT * FROM holders WHERE id = :id")
    suspend fun getById(id: Long): HolderEntity?

    @Upsert suspend fun upsert(holder: HolderEntity): Long

    @Query("SELECT * FROM holders WHERE id = :holderId LIMIT 1")
    fun observeHolder(holderId: Long): Flow<HolderEntity?>

    @Query("""
        SELECT a.id AS assetId, a.name AS name, a.labelCode AS labelCode,
               s.assignedAt AS assignedAt, s.dueDate AS dueDate,
               s.returnedAt AS returnedAt, COALESCE(s.returnCondition, a.condition) AS condition
        FROM assignments s JOIN assets a ON a.id = s.assetId
        WHERE s.holderId = :holderId
        ORDER BY CASE WHEN s.returnedAt IS NULL THEN 0 ELSE 1 END, s.assignedAt DESC
    """)
    fun observeHolderAssets(holderId: Long): Flow<List<HolderAssetItem>>

    @Query("SELECT COUNT(*) FROM holders")
    suspend fun getCount(): Int
}

@Dao
interface CategoryDao {
    @Upsert suspend fun upsert(category: CategoryEntity): Long
    @Query("SELECT * FROM categories ORDER BY name")
    fun observeCategories(): Flow<List<CategoryEntity>>
}

@Dao
interface RepairDao {
    @Query("SELECT * FROM repair_logs WHERE assetId = :assetId ORDER BY reportedAt DESC")
    fun observeRepairs(assetId: Long): Flow<List<RepairLogEntity>>

    @Insert
    suspend fun insert(repair: RepairLogEntity): Long
}

data class ActivityListItem(
    val id: Long,
    val type: ActivityType,
    val title: String,
    val occurredAt: Long,
    val note: String?,
    val assetId: Long?,
    val assetName: String?,
    val assetLabelCode: String?,
    val assetStatus: AssetStatus?,
    val assetCondition: AssetCondition?,
    val assetLocation: String?,
    val assetCategoryName: String?,
    val holderId: Long?,
    val holderFirstName: String?,
    val holderLastName: String?,
    val holderEmail: String?,
    val holderMinistry: String?,
    val holderContactNumber: String?,
    val holderAssetCount: Int?
)

@Dao
interface ActivityDao {
    @Query("""
        SELECT act.id, act.type, act.title, act.occurredAt, act.note,
               a.id AS assetId, a.name AS assetName, a.labelCode AS assetLabelCode,
               a.status AS assetStatus, a.condition AS assetCondition, a.location AS assetLocation,
               c.name AS assetCategoryName,
               h.id AS holderId, h.firstName AS holderFirstName, h.lastName AS holderLastName,
               h.email AS holderEmail, h.ministry AS holderMinistry, h.contactNumber AS holderContactNumber,
               (SELECT COUNT(*) FROM assignments s WHERE s.holderId = h.id AND s.returnedAt IS NULL) AS holderAssetCount
        FROM activities act
        LEFT JOIN assets a ON a.id = act.assetId
        LEFT JOIN categories c ON c.id = a.categoryId
        LEFT JOIN holders h ON h.id = act.holderId
        ORDER BY act.occurredAt DESC, act.id DESC
    """)
    fun observeActivities(): Flow<List<ActivityListItem>>

    @Insert
    suspend fun insert(activity: ActivityEntity): Long

    @Query("SELECT * FROM activities WHERE assetId = :assetId ORDER BY occurredAt DESC, id DESC")
    fun observeAssetActivities(assetId: Long): Flow<List<ActivityEntity>>

    @Query("SELECT COUNT(*) FROM activities")
    suspend fun getCount(): Int
}