package com.example.myhoustoncity

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myhoustoncity.R
import com.example.myhoustoncity.data.DataSource
import com.example.myhoustoncity.data.PlaceCategory
import com.example.myhoustoncity.ui.HoustonViewModel
import com.example.myhoustoncity.ui.PlaceDetailEmptyScreen
import com.example.myhoustoncity.ui.PlaceDetailScreen
import com.example.myhoustoncity.ui.PlaceListScreen

enum class HoustonNavigationType {
    BOTTOM_NAVIGATION,
    NAVIGATION_RAIL,
    PERMANENT_NAVIGATION_DRAWER
}

@Composable
fun HoustonCityApp(
    windowSize: WindowWidthSizeClass,
    viewModel: HoustonViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    val navigationType: HoustonNavigationType

    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            navigationType = HoustonNavigationType.BOTTOM_NAVIGATION
        }
        WindowWidthSizeClass.Medium -> {
            navigationType = HoustonNavigationType.NAVIGATION_RAIL
        }
        WindowWidthSizeClass.Expanded -> {
            navigationType = HoustonNavigationType.PERMANENT_NAVIGATION_DRAWER
        }
        else -> {
            navigationType = HoustonNavigationType.BOTTOM_NAVIGATION
        }
    }

    val allCategories = PlaceCategory.values().toList()
    val currentPlaces = DataSource.getPlacesByCategory(uiState.selectedCategory)

    if (navigationType == HoustonNavigationType.PERMANENT_NAVIGATION_DRAWER) {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet(
                    modifier = Modifier.width(240.dp)
                ) {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 20.dp)
                    )
                    allCategories.forEach { category ->
                        NavigationDrawerItem(
                            icon = {
                                Icon(
                                    imageVector = category.icon,
                                    contentDescription = null
                                )
                            },
                            label = {
                                Text(
                                    text = stringResource(category.titleRes),
                                    style = MaterialTheme.typography.labelLarge
                                )
                            },
                            selected = uiState.selectedCategory == category,
                            onClick = { viewModel.selectCategory(category) },
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = lerp(Color.White, category.color, 0.10f),
                                selectedTextColor = category.color,
                                selectedIconColor = category.color,
                                unselectedIconColor = category.color
                            ),
                            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                        )
                    }
                }
            }
        ) {
            // Two-pane content - place list and place detail
            Row(modifier = Modifier.fillMaxSize()) {
                PlaceListScreen(
                    places = currentPlaces,
                    selectedPlace = uiState.selectedPlace,
                    onPlaceSelected = { viewModel.selectPlace(it) },
                    modifier = Modifier.weight(1f)
                )
                Divider(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(1.dp),
                    color = MaterialTheme.colorScheme.outline
                )
                Box(modifier = Modifier.weight(1.5f)) {
                    if (uiState.selectedPlace != null) {
                        PlaceDetailScreen(place = uiState.selectedPlace!!)
                    } else {
                        PlaceDetailEmptyScreen()
                    }
                }
            }
        }
    } else if (navigationType == HoustonNavigationType.NAVIGATION_RAIL) {
        Row(modifier = Modifier.fillMaxSize()) {
            NavigationRail(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
            ) {
                allCategories.forEach { category ->
                    NavigationRailItem(
                        icon = {
                            Icon(
                                imageVector = category.icon,
                                contentDescription = stringResource(category.titleRes)
                            )
                        },
                        label = {
                            Text(
                                text = stringResource(category.titleRes),
                                style = MaterialTheme.typography.labelSmall,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        },
                        selected = uiState.selectedCategory == category,
                        onClick = { viewModel.selectCategory(category) },
                        alwaysShowLabel = false,
                        colors = androidx.compose.material3.NavigationRailItemDefaults.colors(
                            indicatorColor = lerp(Color.White, category.color, 0.10f),
                            selectedIconColor = category.color,
                            unselectedIconColor = category.color,
                            selectedTextColor = category.color
                        )
                    )
                }
            }
            // Content area with topbar
            Scaffold(
                topBar = {
                    HoustonTopAppBar(
                        title = if (uiState.isShowingPlaceDetail && uiState.selectedPlace != null) {
                            stringResource(uiState.selectedPlace!!.nameRes)
                        } else {
                            stringResource(uiState.selectedCategory.titleRes)
                        },
                        canNavigateBack = uiState.isShowingPlaceDetail,
                        navigateUp = { viewModel.navigateBackToList() }
                    )
                },
                modifier = Modifier.weight(1f)
            ) { innerPadding ->
                if (uiState.isShowingPlaceDetail && uiState.selectedPlace != null) {
                    BackHandler { viewModel.navigateBackToList() }
                    PlaceDetailScreen(
                        place = uiState.selectedPlace!!,
                        modifier = Modifier.padding(innerPadding)
                    )
                } else {
                    PlaceListScreen(
                        places = currentPlaces,
                        selectedPlace = uiState.selectedPlace,
                        onPlaceSelected = { viewModel.selectPlace(it) },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    } else {
        // Compact - bottom navigation
        Scaffold(
            topBar = {
                HoustonTopAppBar(
                    title = if (uiState.isShowingPlaceDetail && uiState.selectedPlace != null) {
                        stringResource(uiState.selectedPlace!!.nameRes)
                    } else {
                        stringResource(uiState.selectedCategory.titleRes)
                    },
                    canNavigateBack = uiState.isShowingPlaceDetail,
                    navigateUp = { viewModel.navigateBackToList() }
                )
            },
            bottomBar = {
                HoustonBottomNavigationBar(
                    categories = allCategories,
                    selectedCategory = uiState.selectedCategory,
                    onCategorySelected = { viewModel.selectCategory(it) }
                )
            }
        ) { innerPadding ->
            if (uiState.isShowingPlaceDetail && uiState.selectedPlace != null) {
                BackHandler { viewModel.navigateBackToList() }
                PlaceDetailScreen(
                    place = uiState.selectedPlace!!,
                    modifier = Modifier.padding(innerPadding)
                )
            } else {
                PlaceListScreen(
                    places = currentPlaces,
                    selectedPlace = uiState.selectedPlace,
                    onPlaceSelected = { viewModel.selectPlace(it) },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@Composable
fun HoustonTopAppBar(
    title: String,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge
            )
        },
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back_button)
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onSurface,
            navigationIconContentColor = MaterialTheme.colorScheme.onSurface
        ),
        modifier = modifier
    )
}

@Composable
fun HoustonBottomNavigationBar(
    categories: List<PlaceCategory>,
    selectedCategory: PlaceCategory,
    onCategorySelected: (PlaceCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        categories.forEach { category ->
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = category.icon,
                        contentDescription = stringResource(category.titleRes)
                    )
                },
                label = {
                    Text(
                        text = stringResource(category.titleRes),
                        style = MaterialTheme.typography.labelSmall,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                },
                selected = selectedCategory == category,
                onClick = { onCategorySelected(category) },
                alwaysShowLabel = false,
                colors = androidx.compose.material3.NavigationBarItemDefaults.colors(
                    indicatorColor = lerp(Color.White, category.color, 0.10f),
                    selectedIconColor = category.color,
                    unselectedIconColor = category.color,
                    selectedTextColor = category.color
                )
            )
        }
    }
}
