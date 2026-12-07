package com.example.myfirstapp.data.applist

import com.example.myfirstapp.domain.applist.AppListItem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AppListItemMapperTest {

    @Test
    fun `toDomain should map all fields correctly`() {
        val dto = AppListItemDto("10", "Test App", "Desc", "Cat", "url")
        val domain = dto.toDomain()

        assertEquals("10", domain.id)
        assertEquals("Test App", domain.name)
        assertEquals("Desc", domain.description)
        assertEquals("Cat", domain.category)
        assertEquals("url", domain.iconUrl)
    }

    @Test
    fun `toDomain should set rating to null by default`() {
        val dto = AppListItemDto("1", "Name", "Desc", "Cat", "url")
        val domain = dto.toDomain()
        assertNull(domain.rating)
    }

    @Test
    fun `toDomain should handle empty strings correctly`() {
        val dto = AppListItemDto("", "", "", "", "")
        val domain = dto.toDomain()
        assertEquals("", domain.id)
        assertEquals("", domain.name)
    }

    @Test
    fun `toDomain should not change id format`() {
        val dto = AppListItemDto("id-123", "Name", "Desc", "Cat", "url")
        val domain = dto.toDomain()
        assertEquals("id-123", domain.id)
    }

    @Test
    fun `toDomain should return instance of AppListItem`() {
        val dto = AppListItemDto("1", "Name", "Desc", "Cat", "url")
        val domain = dto.toDomain()
        assertTrue(domain is AppListItem)
    }
}