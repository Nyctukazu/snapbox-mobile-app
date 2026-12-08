package com.example.snapboxmobileapp.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.snapboxmobileapp.data.local.HolderDao
import com.example.snapboxmobileapp.data.local.HolderListItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

enum class CustodianFilter { ALL, HOLDING_ASSETS, NOT_HOLDING }

data class CustodianUiState(
    val items: List<HolderListItem> = emptyList(),
    val total: Int = 0,
    val filter: CustodianFilter = CustodianFilter.ALL,
    val searchQuery: String = "",
    val isSearchOpen: Boolean = false
) {
    val hasMore get() = items.size < total
}

class CustodianViewModel(dao: HolderDao) : ViewModel() {

    private val filter = MutableStateFlow(CustodianFilter.ALL)
    private val searchQuery = MutableStateFlow("")
    private val isSearchOpen = MutableStateFlow(false)
    private val limit = MutableStateFlow(PAGE_SIZE)

    val uiState: StateFlow<CustodianUiState> =
        combine(dao.observeHolders(), filter, searchQuery, isSearchOpen, limit) { all, f, q, open, n ->
            val byFilter = when (f) {
                CustodianFilter.ALL -> all
                CustodianFilter.HOLDING_ASSETS -> all.filter { it.assetCount > 0 }
                CustodianFilter.NOT_HOLDING -> all.filter { it.assetCount == 0 }
            }
            val query = q.trim()
            val filtered = if (query.isEmpty()) {
                byFilter
            } else {
                byFilter.filter { item ->
                    "${item.firstName} ${item.lastName}".contains(query, ignoreCase = true) ||
                    (item.email?.contains(query, ignoreCase = true) == true) ||
                    (item.ministry?.contains(query, ignoreCase = true) == true) ||
                    (item.contactNumber?.contains(query, ignoreCase = true) == true)
                }
            }
            CustodianUiState(
                items = filtered.take(n),
                total = filtered.size,
                filter = f,
                searchQuery = q,
                isSearchOpen = open
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CustodianUiState())

    fun setFilter(f: CustodianFilter) {
        filter.value = f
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

    fun loadMore() {
        limit.value += PAGE_SIZE
    }

    private companion object { const val PAGE_SIZE = 10 }
}
