package com.example.firebasequest.view.route

import com.example.firebasequest.R
import com.example.firebasequest.view.route.DestinasiNavigasi


object DestinasiEdit: DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}
