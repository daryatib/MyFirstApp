package com.example.myfirstapp.data.appdetails

import com.example.myfirstapp.data.local.AppDetailsDao
import com.example.myfirstapp.domain.appdetails.AppDetails
import com.example.myfirstapp.domain.appdetails.AppDetailsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AppDetailsRepositoryImpl @Inject constructor(
    private val appDetailsDao: AppDetailsDao,
    private val entityMapper: AppDetailsMapper,
) : AppDetailsRepository {

    override fun observeAppDetails(id: String): Flow<AppDetails> =
        appDetailsDao.getAppDetails(id)
            .filterNotNull()
            .map(entityMapper::toDomain)

    override suspend fun toggleWishlist(id: String) {
        val currentEntity = appDetailsDao.getAppDetails(id).first()
        currentEntity?.let {
            appDetailsDao.updateWishlistStatus(id, !it.isInWishlist)
        }
    }

    override suspend fun saveAppDetailsIfAbsent(appDetails: AppDetails) {
        appDetailsDao.insertIfAbsent(entityMapper.toEntity(appDetails))
    }
}
