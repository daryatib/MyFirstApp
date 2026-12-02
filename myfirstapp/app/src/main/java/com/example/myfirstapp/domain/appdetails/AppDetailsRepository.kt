package com.example.myfirstapp.domain.appdetails

import kotlinx.coroutines.flow.Flow

interface AppDetailsRepository {
    fun observeAppDetails(id: String): Flow<AppDetails>
    suspend fun toggleWishlist(id: String)
    suspend fun saveAppDetailsIfAbsent(appDetails: AppDetails)
}
