package com.example.myfirstapp.data.applist

import com.example.myfirstapp.domain.applist.AppListRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AppListRepositoryImplTest {

    private val repository: AppListRepository = AppListRepositoryImpl()

    @Test
    fun `getApps should return non-empty list`() = runTest {
        val result = repository.getApps().first()
        assertTrue(result.isNotEmpty())
    }

    @Test
    fun `getApps should return list of exactly 10 items`() = runTest {
        val result = repository.getApps().first()
        assertEquals(10, result.size)
    }

    @Test
    fun `getApps should contain specific item VKontakte`() = runTest {
        val result = repository.getApps().first()
        val vk = result.find { it.name == "ВКонтакте" }

        assertNotNull(vk)
        assertEquals("1", vk?.id)
    }

    @Test
    fun `getApps should return items with non-empty names`() = runTest {
        val result = repository.getApps().first()
        result.forEach { item ->
            assertTrue(item.name.isNotEmpty())
        }
    }

    @Test
    fun `getApps should return items with unique ids`() = runTest {
        val result = repository.getApps().first()
        val ids = result.map { it.id }
        val uniqueIds = ids.toSet()

        assertEquals(ids.size, uniqueIds.size)
    }
}