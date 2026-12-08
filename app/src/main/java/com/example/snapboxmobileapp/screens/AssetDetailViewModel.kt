package com.example.snapboxmobileapp.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.snapboxmobileapp.data.local.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class AssetDetailTab { CUSTODY, REPAIRS, ACTIVITY, LABEL }

data class AssetDetailUiState(
    val asset: AssetEntity? = null,
    val activeAssignment: ActiveAssignmentDetails? = null,
    val pastAssignments: List<PastAssignmentItem> = emptyList(),
    val repairLogs: List<RepairLogEntity> = emptyList(),
    val selectedTab: AssetDetailTab = AssetDetailTab.CUSTODY,
    val isEditing: Boolean = false
)

class AssetDetailViewModel(
    private val assetId: Long,
    private val assetDao: AssetDao,
    private val assignmentDao: AssignmentDao,
    private val repairLogDao: RepairLogDao
) : ViewModel() {

    private val selectedTab = MutableStateFlow(AssetDetailTab.CUSTODY)
    private val isEditing = MutableStateFlow(false)
    private val activeAssignment = MutableStateFlow<ActiveAssignmentDetails?>(null)

    init {
        viewModelScope.launch {
            activeAssignment.value = assignmentDao.getActiveAssignmentDetails(assetId)
        }
    }

    val uiState: StateFlow<AssetDetailUiState> = combine(
        assetDao.observeById(assetId),
        activeAssignment,
        assignmentDao.observePastAssignments(assetId),
        repairLogDao.observeRepairLogs(assetId),
        selectedTab
    ) { asset, active, past, repairs, tab ->
        AssetDetailUiState(
            asset = asset,
            activeAssignment = active,
            pastAssignments = past,
            repairLogs = repairs,
            selectedTab = tab
        )
    }.combine(isEditing) { state, editing ->
        state.copy(isEditing = editing)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AssetDetailUiState())

    fun selectTab(tab: AssetDetailTab) {
        selectedTab.value = tab
    }

    fun setEditing(editing: Boolean) {
        isEditing.value = editing
    }

    fun saveAsset(updated: AssetEntity) {
        viewModelScope.launch {
            assetDao.upsert(updated)
            isEditing.value = false
        }
    }

    fun verify() {
        viewModelScope.launch {
            assetDao.markVerified(assetId)
        }
    }
}
