package com.example.data.catalog

import com.example.model.ColoringCategory
import com.example.model.ColoringPage
import com.example.model.ColoringRegion
import com.example.model.DetailSpec
import com.example.model.Pt
import com.example.model.ShapeSpec.*

object SeaNatureCatalog {

    val pages: List<ColoringPage> = seaAnimals() + flowersAndNature()

    private fun seaAnimals(): List<ColoringPage> = listOf(
        // 1. Fish
        ColoringPage(
            id = "sea_fish",
            title = "Fish",
            category = ColoringCategory.SEA_ANIMALS,
            regions = listOf(
                ColoringRegion("tail", "Tail Fin", "orange", Polygon(listOf(Pt(155f, 365f), Pt(315f, 520f), Pt(155f, 675f)), smooth = true)),
                ColoringRegion("top_fin", "Top Fin", "yellow", Leaf(520f, 315f, 195f, 92f, -12f)),
                ColoringRegion("body", "Fish Body", "sky_blue", Oval(545f, 520f, 265f, 185f)),
                ColoringRegion("stripe", "Stripe", "yellow", Oval(515f, 520f, 68f, 175f))
            ),
            details = listOf(DetailSpec.Dot(685f, 485f, 22f), DetailSpec.Smile(715f, 545f, 44f, 24f))
        ),
        // 2. Dolphin
        ColoringPage(
            id = "sea_dolphin",
            title = "Dolphin",
            category = ColoringCategory.SEA_ANIMALS,
            regions = listOf(
                ColoringRegion("fin", "Dorsal Fin", "blue", Polygon(listOf(Pt(455f, 365f), Pt(525f, 225f), Pt(595f, 385f)), smooth = true)),
                ColoringRegion("tail", "Tail", "blue", Polygon(listOf(Pt(165f, 565f), Pt(295f, 595f), Pt(205f, 745f)), smooth = true)),
                ColoringRegion("body", "Dolphin", "sky_blue", SvgPath("M 265 625 C 325 385 575 315 745 455 C 835 485 855 545 775 565 C 635 585 455 605 285 675 Z")),
                ColoringRegion("belly", "Belly", "white", Oval(565f, 535f, 155f, 55f, -8f))
            ),
            details = listOf(DetailSpec.Dot(685f, 475f, 16f), DetailSpec.Smile(725f, 515f, 42f, 18f))
        ),
        // 3. Whale
        ColoringPage(
            id = "sea_whale",
            title = "Whale",
            category = ColoringCategory.SEA_ANIMALS,
            regions = listOf(
                ColoringRegion("spout", "Water Spout", "sky_blue", Union(listOf(Leaf(445f, 225f, 135f, 55f, -135f), Leaf(555f, 225f, 135f, 55f, -45f)))),
                ColoringRegion("tail", "Tail", "dark_blue", Union(listOf(Leaf(765f, 495f, 155f, 75f, -55f), Leaf(815f, 585f, 155f, 75f, 25f)))),
                ColoringRegion("body", "Whale Body", "blue", SvgPath("M 185 555 C 185 365 445 315 625 435 C 715 495 745 615 725 685 C 585 765 185 755 185 555 Z")),
                ColoringRegion("belly", "Belly", "cream", Oval(415f, 665f, 195f, 75f))
            ),
            details = listOf(DetailSpec.Dot(325f, 535f, 20f), DetailSpec.Smile(315f, 615f, 75f, 26f))
        ),
        // 4. Octopus
        ColoringPage(
            id = "sea_octopus",
            title = "Octopus",
            category = ColoringCategory.SEA_ANIMALS,
            regions = listOf(
                ColoringRegion(
                    "tentacles", "Tentacles", "violet",
                    Union(
                        listOf(
                            Oval(255f, 685f, 52f, 155f, 35f),
                            Oval(375f, 725f, 52f, 155f, 15f),
                            Oval(500f, 745f, 52f, 155f, 0f),
                            Oval(625f, 725f, 52f, 155f, -15f),
                            Oval(745f, 685f, 52f, 155f, -35f)
                        )
                    )
                ),
                ColoringRegion("head", "Octopus Head", "purple", Circle(500f, 435f, 215f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 435f, 130f, 22f), DetailSpec.Smile(500f, 495f, 64f, 36f))
        ),
        // 5. Turtle
        ColoringPage(
            id = "sea_turtle",
            title = "Turtle",
            category = ColoringCategory.SEA_ANIMALS,
            regions = listOf(
                ColoringRegion("flippers", "Flippers", "light_green", Union(listOf(Oval(325f, 685f, 88f, 48f, -20f), Oval(655f, 685f, 88f, 48f, 20f)))),
                ColoringRegion("head", "Turtle Head", "light_green", Circle(775f, 545f, 95f)),
                ColoringRegion("shell", "Turtle Shell", "green", ArcBand(485f, 645f, 265f, 0f, 180f, 180f)),
                ColoringRegion("pattern", "Shell Pattern", "dark_green", Union(listOf(Circle(395f, 535f, 52f), Circle(525f, 485f, 58f), Circle(615f, 555f, 48f))))
            ),
            details = listOf(DetailSpec.Dot(805f, 525f, 15f), DetailSpec.Smile(805f, 565f, 34f, 18f))
        ),
        // 6. Crab
        ColoringPage(
            id = "sea_crab",
            title = "Crab",
            category = ColoringCategory.SEA_ANIMALS,
            regions = listOf(
                ColoringRegion("claws", "Claws", "coral", Union(listOf(Circle(265f, 315f, 95f), Circle(735f, 315f, 95f)))),
                ColoringRegion("legs", "Legs", "orange", Union(listOf(Oval(245f, 655f, 95f, 32f, -25f), Oval(755f, 655f, 95f, 32f, 25f), Oval(275f, 755f, 95f, 32f, -35f), Oval(725f, 755f, 95f, 32f, 35f)))),
                ColoringRegion("body", "Crab Shell", "red", Oval(500f, 585f, 255f, 175f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 455f, 145f, 20f), DetailSpec.Smile(500f, 605f, 72f, 36f))
        ),
        // 7. Starfish
        ColoringPage(
            id = "sea_starfish",
            title = "Starfish",
            category = ColoringCategory.SEA_ANIMALS,
            regions = listOf(
                ColoringRegion("body", "Starfish", "orange", Star(500f, 520f, 355f, 165f, 5)),
                ColoringRegion("center", "Center", "yellow", Circle(500f, 525f, 125f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 505f, 82f, 16f), DetailSpec.Smile(500f, 548f, 44f, 24f))
        ),
        // 8. Seahorse
        ColoringPage(
            id = "sea_seahorse",
            title = "Seahorse",
            category = ColoringCategory.SEA_ANIMALS,
            regions = listOf(
                ColoringRegion("fin", "Back Fin", "turquoise", Leaf(335f, 515f, 155f, 85f, -155f)),
                ColoringRegion("body", "Seahorse", "yellow", SvgPath("M 515 215 C 625 215 655 325 585 415 C 645 485 655 615 565 715 C 515 765 555 835 615 805 C 645 845 555 885 475 835 C 395 785 415 655 465 575 C 405 495 405 335 515 215 Z")),
                ColoringRegion("snout", "Snout", "orange", RoundRect(585f, 275f, 735f, 335f, 26f))
            ),
            details = listOf(DetailSpec.Dot(545f, 285f, 16f))
        ),
        // 9. Jellyfish
        ColoringPage(
            id = "sea_jellyfish",
            title = "Jellyfish",
            category = ColoringCategory.SEA_ANIMALS,
            regions = listOf(
                ColoringRegion("tentacles", "Ribbons", "violet", Union(listOf(RoundRect(315f, 525f, 375f, 835f, 28f), RoundRect(465f, 525f, 535f, 865f, 28f), RoundRect(625f, 525f, 685f, 835f, 28f)))),
                ColoringRegion("bell", "Jellyfish Bell", "pink", ArcBand(500f, 535f, 265f, 0f, 180f, 180f)),
                ColoringRegion("spots", "Glow Dots", "sky_blue", Union(listOf(Circle(405f, 395f, 44f), Circle(595f, 395f, 44f))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 445f, 105f, 16f), DetailSpec.Smile(500f, 485f, 48f, 24f))
        ),
        // 10. Shark
        ColoringPage(
            id = "sea_shark",
            title = "Shark",
            category = ColoringCategory.SEA_ANIMALS,
            regions = listOf(
                ColoringRegion("fin", "Shark Fin", "grey", Polygon(listOf(Pt(445f, 375f), Pt(525f, 205f), Pt(605f, 385f)), smooth = true)),
                ColoringRegion("tail", "Tail Fin", "grey", Polygon(listOf(Pt(145f, 395f), Pt(295f, 535f), Pt(155f, 685f)), smooth = true)),
                ColoringRegion("body", "Shark Body", "blue", Oval(535f, 535f, 295f, 165f)),
                ColoringRegion("belly", "Belly", "white", Oval(555f, 615f, 215f, 68f))
            ),
            details = listOf(DetailSpec.Dot(705f, 495f, 18f), DetailSpec.Smile(715f, 565f, 62f, 26f))
        ),
        // 11. Lobster
        ColoringPage(
            id = "sea_lobster",
            title = "Lobster",
            category = ColoringCategory.SEA_ANIMALS,
            regions = listOf(
                ColoringRegion("claws", "Big Claws", "red", Union(listOf(Oval(295f, 285f, 78f, 105f, -25f), Oval(705f, 285f, 78f, 105f, 25f)))),
                ColoringRegion("body", "Lobster Body", "red", Oval(500f, 525f, 145f, 215f)),
                ColoringRegion("tail", "Tail Fan", "coral", Oval(500f, 785f, 165f, 82f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 415f, 88f, 15f), DetailSpec.Smile(500f, 455f, 42f, 22f))
        )
    )

    private fun flowersAndNature(): List<ColoringPage> = listOf(
        // 1. Rose
        ColoringPage(
            id = "nature_rose",
            title = "Rose",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("stem", "Stem", "green", RoundRect(475f, 535f, 525f, 865f, 18f)),
                ColoringRegion("leaves", "Leaves", "green", Union(listOf(Leaf(375f, 685f, 175f, 78f, 25f), Leaf(625f, 725f, 175f, 78f, -25f)))),
                ColoringRegion("outer_petals", "Outer Petals", "red", Circle(500f, 385f, 205f)),
                ColoringRegion("inner_petals", "Rose Heart", "coral", Circle(500f, 375f, 125f))
            ),
            details = listOf(DetailSpec.Smile(500f, 375f, 58f, 42f, 0f, 290f))
        ),
        // 2. Sunflower
        ColoringPage(
            id = "nature_sunflower",
            title = "Sunflower",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("stem", "Stem", "green", RoundRect(475f, 585f, 525f, 875f, 18f)),
                ColoringRegion("leaf", "Leaf", "light_green", Leaf(615f, 735f, 185f, 82f, -24f)),
                ColoringRegion("petals", "Yellow Petals", "yellow", Star(500f, 405f, 275f, 185f, 12)),
                ColoringRegion("center", "Center", "brown", Circle(500f, 405f, 145f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 390f, 88f, 16f), DetailSpec.Smile(500f, 435f, 48f, 28f))
        ),
        // 3. Lotus
        ColoringPage(
            id = "nature_lotus",
            title = "Lotus",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("pad", "Lily Pad", "green", Oval(500f, 745f, 345f, 105f)),
                ColoringRegion("side_petals", "Outer Petals", "pink", Union(listOf(Leaf(325f, 575f, 245f, 115f, 155f), Leaf(675f, 575f, 245f, 115f, 25f)))),
                ColoringRegion("mid_petals", "Middle Petals", "magenta", Union(listOf(Leaf(405f, 505f, 245f, 115f, 120f), Leaf(595f, 505f, 245f, 115f, 60f)))),
                ColoringRegion("center_petal", "Center Petal", "pink", Leaf(500f, 465f, 265f, 125f, 90f))
            )
        ),
        // 4. Tulip
        ColoringPage(
            id = "nature_tulip",
            title = "Tulip",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("stem", "Stem", "green", RoundRect(475f, 535f, 525f, 875f, 18f)),
                ColoringRegion("leaves", "Leaves", "light_green", Union(listOf(Leaf(385f, 735f, 205f, 85f, 45f), Leaf(615f, 735f, 205f, 85f, -45f)))),
                ColoringRegion("flower", "Tulip Cup", "magenta", SvgPath("M 315 325 C 315 545 405 605 500 605 C 595 605 685 545 685 325 L 595 405 L 500 255 L 405 405 Z"))
            )
        ),
        // 5. Butterfly
        ColoringPage(
            id = "nature_butterfly",
            title = "Butterfly",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("upper_wings", "Top Wings", "pink", Union(listOf(Oval(305f, 415f, 175f, 145f, -20f), Oval(695f, 415f, 175f, 145f, 20f)))),
                ColoringRegion("lower_wings", "Bottom Wings", "violet", Union(listOf(Circle(345f, 635f, 125f), Circle(655f, 635f, 125f)))),
                ColoringRegion("spots", "Wing Dots", "yellow", Union(listOf(Circle(295f, 410f, 58f), Circle(705f, 410f, 58f)))),
                ColoringRegion("body", "Butterfly Body", "purple", Oval(500f, 535f, 55f, 215f))
            ),
            details = listOf(
                DetailSpec.CurvePath("M 480 335 Q 435 225 395 235", 10f),
                DetailSpec.CurvePath("M 520 335 Q 565 225 605 235", 10f)
            )
        ),
        // 6. Tree
        ColoringPage(
            id = "nature_tree",
            title = "Tree",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("ground", "Grass", "light_green", Oval(500f, 845f, 375f, 75f)),
                ColoringRegion("trunk", "Tree Trunk", "brown", RoundRect(435f, 495f, 565f, 845f, 24f)),
                ColoringRegion("canopy", "Tree Leaves", "green", Cloud(500f, 385f, 595f, 445f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 645f, 70f, 13f), DetailSpec.Smile(500f, 680f, 32f, 18f))
        ),
        // 7. Rainbow
        ColoringPage(
            id = "nature_rainbow",
            title = "Rainbow",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("band1", "Red Arch", "red", ArcBand(500f, 695f, 385f, 315f, 180f, 180f)),
                ColoringRegion("band2", "Orange Arch", "orange", ArcBand(500f, 695f, 315f, 245f, 180f, 180f)),
                ColoringRegion("band3", "Yellow Arch", "yellow", ArcBand(500f, 695f, 245f, 175f, 180f, 180f)),
                ColoringRegion("band4", "Green Arch", "green", ArcBand(500f, 695f, 175f, 105f, 180f, 180f)),
                ColoringRegion("band5", "Blue Arch", "sky_blue", ArcBand(500f, 695f, 105f, 45f, 180f, 180f)),
                ColoringRegion("clouds", "Fluffy Clouds", "white", Union(listOf(Cloud(225f, 695f, 245f, 155f), Cloud(775f, 695f, 245f, 155f))))
            )
        ),
        // 8. Cloud
        ColoringPage(
            id = "nature_cloud",
            title = "Cloud",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("cloud", "Happy Cloud", "sky_blue", Cloud(500f, 455f, 645f, 415f)),
                ColoringRegion("drops", "Raindrops", "blue", Union(listOf(Teardrop(345f, 755f, 72f, 115f), Teardrop(500f, 795f, 72f, 115f), Teardrop(655f, 755f, 72f, 115f))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 455f, 145f, 19f), DetailSpec.Smile(500f, 505f, 64f, 36f))
        ),
        // 9. Sun
        ColoringPage(
            id = "nature_sun",
            title = "Sun",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("rays", "Sun Rays", "orange", Star(500f, 500f, 385f, 255f, 12)),
                ColoringRegion("face", "Sunny Face", "yellow", Circle(500f, 500f, 225f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 475f, 125f, 20f), DetailSpec.Smile(500f, 535f, 68f, 38f))
        ),
        // 10. Moon
        ColoringPage(
            id = "nature_moon",
            title = "Moon",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("moon", "Crescent Moon", "yellow", Crescent(475f, 515f, 295f, 0.42f, -0.08f)),
                ColoringRegion("star1", "Big Star", "gold", Star(685f, 345f, 95f, 45f, 5)),
                ColoringRegion("star2", "Little Star", "gold", Star(735f, 555f, 65f, 30f, 5))
            ),
            details = listOf(DetailSpec.Dot(355f, 475f, 16f), DetailSpec.Smile(375f, 545f, 42f, 22f))
        ),
        // 11. Mountain
        ColoringPage(
            id = "nature_mountain",
            title = "Mountain",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("sun", "Sun", "yellow", Circle(745f, 255f, 95f)),
                ColoringRegion("left_mtn", "Left Mountain", "brown", Polygon(listOf(Pt(125f, 825f), Pt(365f, 365f), Pt(605f, 825f)))),
                ColoringRegion("right_mtn", "Big Mountain", "tan", Polygon(listOf(Pt(345f, 825f), Pt(625f, 275f), Pt(885f, 825f)))),
                ColoringRegion("snow", "Snow Cap", "white", Polygon(listOf(Pt(540f, 445f), Pt(625f, 275f), Pt(710f, 445f), Pt(655f, 415f), Pt(625f, 465f), Pt(585f, 415f))))
            )
        ),
        // 12. Mushroom
        ColoringPage(
            id = "nature_mushroom",
            title = "Mushroom",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("stem", "Stem", "cream", RoundRect(385f, 515f, 615f, 855f, 65f)),
                ColoringRegion("cap", "Mushroom Cap", "red", ArcBand(500f, 555f, 335f, 0f, 180f, 180f)),
                ColoringRegion("spots", "Polka Dots", "white", Union(listOf(Circle(345f, 445f, 55f), Circle(500f, 335f, 62f), Circle(655f, 445f, 55f))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 665f, 92f, 16f), DetailSpec.Smile(500f, 715f, 46f, 26f))
        ),
        // 13. Cactus
        ColoringPage(
            id = "nature_cactus",
            title = "Cactus",
            category = ColoringCategory.FLOWERS_NATURE,
            regions = listOf(
                ColoringRegion("pot", "Flower Pot", "orange", Polygon(listOf(Pt(325f, 665f), Pt(675f, 665f), Pt(625f, 865f), Pt(375f, 865f)))),
                ColoringRegion("cactus", "Cactus", "green", Union(listOf(RoundRect(425f, 235f, 575f, 675f, 75f), RoundRect(275f, 375f, 435f, 465f, 45f), RoundRect(275f, 305f, 365f, 465f, 45f), RoundRect(565f, 415f, 725f, 505f, 45f), RoundRect(635f, 335f, 725f, 505f, 45f)))),
                ColoringRegion("flower", "Cactus Flower", "pink", Star(500f, 215f, 78f, 42f, 6))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 435f, 75f, 14f), DetailSpec.Smile(500f, 475f, 36f, 20f))
        )
    )
}
