package com.example.snapboxmobileapp.data

import androidx.room.withTransaction
import com.example.snapboxmobileapp.data.local.ActivityEntity
import com.example.snapboxmobileapp.data.local.ActivityType
import com.example.snapboxmobileapp.data.local.AppDatabase
import com.example.snapboxmobileapp.data.local.AssetCondition
import com.example.snapboxmobileapp.data.local.AssetStatus
import com.example.snapboxmobileapp.data.local.AssignmentEntity

class AssetRepository(private val db: AppDatabase) {
    suspend fun checkOut(assetId: Long, holderId: Long, dueDate: Long?, note: String?) =
        db.withTransaction {
            val now = System.currentTimeMillis()
            db.assignmentDao().insert(
                AssignmentEntity(
                    assetId = assetId,
                    holderId = holderId,
                    assignedAt = now,
                    dueDate = dueDate,
                    note = note
                )
            )
            db.assetDao().setStatus(assetId, AssetStatus.CHECKED_OUT)
            db.activityDao().insert(
                ActivityEntity(
                    type = ActivityType.CHECKED_OUT,
                    title = "CHECKED OUT AN ASSET",
                    assetId = assetId,
                    holderId = holderId,
                    occurredAt = now,
                    note = note
                )
            )
        }

    suspend fun checkIn(assetId: Long, condition: AssetCondition) =
        db.withTransaction {
            val now = System.currentTimeMillis()
            val openAssignment = db.assignmentDao().openAssignmentFor(assetId)
            openAssignment?.let {
                db.assignmentDao().close(it.id, now, condition)
            }
            db.assetDao().setStatus(assetId, AssetStatus.AVAILABLE)
            db.activityDao().insert(
                ActivityEntity(
                    type = ActivityType.CHECKED_IN,
                    title = "CHECKED IN AN ASSET",
                    assetId = assetId,
                    holderId = openAssignment?.holderId,
                    occurredAt = now
                )
            )
        }
}