package com.example.snapboxmobileapp.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.snapboxmobileapp.data.local.AssetDao
import com.example.snapboxmobileapp.data.local.AssetListItem
import com.example.snapboxmobileapp.data.local.AssetStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class InventoryUiState(
    val items: List<AssetListItem> = emptyList(),
    val total: Int = 0,
    val filter: AssetStatus? = null,      // null = All
    val searchQuery: String = "",
    val isSearchOpen: Boolean = false
) {
    val hasMore get() = items.size < total
}

class InventoryViewModel(dao: AssetDao) : ViewModel() {

    private val filter = MutableStateFlow<AssetStatus?>(null)
    private val searchQuery = MutableStateFlow("")
    private val isSearchOpen = MutableStateFlow(false)
    private val limit = MutableStateFlow(PAGE_SIZE)

    val uiState: StateFlow<InventoryUiState> =
        combine(dao.observeListItems(), filter, searchQuery, isSearchOpen, limit) { all, f, q, open, n ->
            val byFilter = if (f == null) all else all.filter { it.status == f }
            val query = q.trim()
            val filtered = if (query.isEmpty()) {
                byFilter
            } else {
                byFilter.filter { item ->
                    item.name.contains(query, ignoreCase = true) ||
                    (item.labelCode?.contains(query, ignoreCase = true) == true) ||
                    (item.holderName?.contains(query, ignoreCase = true) == true) ||
                    (item.location?.contains(query, ignoreCase = true) == true) ||
                    (item.categoryName?.contains(query, ignoreCase = true) == true)
                }
            }
            InventoryUiState(
                items = filtered.take(n),
                total = filtered.size,
                filter = f,
                searchQuery = q,
                isSearchOpen = open
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), InventoryUiState())

    fun setFilter(status: AssetStatus?) {
        filter.value = status
        limit.value = PAGE_SIZE
    }

    fun toggleSearch() {
        val next = !isSearchOpen.value
        isSearchOpen.value = next
        if (!next) {
            searchQuery.value = ""
        }
    }

    fun setSearchQuery(query: String) {
        searchQuery.value = query
        limit.value = PAGE_SIZE
    }

    fun loadMore() { limit.value += PAGE_SIZE }

    private companion object { const val PAGE_SIZE = 10 }
}
