package com.example.myfirstapp.domain.applist

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetAppListUseCaseTest {

    private val mockRepository: AppListRepository = mockk()
    private val useCase = GetAppListUseCase(mockRepository)

    @Test
    fun `invoke should return flow from repository`() = runTest {
        val expectedList = listOf(AppListItem("1", "A", "B", "C", ""))
        every { mockRepository.getApps() } returns flowOf(expectedList)

        val result = useCase().first()
        assertEquals(expectedList, result)
    }

    @Test
    fun `invoke should call repository exactly once`() = runTest {
        every { mockRepository.getApps() } returns flowOf(emptyList())

        useCase().first()
        verify(exactly = 1) { mockRepository.getApps() }
    }

    @Test
    fun `invoke should handle empty list from repository`() = runTest {
        every { mockRepository.getApps() } returns flowOf(emptyList())

        val result = useCase().first()
        assertTrue(result.isEmpty())
    }

    @Test
    fun `invoke should return the same list reference`() = runTest {
        val expectedList = listOf(AppListItem("1", "A", "B", "C", ""))
        every { mockRepository.getApps() } returns flowOf(expectedList)

        val result = useCase().first()
        assertTrue(result === expectedList)
    }

    @Test
    fun `invoke should be able to return multiple items`() = runTest {
        val list = List(5) { AppListItem(it.toString(), "N", "D", "C", "") }
        every { mockRepository.getApps() } returns flowOf(list)

        val result = useCase().first()
        assertEquals(5, result.size)
    }
}