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


@Dao
interface AssignmentDao {
    @Insert suspend fun insert(a: AssignmentEntity): Long

    @Query("SELECT * FROM assignments WHERE assetId = :assetId AND returnedAt IS NULL LIMIT 1")
    suspend fun openAssignmentFor(assetId: Long): AssignmentEntity?

    @Query("""UPDATE assignments SET returnedAt = :time, returnCondition = :condition
              WHERE id = :id""")
    suspend fun close(id: Long, time: Long, condition: AssetCondition)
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

    @Upsert suspend fun upsert(holder: HolderEntity): Long

    @Query("SELECT COUNT(*) FROM holders")
    suspend fun getCount(): Int
}

@Dao
interface CategoryDao {
    @Upsert suspend fun upsert(category: CategoryEntity): Long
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

    @Query("SELECT COUNT(*) FROM activities")
    suspend fun getCount(): Int
}