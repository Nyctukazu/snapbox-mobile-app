package com.example.snapboxmobileapp.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.withTransaction
import com.example.snapboxmobileapp.data.AssetRepository
import com.example.snapboxmobileapp.data.local.*
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

 data class AssetDetailState(
    val asset: AssetEntity? = null,
    val categories: List<CategoryEntity> = emptyList(),
    val assignments: List<AssetAssignmentDetail> = emptyList(),
    val repairs: List<RepairLogEntity> = emptyList(),
    val activities: List<ActivityEntity> = emptyList()
)

class AssetDetailViewModel(
    private val assetId: Long,
    private val db: AppDatabase
) : ViewModel() {
    val state: StateFlow<AssetDetailState> = combine(
        db.assetDao().observeAsset(assetId),
        db.categoryDao().observeCategories(),
        db.assignmentDao().observeAssetAssignments(assetId),
        db.repairDao().observeRepairs(assetId),
        db.activityDao().observeAssetActivities(assetId)
    ) { asset, categories, assignments, repairs, activities ->
        AssetDetailState(asset, categories, assignments, repairs, activities)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AssetDetailState())

    fun save(asset: AssetEntity, onSaved: () -> Unit) {
        viewModelScope.launch { db.assetDao().upsert(asset); onSaved() }
    }

    fun verify() {
        viewModelScope.launch {
            db.withTransaction {
                db.assetDao().markVerified(assetId)
                db.activityDao().insert(ActivityEntity(
                    type = ActivityType.VERIFIED_ASSET,
                    title = "VERIFIED ASSET",
                    assetId = assetId
                ))
            }
        }
    }

    fun checkIn() {
        viewModelScope.launch { AssetRepository(db).checkIn(assetId, state.value.asset?.condition ?: AssetCondition.GOOD) }
    }

    fun reportProblem(issue: String) {
        if (issue.isBlank()) return
        viewModelScope.launch {
            db.withTransaction {
                db.repairDao().insert(RepairLogEntity(assetId = assetId, issue = issue.trim()))
                db.activityDao().insert(ActivityEntity(
                    type = ActivityType.REPORTED_PROBLEM,
                    title = "REPORTED A PROBLEM",
                    assetId = assetId,
                    note = issue.trim()
                ))
            }
        }
    }
}
