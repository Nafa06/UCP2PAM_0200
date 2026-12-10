package com.example.ucp2.ui.navigation

interface DestinasiNavigasi {
    val route: String
    val titleRes: String
}

object DestinasiLogin : DestinasiNavigasi {
    override val route = "login"
    override val titleRes = "Login TernakKU"
}

object DestinasiRegister : DestinasiNavigasi {
    override val route = "register"
    override val titleRes = "Registrasi Akun"
}

object DestinasiHome : DestinasiNavigasi {
    override val route = "home"
    override val titleRes = "Katalog TernakKU"
}

object DestinasiEntry : DestinasiNavigasi {
    override val route = "entry_hewan"
    override val titleRes = "Tambah Data Ternak"
}

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail_hewan"
    override val titleRes = "Detail Ternak"
    const val itemIdArg = "idHewan"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit_hewan"
    override val titleRes = "Edit Data Ternak"
    const val itemIdArg = "idHewan"
    val routeWithArgs = "$route/{$itemIdArg}"
}