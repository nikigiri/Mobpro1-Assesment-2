package com.nikigiri00058.taskmate.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nikigiri00058.taskmate.database.TugasDao
import com.nikigiri00058.taskmate.model.Tugas
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class MainViewModel(dao: TugasDao) : ViewModel() {

    val data: StateFlow<List<Tugas>> = dao.getTugas().stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = emptyList()
    )
}