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
    val holderName: String?
)
@Dao
interface AssetDao {
    // View / Check in / Check out / Verify all start with a lookup
    @Query("SELECT * FROM assets WHERE labelCode = :code AND isArchived = 0")
    suspend fun findByLabel(code: String): AssetEntity?

    @Query("SELECT * FROM assets WHERE isArchived = 0 ORDER BY unitNumber")
    fun observeAll(): Flow<List<AssetEntity>>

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
    SELECT a.id, a.name, a.labelCode, a.status, a.condition, a.location,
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
}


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

    @Query("SELECT COUNT(*) FROM holders")
    suspend fun getCount(): Int
}

@Dao
interface CategoryDao {
    @Upsert suspend fun upsert(category: CategoryEntity): Long
}