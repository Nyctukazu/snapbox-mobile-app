package com.example.snapboxmobileapp.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
enum class AssetStatus { AVAILABLE, CHECKED_OUT, STORED, UNUSABLE }
enum class AssetCondition { GOOD, FAIR, NEEDS_REPAIR, DAMAGED }

@Entity(tableName = "categories", indices = [Index("name", unique = true)])
data class CategoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val description: String? = null
)

@Entity(
    tableName = "assets",
    foreignKeys = [ForeignKey(
        entity = CategoryEntity::class,
        parentColumns = ["id"], childColumns = ["categoryId"],
        onDelete = ForeignKey.SET_NULL
    )],
    indices = [Index("labelCode", unique = true), Index("categoryId")]
)
data class AssetEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String = "",
    val labelCode: String? = null,          // set by Encode mode, e.g. "SAM-00123"
    val unitNumber: String,
    val categoryId: Long? = null,
    val model: String? = null,
    val serialNumber: String? = null,
    val oldTagNumber: String? = null,
    val status: AssetStatus = AssetStatus.AVAILABLE,
    val condition: AssetCondition = AssetCondition.GOOD,
    val location: String? = null,
    val isArchived: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val lastVerifiedAt: Long? = null,       // set by Verify mode
    val warrantyExpiry: Long? = null,
    val photoUri: String? = null
)

@Entity(tableName = "holders")
data class HolderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val firstName: String,
    val lastName: String,
    val ministry: String? = null,
    val contactNumber: String? = null,
    val email: String? = null,
    val photoUri: String? = null
)

@Entity(
    tableName = "assignments",
    foreignKeys = [
        ForeignKey(AssetEntity::class, ["id"], ["assetId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(HolderEntity::class, ["id"], ["holderId"], onDelete = ForeignKey.RESTRICT)
    ],
    indices = [Index("assetId"), Index("holderId")]
)
data class AssignmentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val assetId: Long,
    val holderId: Long,
    val assignedAt: Long = System.currentTimeMillis(),
    val dueDate: Long? = null,              // "return date" in your Check out form
    val returnedAt: Long? = null,           // null = still checked out
    val returnCondition: AssetCondition? = null,
    val note: String? = null
)

@Entity(
    tableName = "repair_logs",
    foreignKeys = [ForeignKey(AssetEntity::class, ["id"], ["assetId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index("assetId")]
)
data class RepairLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val assetId: Long,
    val issue: String,
    val reportedAt: Long = System.currentTimeMillis(),
    val repairedAt: Long? = null
)

enum class ActivityType {
    LOG_IN,
    ENCODED_ASSET,
    ADDED_CUSTODIAN,
    CHECKED_OUT,
    CHECKED_IN,
    VERIFIED_ASSET,
    REPAIRED_ASSET,
    REPORTED_PROBLEM
}

@Entity(
    tableName = "activities",
    foreignKeys = [
        ForeignKey(AssetEntity::class, ["id"], ["assetId"], onDelete = ForeignKey.SET_NULL),
        ForeignKey(HolderEntity::class, ["id"], ["holderId"], onDelete = ForeignKey.SET_NULL)
    ],
    indices = [Index("assetId"), Index("holderId"), Index("occurredAt")]
)
data class ActivityEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val type: ActivityType,
    val title: String,
    val assetId: Long? = null,
    val holderId: Long? = null,
    val occurredAt: Long = System.currentTimeMillis(),
    val note: String? = null
)