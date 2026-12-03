package com.example.myfirstapp.data.appdetails

import com.example.myfirstapp.data.local.AppDetailsEntity
import com.example.myfirstapp.domain.appdetails.AppDetails
import com.example.myfirstapp.domain.appdetails.Category
import javax.inject.Inject

class AppDetailsMapper @Inject constructor() {
    fun toDomain(entity: AppDetailsEntity) = AppDetails(
        id = entity.id,
        name = entity.name,
        developer = entity.developer,
        category = runCatching { Category.valueOf(entity.category) }.getOrDefault(Category.APP),
        ageRating = entity.ageRating,
        size = entity.size,
        iconUrl = entity.iconUrl,
        screenshotUrlList = entity.screenshotUrlList,
        description = entity.description,
        isInWishlist = entity.isInWishlist,
    )

    fun toEntity(model: AppDetails) = AppDetailsEntity(
        id = model.id,
        name = model.name,
        developer = model.developer,
        category = model.category.name,
        ageRating = model.ageRating,
        size = model.size,
        iconUrl = model.iconUrl,
        screenshotUrlList = model.screenshotUrlList,
        description = model.description,
        isInWishlist = model.isInWishlist,
    )
}
