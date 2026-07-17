package com.example.moviereviewapplication.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.moviereviewapplication.model.UserModel
import com.example.moviereviewapplication.Repo.UserRepo

class UserViewModel(private val repo: UserRepo) : ViewModel() {

    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    private val _users = MutableLiveData<UserModel?>()
    val users: MutableLiveData<UserModel?> get() = _users

    private val _allUsers = MutableLiveData<List<UserModel?>>()
    val allUsers: MutableLiveData<List<UserModel?>> get() = _allUsers

    fun login(
        email: String, password: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.login(email, password, callback)
    }

    fun forgetPassword(
        email: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.forgetPassword(email, callback)
    }

    fun getUserById(id: String) {
        _loading.value = true
        repo.getUserById(id) { success, _, data ->
            _users.value = if (success) data else null
            _loading.value = false
        }
    }

    fun getAllUser() {
        _loading.value = true
        repo.getAllUser { success, _, data ->
            _allUsers.value = if (success) data else emptyList()
            _loading.value = false
        }
    }

    fun logout(callback: (Boolean, String) -> Unit) {
        repo.logout(callback)
    }

    fun register(
        email: String, password: String,
        callback: (Boolean, String, String) -> Unit
    ) {
        repo.register(email, password, callback)
    }

    fun addUser(id: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        repo.addUser(id, model, callback)
    }

    fun editProfile(id: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        repo.editProfile(id, model, callback)
    }

    fun deleteUser(id: String, callback: (Boolean, String) -> Unit) {
        repo.deleteUser(id, callback)
    }
}
