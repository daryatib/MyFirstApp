package com.example.myfirstapp.presentation.appdetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstapp.domain.appdetails.AppDetails
import com.example.myfirstapp.domain.appdetails.AppDetailsRepository
import com.example.myfirstapp.domain.appdetails.Category
import com.example.myfirstapp.domain.appdetails.SimilarApp
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    private val appDetailsRepository: AppDetailsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state: StateFlow<AppDetailsState> = _state.asStateFlow()

    private var installJob: Job? = null
    private var observeJob: Job? = null
    private var currentAppId: String? = null

    fun loadAppDetails(appId: String) {
        if (currentAppId == appId && observeJob?.isActive == true) return
        currentAppId = appId
        observeJob?.cancel()
        _state.value = AppDetailsState.Loading

        viewModelScope.launch {
            delay(500) // Сохраняем прежнюю имитацию загрузки экрана

            val details = AppDetails(
                id = appId,
                name = "Приложение $appId",
                developer = "Разработчик",
                category = Category.APP,
                ageRating = 12,
                size = 150.5f,
                iconUrl = "https://picsum.photos/200",
                screenshotUrlList = listOf("https://picsum.photos/800/450"),
                description = "Описание для приложения с ID $appId. Здесь мог быть ваш текст."
            )

            val mockSimilar = List(5) { index ->
                SimilarApp(
                    id = "similar-$index",
                    name = "Похожее ${index + 1}",
                    iconUrl = "https://picsum.photos/200"
                )
            }

            // INSERT IGNORE не перезаписывает существующую запись и не сбрасывает wishlist.
            appDetailsRepository.saveAppDetailsIfAbsent(details)
            observeJob = viewModelScope.launch {
                appDetailsRepository.observeAppDetails(appId)
                    .catch { _state.value = AppDetailsState.Error }
                    .collect { appDetails ->
                        val previousInstallState = (_state.value as? AppDetailsState.Content)?.installState
                            ?: InstallState.NotInstalled
                        val previousCollapsed = (_state.value as? AppDetailsState.Content)?.descriptionCollapsed
                            ?: false
                        _state.value = AppDetailsState.Content(
                            appDetails = appDetails,
                            similarApps = mockSimilar,
                            isInWishlist = appDetails.isInWishlist,
                            descriptionCollapsed = previousCollapsed,
                            installState = previousInstallState,
                        )
                    }
            }
        }
    }

    fun toggleWishlist() {
        val appId = currentAppId ?: return
        viewModelScope.launch {
            appDetailsRepository.toggleWishlist(appId)
        }
    }

    fun onInstallClick() {
        val current = _state.value
        if (current !is AppDetailsState.Content) return

        if (current.installState is InstallState.Installing) {
            installJob?.cancel()
            installJob = null
            _state.update {
                (it as AppDetailsState.Content).copy(installState = InstallState.NotInstalled)
            }
        } else {
            installJob = viewModelScope.launch { emulateInstall() }
        }
    }

    private suspend fun emulateInstall() {
        _state.update { (it as AppDetailsState.Content).copy(installState = InstallState.Installing(0)) }
        for (progress in 0..100 step 5) {
            delay(150)
            _state.update { (it as AppDetailsState.Content).copy(installState = InstallState.Installing(progress)) }
        }
        _state.update { (it as AppDetailsState.Content).copy(installState = InstallState.Installed) }
    }
}
