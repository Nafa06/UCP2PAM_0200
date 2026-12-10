package com.example.ucp2.ui.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.data.model.Hewan
import com.example.ucp2.ui.components.DialogKonfirmasiHapus
import com.example.ucp2.ui.components.KartuHewan
import com.example.ucp2.ui.components.TernakTopAppBar
import com.example.ucp2.ui.navigation.DestinasiHome
import com.example.ucp2.ui.viewmodel.HomeViewModel
import com.example.ucp2.ui.viewmodel.PenyediaViewModel
import com.example.ucp2.ui.viewmodel.StatusUiHome

@Composable
fun HalamanHome(
    navigateToItemEntry: () -> Unit,
    navigateToItemDetail: (Int) -> Unit,
    onLogout: () -> Unit,
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    var hewanToDelete by remember { mutableStateOf<Hewan?>(null) }

    LaunchedEffect(Unit) {
        viewModel.loadHewan()
    }

    Scaffold(
        topBar = {
            TernakTopAppBar(
                title = DestinasiHome.titleRes,
                canNavigateBack = false,
                onRefresh = { viewModel.loadHewan() },
                onLogout = { viewModel.logout(onLogout) }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = navigateToItemEntry,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Tambah Ternak",
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = "Halo, ${viewModel.currentUsername}!",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
            )

            // Fitur Search (S pada CRUDS)
            OutlinedTextField(
                value = viewModel.searchQuery,
                onValueChange = viewModel::updateSearchQuery,
                placeholder = { Text("Cari nama atau jenis hewan...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Cari") },
                trailingIcon = {
                    if (viewModel.searchQuery.isNotEmpty()) {
                        IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                            Icon(Icons.Default.Clear, contentDescription = "Reset Pencarian")
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Filter Status
            Row(
                modifier = Modifier.padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("semua", "tersedia", "terjual").forEach { filter ->
                    FilterChip(
                        selected = viewModel.selectedStatusFilter == filter,
                        onClick = { viewModel.updateStatusFilter(filter) },
                        label = { Text(filter.replaceFirstChar { it.uppercase() }) }
                    )
                }
            }

            when (val status = viewModel.statusUiHome) {
                is StatusUiHome.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                is StatusUiHome.Error -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = status.pesan,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                        if (status.isUnauthorized) {
                            Button(onClick = onLogout) {
                                Text("Login Ulang")
                            }
                        } else {
                            Button(onClick = { viewModel.loadHewan() }) {
                                Text("Coba Lagi")
                            }
                        }
                    }
                }

                is StatusUiHome.Success -> {
                    if (status.daftarHewan.isEmpty()) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Belum ada data hewan ternak yang sesuai.")
                        }
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(bottom = 80.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(status.daftarHewan, key = { it.id }) { hewan ->
                                KartuHewan(
                                    hewan = hewan,
                                    onItemClick = navigateToItemDetail,
                                    onDeleteClick = { hewanToDelete = it }
                                )
                            }
                        }
                    }
                }
            }
        }

        hewanToDelete?.let { target ->
            DialogKonfirmasiHapus(
                namaHewan = target.nama,
                onConfirm = {
                    viewModel.deleteHewan(target.id)
                    hewanToDelete = null
                },
                onDismiss = { hewanToDelete = null }
            )
        }
    }
}