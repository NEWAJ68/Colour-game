package com.example

import com.example.data.catalog.ColoringCatalog
import com.example.engine.ArtworkRenderer
import com.example.model.ColoringCategory
import com.example.model.ColoringStroke
import com.example.model.PencilPalette
import com.example.model.StrokePoint
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MagicPencilWorldTest {

    @Test
    fun `catalog contains at least 150 unique illustrations across all 16 categories`() {
        val pages = ColoringCatalog.allPages
        assertTrue("Expected >= 150 pages, got ${pages.size}", pages.size >= 150)

        val uniqueIds = pages.map { it.id }.toSet()
        assertEquals("All page IDs must be unique", pages.size, uniqueIds.size)

        val validPencilIds = PencilPalette.pencils.map { it.id }.toSet()
        assertTrue("Expected at least 24 pencils", validPencilIds.size >= 24)

        for (category in ColoringCategory.entries) {
            val catPages = ColoringCatalog.getByCategory(category)
            assertTrue("Category ${category.displayName} must not be empty", catPages.isNotEmpty())
        }

        for (page in pages) {
            assertTrue("Page ${page.id} must have >= 2 enclosed regions", page.regions.size >= 2)
            for (region in page.regions) {
                assertTrue("Region name blank in ${page.id}", region.name.isNotBlank())
                assertTrue(
                    "Invalid suggested color ${region.suggestedColorId} in ${page.id}",
                    region.suggestedColorId in validPencilIds
                )
            }
        }
    }

    @Test
    fun `apple has separate enclosed regions suggesting red green and brown in order`() {
        val apple = ColoringCatalog.getById("fruit_apple")
        assertEquals("Apple", apple.title)
        assertEquals(3, apple.regions.size)
        assertEquals("red", apple.regions[0].suggestedColorId)
        assertEquals("green", apple.regions[1].suggestedColorId)
        assertEquals("brown", apple.regions[2].suggestedColorId)

        val requiredIds = apple.regions.map { it.suggestedColorId }.distinct()
        assertEquals(listOf("red", "green", "brown"), requiredIds)
    }

    @Test
    fun `stroke serialization roundtrip preserves region clipping and coordinates`() {
        val original = listOf(
            ColoringStroke(
                regionId = "body",
                colorArgb = 0xFFE63946.toInt(),
                isEraser = false,
                brushWidthNormalized = 90f,
                points = listOf(StrokePoint(450f, 520f), StrokePoint(550f, 540f))
            ),
            ColoringStroke(
                regionId = "leaf",
                colorArgb = 0xFF2B9348.toInt(),
                isEraser = false,
                brushWidthNormalized = 62f,
                points = listOf(StrokePoint(615f, 225f))
            )
        )
        val encoded = ArtworkRenderer.serializeStrokes(original)
        val decoded = ArtworkRenderer.deserializeStrokes(encoded)
        assertEquals(2, decoded.size)
        assertEquals("body", decoded[0].regionId)
        assertEquals(0xFFE63946.toInt(), decoded[0].colorArgb)
        assertEquals(2, decoded[0].points.size)
        assertEquals("leaf", decoded[1].regionId)
        assertEquals(1, decoded[1].points.size)
    }

    @Test
    fun `next picture cycles through entire coloring library`() {
        val first = ColoringCatalog.allPages.first()
        val last = ColoringCatalog.allPages.last()
        assertEquals(first.id, ColoringCatalog.getNextPage(last.id).id)
        assertEquals(ColoringCatalog.allPages[1].id, ColoringCatalog.getNextPage(first.id).id)
    }
}
