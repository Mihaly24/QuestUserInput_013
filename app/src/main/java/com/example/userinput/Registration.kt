package com.example.userinput

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import java.util.Calendar

@Composable
fun FormRegistrasi(modifier: Modifier = Modifier) {
    var nama by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var tanggalLahir by remember { mutableStateOf("") }
    var rt by remember { mutableStateOf("") }
    var rw by remember { mutableStateOf("") }
    var umur by remember { mutableStateOf("") }
    var jenisKelamin by remember { mutableStateOf("") }
    var setuju by remember { mutableStateOf(false) }

    val genderOptions = listOf("Laki-laki", "Perempuan")

    val calendar = Calendar.getInstance()
    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)
    val context = LocalContext.current

    val datePickerDialog = DatePickerDialog(
        context,
        { _, selectedYear, selectedMonth, selectedDay ->
            tanggalLahir = "$selectedDay/${selectedMonth + 1}/$selectedYear"
        },
        year, month, day
    )

    val semuaTerisi = nama.isNotEmpty() &&
            alamat.isNotEmpty() &&
            tanggalLahir.isNotEmpty() &&
            rt.isNotEmpty() &&
            rw.isNotEmpty() &&
            umur.isNotEmpty() &&
            jenisKelamin.isNotEmpty() &&
            setuju



}