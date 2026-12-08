package com.example.snapboxmobileapp.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.snapboxmobileapp.data.local.AssignmentDao
import com.example.snapboxmobileapp.data.local.CustodianHoldingItem
import com.example.snapboxmobileapp.data.local.CustodianPastItem
import com.example.snapboxmobileapp.data.local.HolderDao
import com.example.snapboxmobileapp.data.local.HolderEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CustodianDetailUiState(
    val holder: HolderEntity? = null,
    val holdingAssets: List<CustodianHoldingItem> = emptyList(),
    val pastAssets: List<CustodianPastItem> = emptyList(),
    val returnedCount: Int = 0,
    val isEditing: Boolean = false,
    val isLoading: Boolean = true
) {
    val holdingCount: Int get() = holdingAssets.size
    val overdueAssets: List<CustodianHoldingItem>
        get() = holdingAssets.filter { it.dueDate != null && it.dueDate < System.currentTimeMillis() }
    val overdueCount: Int get() = overdueAssets.size
    val totalPastCount: Int get() = returnedCount
}

class CustodianDetailViewModel(
    val holderId: Long,
    private val holderDao: HolderDao,
    private val assignmentDao: AssignmentDao
) : ViewModel() {

    private val isEditingFlow = MutableStateFlow(false)

    val uiState: StateFlow<CustodianDetailUiState> = combine(
        holderDao.observeById(holderId),
        assignmentDao.observeHoldingAssetsForHolder(holderId),
        assignmentDao.observePastAssetsForHolder(holderId),
        assignmentDao.observeReturnedCountForHolder(holderId),
        isEditingFlow
    ) { holder, holding, past, returnedCount, isEditing ->
        CustodianDetailUiState(
            holder = holder,
            holdingAssets = holding,
            pastAssets = past,
            returnedCount = returnedCount,
            isEditing = isEditing,
            isLoading = false
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CustodianDetailUiState())

    fun setEditing(editing: Boolean) {
        isEditingFlow.value = editing
    }

    fun saveHolder(updated: HolderEntity) {
        viewModelScope.launch {
            holderDao.upsert(updated)
            isEditingFlow.value = false
        }
    }
}
