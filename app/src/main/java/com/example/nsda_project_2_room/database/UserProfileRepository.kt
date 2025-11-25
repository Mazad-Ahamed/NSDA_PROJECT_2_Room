package com.example.nsda_project_2_room.database

import androidx.lifecycle.LiveData

class UserProfileRepository(private val userprofileDao: UserprofileDao) {
    val allProfile : LiveData<List<UserProfile>> = userprofileDao.getAllProfiles()

    val profileCount: LiveData<Int> = userprofileDao.getProfileCount()

    suspend fun insert(profile: UserProfile): Long {
        return userprofileDao.insertProfile(profile)
    }

    suspend fun update(profile: UserProfile) {
        userprofileDao.updateProfile(profile)
    }

    suspend fun delete(profile: UserProfile) {
        userprofileDao.deleteProfile(profile)
    }

    suspend fun deleteById(profileId: Int) {
        userprofileDao.deleteProfileById(profileId)
    }

    fun getProfileById(profileId: Int): LiveData<UserProfile> {
        return userprofileDao.getProfileById(profileId)
    }
}
