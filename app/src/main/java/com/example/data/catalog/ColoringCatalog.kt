package com.example.data.catalog

import com.example.model.ColoringCategory
import com.example.model.ColoringPage

/**
 * Complete library of 150+ real, enclosed-region vector coloring illustrations
 * organized across 16 kid-friendly categories.
 */
object ColoringCatalog {

    val allPages: List<ColoringPage> by lazy {
        FruitsVegetablesCatalog.pages +
            BirdsAnimalsCatalog.pages +
            SeaNatureCatalog.pages +
            VehiclesFoodCatalog.pages +
            ObjectsThemesCatalog.pages +
            CelebrationsFantasyCatalog.pages
    }

    private val byIdMap: Map<String, ColoringPage> by lazy {
        allPages.associateBy { it.id }
    }

    fun getById(id: String): ColoringPage = byIdMap[id] ?: allPages.first()

    fun getByCategory(category: ColoringCategory): List<ColoringPage> =
        allPages.filter { it.category == category }

    fun getNextPage(currentId: String): ColoringPage {
        val index = allPages.indexOfFirst { it.id == currentId }
        return if (index in allPages.indices) {
            allPages[(index + 1) % allPages.size]
        } else {
            allPages.first()
        }
    }

    fun defaultStarterPage(): ColoringPage = getById("fruit_apple")
}
