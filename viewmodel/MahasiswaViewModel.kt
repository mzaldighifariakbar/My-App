package com.zaldi.myapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.zaldi.myapp.data.DatabaseHelper
import com.zaldi.myapp.data.MahasiswaRepository
import com.zaldi.myapp.model.Mahasiswa

class MahasiswaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: MahasiswaRepository
    private val _mahasiswaList = MutableLiveData<List<Mahasiswa>>()
    val mahasiswaList: LiveData<List<Mahasiswa>> get() = _mahasiswaList

    init {
        val dbHelper = DatabaseHelper(application)
        repository = MahasiswaRepository(dbHelper)
        loadMahasiswa()
    }

    fun loadMahasiswa() {
        _mahasiswaList.value = repository.getAll()
    }

    fun addMahasiswa(nim: String, nama: String, jurusan: String) {
        repository.insert(Mahasiswa(nim = nim, nama = nama, jurusan = jurusan))
        loadMahasiswa()
    }

    fun updateMahasiswa(mahasiswa: Mahasiswa) {
        repository.update(mahasiswa)
        loadMahasiswa()
    }

    fun deleteMahasiswa(id: Int) {
        repository.delete(id)
        loadMahasiswa()
    }
}
