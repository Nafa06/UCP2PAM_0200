
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable

import java.text.NumberFormat
import java.util.Locale

fun formatRupiah(harga: Int): String {
    val formatter = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
    formatter.maximumFractionDigits = 0
    return formatter.format(harga)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TernakTopAppBar(
    title: String,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit = {},
    onRefresh: (() -> Unit)? = null,
    onLogout: (() -> Unit)? = null
) {
}