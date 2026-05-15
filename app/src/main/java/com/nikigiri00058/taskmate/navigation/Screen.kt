package com.nikigiri00058.taskmate.navigation

const val KEY_ID_TUGAS = "idTugas"
sealed class Screen(val route: String) {
    data object Home : Screen("mainScreen")
    data object FormBaru: Screen ("detailScreen")

    data object RecycleBin : Screen("recycleBin")
    data object FormUbah: Screen ("detailScreen/{$KEY_ID_TUGAS}") {
        fun withId(id: Long) = "detailScreen/$id"
    }
}
