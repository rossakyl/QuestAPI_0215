package com.example.myapplication11.uicontroller.route

import com.example.myapplication11.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "IdSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}