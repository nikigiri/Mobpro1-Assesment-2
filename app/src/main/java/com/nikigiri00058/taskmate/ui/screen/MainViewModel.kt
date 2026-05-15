package com.nikigiri00058.taskmate.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nikigiri00058.taskmate.database.TugasDao
import com.nikigiri00058.taskmate.model.Tugas
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(
    private val dao: TugasDao
) : ViewModel() {
    val data: StateFlow<List<Tugas>> =
        dao.getTugas().stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = emptyList()
        )
    val deletedData: StateFlow<List<Tugas>> =
        dao.getDeletedTugas().stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = emptyList()
        )
    fun restore(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.restore(id)
        }
    }
    fun deletePermanent(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deletePermanent(id)
        }
    }
}