package com.example.snapboxmobileapp.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.snapboxmobileapp.data.local.HolderAssetItem
import com.example.snapboxmobileapp.data.local.HolderDao
import com.example.snapboxmobileapp.data.local.HolderEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CustodianDetailState(
    val holder: HolderEntity? = null,
    val assets: List<HolderAssetItem> = emptyList()
)

class CustodianDetailViewModel(private val holderId: Long, private val dao: HolderDao) : ViewModel() {
    val state: StateFlow<CustodianDetailState> = combine(
        dao.observeHolder(holderId), dao.observeHolderAssets(holderId)
    ) { holder, assets -> CustodianDetailState(holder, assets) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CustodianDetailState())

    fun save(holder: HolderEntity, onSaved: () -> Unit) {
        viewModelScope.launch {
            dao.upsert(holder)
            onSaved()
        }
    }
}
