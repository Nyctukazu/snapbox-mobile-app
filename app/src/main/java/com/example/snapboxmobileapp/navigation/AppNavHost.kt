package com.example.snapboxmobileapp.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.snapboxmobileapp.data.local.AppDatabase
import com.example.snapboxmobileapp.screens.AssetDetailScreen
import com.example.snapboxmobileapp.screens.AssetDetailViewModel
import com.example.snapboxmobileapp.screens.ActivitiesScreen
import com.example.snapboxmobileapp.screens.ActivitiesViewModel
import com.example.snapboxmobileapp.screens.CustodianDetailScreen
import com.example.snapboxmobileapp.screens.CustodianDetailViewModel
import com.example.snapboxmobileapp.screens.CustodianScreen
import com.example.snapboxmobileapp.screens.CustodianViewModel
import com.example.snapboxmobileapp.screens.HomeScreen
import com.example.snapboxmobileapp.screens.HomeViewModel
import com.example.snapboxmobileapp.screens.InventoryScreen
import androidx.navigation.NavGraph.Companion.findStartDestination
import com.example.snapboxmobileapp.screens.InventoryViewModel
import com.example.snapboxmobileapp.screens.MenuScreen
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.snapboxmobileapp.data.local.AssetStatus
import androidx.compose.runtime.collectAsState

private const val CUSTODIAN_ROUTE = "custodian"
private const val CUSTODIAN_DETAIL_ROUTE = "custodian_detail/{holderId}"
private const val ASSET_DETAIL_ROUTE = "asset_detail/{assetId}"


@Composable
fun AppNavHost(
    navController: NavHostController,
    db: AppDatabase,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    var pendingFilter by remember { mutableStateOf<AssetStatus?>(null) }
    fun navigateTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = false
            }
            launchSingleTop = true
            restoreState = false
        }
    }

    NavHost(
        navController = navController,
        startDestination = Route.Home.path,
        modifier = modifier
    ) {
        composable(Route.Home.path) {
            val vm : HomeViewModel = viewModel(
                factory = viewModelFactory { initializer { HomeViewModel(db) } }
            )
            val uiState by vm.uiState.collectAsState()

            HomeScreen(
                uiState = uiState,
                onToggleSearch = { vm.toggleSearch() },
                onSearchQueryChange = { query -> vm.setSearchQuery(query) },
                onSelectActivityTab = { tab -> vm.selectActivityTab(tab) },
                onNavigateToInventory = { status ->
                    pendingFilter = status
                    navigateTab(Route.Inventory.path)
                },
                onNavigateToActivities = { navigateTab(Route.Activities.path) },
                onAssetClick = { id -> navController.navigate("asset_detail/$id") },
                onCustodianClick = { id -> navController.navigate("custodian_detail/$id") },
                contentPadding = contentPadding
            )
        }

        composable(Route.Inventory.path) {
            val vm: InventoryViewModel = viewModel(
                factory = viewModelFactory { initializer { InventoryViewModel(db.assetDao()) } }
            )

            LaunchedEffect(pendingFilter) {
                pendingFilter?.let {
                    vm.setFilter(it)   // assuming InventoryViewModel has this
                    pendingFilter = null
                }
            }

            InventoryScreen(
                viewModel = vm,
                onOpenCustodians = { navController.navigate(CUSTODIAN_ROUTE) },
                onAssetClick = { id -> navController.navigate("asset_detail/$id") },
                contentPadding = contentPadding
            )
        }

        composable(Route.Activities.path) {
            val vm: ActivitiesViewModel = viewModel(
                factory = viewModelFactory { initializer { ActivitiesViewModel(db.activityDao()) } }
            )
            ActivitiesScreen(
                viewModel = vm,
                onAssetClick = { id -> navController.navigate("asset_detail/$id") },
                onCustodianClick = { id -> navController.navigate("custodian_detail/$id") },
                contentPadding = contentPadding
            )
        }
        composable(Route.Menu.path) { MenuScreen() }
        composable(CUSTODIAN_ROUTE) {
            val vm: CustodianViewModel = viewModel(
                factory = viewModelFactory { initializer { CustodianViewModel(db.holderDao()) } }
            )
            CustodianScreen(
                viewModel = vm,
                onOpenInventory = { navController.popBackStack() },
                onCustodianClick = { id -> navController.navigate("custodian_detail/$id") },
                contentPadding = contentPadding
            )
        }
        composable(
            route = ASSET_DETAIL_ROUTE,
            arguments = listOf(navArgument("assetId") { type = NavType.LongType })
        ) { entry ->
            val assetId = entry.arguments?.getLong("assetId") ?: return@composable
            val assetVm: AssetDetailViewModel = viewModel(
                key = "asset-detail-$assetId",
                factory = viewModelFactory {
                    initializer {
                        AssetDetailViewModel(
                            assetId,
                            db.assetDao(),
                            assignmentDao = db.assignmentDao(),
                            repairLogDao = db.repairLogDao()
                        )
                    }
                }
            )
            AssetDetailScreen(
                viewModel = assetVm,
                onBack = { navController.popBackStack() },
                onCustodianClick = { id -> navController.navigate("custodian_detail/$id") },
                contentPadding = contentPadding
            )
        }
        composable(
            route = CUSTODIAN_DETAIL_ROUTE,
            arguments = listOf(navArgument("holderId") { type = NavType.LongType })
        ) { entry ->
            val holderId = entry.arguments?.getLong("holderId") ?: return@composable
            val detailVm: CustodianDetailViewModel = viewModel(
                key = "custodian-detail-$holderId",
                factory = viewModelFactory { initializer { CustodianDetailViewModel(holderId, db.holderDao()) } }
            )
            CustodianDetailScreen(
                viewModel = detailVm,
                onBack = { navController.popBackStack() },
                onAssetClick = { assetId ->
                    navController.navigate("asset_detail/$assetId")
                },
                contentPadding = contentPadding
            )
        }
    }
}