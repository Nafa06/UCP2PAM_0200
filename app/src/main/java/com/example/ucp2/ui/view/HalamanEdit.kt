package com.example.ucp2.ui.view

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.ui.components.FormInputHewan
import com.example.ucp2.ui.components.TernakTopAppBar
import com.example.ucp2.ui.navigation.DestinasiEdit
import com.example.ucp2.ui.viewmodel.EditViewModel
import com.example.ucp2.ui.viewmodel.PenyediaViewModel

@Composable
fun HalamanEdit(
    navigateBack: () -> Unit,
    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val uiState = viewModel.uiStateHewan

    Scaffold(
        topBar = {
            TernakTopAppBar(
                title = DestinasiEdit.titleRes,
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        }
    ) { innerPadding ->
        FormInputHewan(
            detailHewan = uiState.detailHewan,
            onValueChange = viewModel::updateUiState,
            isEntryValid = uiState.isEntryValid,
            isLoading = uiState.isLoading,
            errorMessage = uiState.errorMessage,
            tombolText = "Update Data Ternak",
            onSimpanClick = { viewModel.updateHewan(onSuccess = navigateBack) },
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        )
    }
}