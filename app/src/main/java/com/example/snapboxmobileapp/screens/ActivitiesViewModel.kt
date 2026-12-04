package com.example.snapboxmobileapp.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.snapboxmobileapp.data.local.ActivityDao
import com.example.snapboxmobileapp.data.local.ActivityListItem
import com.example.snapboxmobileapp.data.local.ActivityType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

enum class ActivityFilter(val label: String) {
    ALL("All"),
    CHECK_OUT("Check Out"),
    CHECK_IN("Check In"),
    ENCODED("Encoded"),
    CUSTODIAN("Custodian")
}

data class CalendarDay(
    val dayOfWeekLabel: String,
    val dayOfMonth: Int,
    val dayKey: Int,
    val hasActivities: Boolean
)

data class ActivitiesUiState(
    val monthLabel: String = "",
    val yearLabel: String = "",
    val weekDays: List<CalendarDay> = emptyList(),
    val selectedDayKey: Int? = null,
    val filter: ActivityFilter = ActivityFilter.ALL,
    val searchQuery: String = "",
    val isSearchOpen: Boolean = false,
    val items: List<ActivityListItem> = emptyList(),
    val total: Int = 0
) {
    val hasMore: Boolean get() = items.size < total
}

private data class ActivitySelection(
    val weekOffset: Int,
    val selectedDayKey: Int?,
    val filter: ActivityFilter,
    val searchQuery: String,
    val isSearchOpen: Boolean,
    val limit: Int
)

class ActivitiesViewModel(dao: ActivityDao) : ViewModel() {

    private val todayKey: Int = toDayKey(System.currentTimeMillis())

    private val weekOffset = MutableStateFlow(0)
    private val selectedDayKey = MutableStateFlow<Int?>(todayKey)
    private val filter = MutableStateFlow(ActivityFilter.ALL)
    private val searchQuery = MutableStateFlow("")
    private val isSearchOpen = MutableStateFlow(false)
    private val limit = MutableStateFlow(PAGE_SIZE)

    private val selection = combine(
        weekOffset,
        selectedDayKey,
        filter,
        searchQuery,
        isSearchOpen,
        limit
    ) { values ->
        ActivitySelection(
            weekOffset = values[0] as Int,
            selectedDayKey = values[1] as Int?,
            filter = values[2] as ActivityFilter,
            searchQuery = values[3] as String,
            isSearchOpen = values[4] as Boolean,
            limit = values[5] as Int
        )
    }

