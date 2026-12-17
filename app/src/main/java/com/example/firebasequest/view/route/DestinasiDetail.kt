package com.example.firebasequest.view.route

import com.example.firebasequest.R
import com.example.firebasequest.view.route.DestinasiNavigasi


object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}
