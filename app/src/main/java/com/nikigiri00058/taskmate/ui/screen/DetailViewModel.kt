package com.nikigiri00058.taskmate.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nikigiri00058.taskmate.database.TugasDao
import com.nikigiri00058.taskmate.model.Tugas
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DetailViewModel(
    private val dao: TugasDao
) : ViewModel() {
    private val formatter = SimpleDateFormat(
        "dd MMM yyyy HH:mm",
        Locale.getDefault()
    )
    fun insert(
        judul: String,
        deskripsi: String,
        prioritas: String,
        deadline: String
    ) {
        val tugas = Tugas(
            judul = judul,
            deskripsi = deskripsi,
            prioritas = prioritas,
            deadline = deadline,
            tanggal = formatter.format(Date())
        )
        viewModelScope.launch(Dispatchers.IO) {
            dao.insert(tugas)
        }
    }
    suspend fun getTugas(id: Long): Tugas? {
        return dao.getTugasById(id)
    }

    fun update(
        id: Long,
        judul: String,
        deskripsi: String,
        prioritas: String,
        deadline: String
    ) {

        val tugas = Tugas(
            id = id,
            judul = judul,
            deskripsi = deskripsi,
            prioritas = prioritas,
            deadline = deadline,
            tanggal = formatter.format(Date())
        )

        viewModelScope.launch(Dispatchers.IO) {
            dao.update(tugas)
        }
    }
    fun delete(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.softDelete(id)
        }
    }
    fun deletePermanent(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deletePermanent(id)
        }
    }
    fun restore(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.restore(id)
        }
    }
}