    val uiState: StateFlow<ActivitiesUiState> =
        combine(dao.observeActivities(), selection) { all, sel ->
            val activityDays = all.map { toDayKey(it.occurredAt) }.toSet()
            val (monthLabel, yearLabel, weekDays) = buildWeek(sel.weekOffset, sel.selectedDayKey, activityDays)

            val byDay = if (sel.selectedDayKey == null) {
                all
            } else {
                all.filter { toDayKey(it.occurredAt) == sel.selectedDayKey }
            }

            val byFilter = when (sel.filter) {
                ActivityFilter.ALL -> byDay
                ActivityFilter.CHECK_OUT -> byDay.filter { it.type == ActivityType.CHECKED_OUT }
                ActivityFilter.CHECK_IN -> byDay.filter { it.type == ActivityType.CHECKED_IN }
                ActivityFilter.ENCODED -> byDay.filter { it.type == ActivityType.ENCODED_ASSET }
                ActivityFilter.CUSTODIAN -> byDay.filter { it.type == ActivityType.ADDED_CUSTODIAN }
            }

            val query = sel.searchQuery.trim()
            val filtered = if (query.isEmpty()) {
                byFilter
            } else {
                byFilter.filter { item ->
                    item.title.contains(query, ignoreCase = true) ||
                        (item.assetName?.contains(query, ignoreCase = true) == true) ||
                        (item.assetLabelCode?.contains(query, ignoreCase = true) == true) ||
                        (item.holderFirstName?.contains(query, ignoreCase = true) == true) ||
                        (item.holderLastName?.contains(query, ignoreCase = true) == true) ||
                        (item.holderMinistry?.contains(query, ignoreCase = true) == true)
                }
            }

            ActivitiesUiState(
                monthLabel = monthLabel,
                yearLabel = yearLabel,
                weekDays = weekDays,
                selectedDayKey = sel.selectedDayKey,
                filter = sel.filter,
                searchQuery = sel.searchQuery,
                isSearchOpen = sel.isSearchOpen,
                items = filtered.take(sel.limit),
                total = filtered.size
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ActivitiesUiState())

    fun selectDay(dayKey: Int) {
        selectedDayKey.value = if (selectedDayKey.value == dayKey) null else dayKey
        limit.value = PAGE_SIZE
    }

    fun previousWeek() {
        val nextOffset = weekOffset.value - 1
        weekOffset.value = nextOffset
        selectedDayKey.value = firstDayKeyOfWeek(nextOffset)
        limit.value = PAGE_SIZE
    }

    fun nextWeek() {
        val nextOffset = weekOffset.value + 1
        weekOffset.value = nextOffset
        selectedDayKey.value = firstDayKeyOfWeek(nextOffset)
        limit.value = PAGE_SIZE
    }

    fun setFilter(newFilter: ActivityFilter) {
        filter.value = newFilter
        limit.value = PAGE_SIZE
    }

    fun toggleSearch() {
        val next = !isSearchOpen.value
        isSearchOpen.value = next
        if (!next) {
            searchQuery.value = ""
        }
        limit.value = PAGE_SIZE
    }

    fun setSearchQuery(query: String) {
        searchQuery.value = query
        limit.value = PAGE_SIZE
    }

    fun loadMore() {
        limit.value += PAGE_SIZE
    }

    private fun buildWeek(
        offset: Int,
        activeDayKey: Int?,
        activityDays: Set<Int>
    ): Triple<String, String, List<CalendarDay>> {
        val cal = mondayOfWeek(offset)
        val dayNameFormat = SimpleDateFormat("EEE", Locale.getDefault())
        val monthFormat = SimpleDateFormat("MMMM", Locale.getDefault())
        val yearFormat = SimpleDateFormat("yyyy", Locale.getDefault())

        var headerCal: Calendar? = null
        val days = (0 until 7).map { index ->
            val dayCal = (cal.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, index) }
            val key = toDayKey(dayCal)
            if (key == activeDayKey) {
                headerCal = dayCal
            }
            CalendarDay(
                dayOfWeekLabel = dayNameFormat.format(dayCal.time),
                dayOfMonth = dayCal.get(Calendar.DAY_OF_MONTH),
                dayKey = key,
                hasActivities = key in activityDays
            )
        }

        val displayCal = headerCal ?: (cal.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, 3) }
        return Triple(
            monthFormat.format(displayCal.time).uppercase(Locale.getDefault()),
            yearFormat.format(displayCal.time),
            days
        )
    }

    private fun mondayOfWeek(offset: Int): Calendar {
        return Calendar.getInstance().apply {
            firstDayOfWeek = Calendar.MONDAY
            add(Calendar.WEEK_OF_YEAR, offset)
            val diff = (get(Calendar.DAY_OF_WEEK) - Calendar.MONDAY + 7) % 7
            add(Calendar.DAY_OF_YEAR, -diff)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
    }

    private fun firstDayKeyOfWeek(offset: Int): Int = toDayKey(mondayOfWeek(offset))

    private fun toDayKey(millis: Long): Int {
        val cal = Calendar.getInstance().apply { timeInMillis = millis }
        return toDayKey(cal)
    }

    private fun toDayKey(cal: Calendar): Int {
        val y = cal.get(Calendar.YEAR)
        val m = cal.get(Calendar.MONTH) + 1
        val d = cal.get(Calendar.DAY_OF_MONTH)
        return y * 10_000 + m * 100 + d
    }

    private companion object {
        const val PAGE_SIZE = 10
    }
}
