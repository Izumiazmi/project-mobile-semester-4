package com.example.sharehope.model

object DataRepository {
    private val _listKebutuhan = mutableListOf(
        Kebutuhan("1", "Panti Asuhan Kasih Ibu", "Bantuan Sembako Mingguan", "Kami membutuhkan beras, minyak, dan telur.", "Sembako", "", "Aktif"),
        Kebutuhan("2", "Rumah Yatim Sejahtera", "Seragam Sekolah Baru", "Membutuhkan seragam SD dan SMP.", "Pakaian", "", "Aktif"),
        Kebutuhan("3", "Panti Jompo Harapan", "Popok Dewasa & Susu", "Kebutuhan mendesak untuk lansia.", "Urgent", "", "Aktif")
    )

    private val _listDonasi = mutableListOf<Donasi>()

    // --- Manajemen Kebutuhan ---
    fun getAllKebutuhan(): List<Kebutuhan> = _listKebutuhan
    fun addKebutuhan(kebutuhan: Kebutuhan) { _listKebutuhan.add(0, kebutuhan) }
    fun updateKebutuhan(updated: Kebutuhan) {
        val index = _listKebutuhan.indexOfFirst { it.id == updated.id }
        if (index != -1) _listKebutuhan[index] = updated
    }
    fun deleteKebutuhan(id: String) { _listKebutuhan.removeAll { it.id == id } }

    // --- Manajemen Donasi ---
    fun getAllDonasi(): List<Donasi> = _listDonasi
    fun addDonasi(donasi: Donasi) { _listDonasi.add(0, donasi) }
    fun updateDonasi(updated: Donasi) {
        val index = _listDonasi.indexOfFirst { it.id == updated.id }
        if (index != -1) _listDonasi[index] = updated
    }
    fun deleteDonasi(id: String) { _listDonasi.removeAll { it.id == id } }
    fun updateDonasiStatus(id: String, status: String) {
        val index = _listDonasi.indexOfFirst { it.id == id }
        if (index != -1) {
            _listDonasi[index] = _listDonasi[index].copy(status = status)
        }
    }
}
