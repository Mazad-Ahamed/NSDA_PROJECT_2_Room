package com.example.nsda_project_2_room.database.Viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.nsda_project_2_room.database.UserProfile
import com.example.nsda_project_2_room.database.UserProfileDatabase
import com.example.nsda_project_2_room.database.UserProfileRepository
import kotlinx.coroutines.launch

class UserProfileViewModel(application : Application): AndroidViewModel(application) {

    private val repository: UserProfileRepository
    val allProfiles: LiveData<List<UserProfile>>
    val profileCount: LiveData<Int>

    init {

        val userProfileDao = UserProfileDatabase.getDatabase(application).userprofileDao()
         repository = UserProfileRepository(userProfileDao)

        allProfiles = repository.allProfile
        profileCount = repository.profileCount
    }

    fun insertProfile(profile: UserProfile) = viewModelScope.launch {
        repository.insert(profile)
    }

    fun updateProfile(profile: UserProfile) = viewModelScope.launch {
        repository.update(profile)
    }

    fun deleteProfile(profile: UserProfile) = viewModelScope.launch {
        repository.delete(profile)
    }

    fun deleteProfileById(profileId: Int) = viewModelScope.launch {
        repository.deleteById(profileId)
    }

    fun getProfileById(profileId: Int): LiveData<UserProfile> {
        return repository.getProfileById(profileId)
    }
}