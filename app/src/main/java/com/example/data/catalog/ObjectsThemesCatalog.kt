package com.example.data.catalog

import com.example.model.ColoringCategory
import com.example.model.ColoringPage
import com.example.model.ColoringRegion
import com.example.model.DetailSpec
import com.example.model.Pt
import com.example.model.ShapeSpec.*

object ObjectsThemesCatalog {

    val pages: List<ColoringPage> = everydayObjects() + underwaterWorld() + space() + dinosaurs()

    private fun everydayObjects(): List<ColoringPage> = listOf(
        // 1. House
        ColoringPage(
            id = "obj_house",
            title = "House",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("chimney", "Chimney", "brown", RoundRect(645f, 215f, 735f, 415f, 14f)),
                ColoringRegion("roof", "Roof", "red", Polygon(listOf(Pt(155f, 465f), Pt(500f, 185f), Pt(845f, 465f)))),
                ColoringRegion("walls", "House Walls", "yellow", RoundRect(235f, 455f, 765f, 845f, 22f)),
                ColoringRegion("door", "Front Door", "brown", RoundRect(435f, 605f, 565f, 845f, 28f)),
                ColoringRegion("windows", "Windows", "sky_blue", Union(listOf(RoundRect(285f, 525f, 395f, 635f, 16f), RoundRect(605f, 525f, 715f, 635f, 16f))))
            )
        ),
        // 2. Ball
        ColoringPage(
            id = "obj_ball",
            title = "Ball",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("left", "Red Panel", "red", ArcBand(500f, 500f, 325f, 0f, 135f, 120f)),
                ColoringRegion("top", "Yellow Panel", "yellow", ArcBand(500f, 500f, 325f, 0f, 255f, 120f)),
                ColoringRegion("right", "Blue Panel", "blue", ArcBand(500f, 500f, 325f, 0f, 15f, 120f)),
                ColoringRegion("center", "Center Circle", "white", Circle(500f, 500f, 105f))
            )
        ),
        // 3. Kite
        ColoringPage(
            id = "obj_kite",
            title = "Kite",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("top_l", "Top Left", "red", Polygon(listOf(Pt(500f, 155f), Pt(500f, 465f), Pt(255f, 465f)))),
                ColoringRegion("top_r", "Top Right", "yellow", Polygon(listOf(Pt(500f, 155f), Pt(745f, 465f), Pt(500f, 465f)))),
                ColoringRegion("bot_l", "Bottom Left", "sky_blue", Polygon(listOf(Pt(255f, 465f), Pt(500f, 465f), Pt(500f, 755f)))),
                ColoringRegion("bot_r", "Bottom Right", "green", Polygon(listOf(Pt(500f, 465f), Pt(745f, 465f), Pt(500f, 755f)))),
                ColoringRegion("bows", "Tail Bows", "pink", Union(listOf(Circle(545f, 825f, 45f), Circle(645f, 865f, 45f))))
            ),
            details = listOf(DetailSpec.CurvePath("M 500 755 Q 545 845 695 875", 10f))
        ),
        // 4. Umbrella
        ColoringPage(
            id = "obj_umbrella",
            title = "Umbrella",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("handle", "Handle", "brown", RoundRect(475f, 525f, 525f, 855f, 22f)),
                ColoringRegion("left", "Left Canopy", "red", ArcBand(500f, 535f, 335f, 0f, 180f, 60f)),
                ColoringRegion("mid", "Center Canopy", "yellow", ArcBand(500f, 535f, 335f, 0f, 240f, 60f)),
                ColoringRegion("right", "Right Canopy", "blue", ArcBand(500f, 535f, 335f, 0f, 300f, 60f))
            ),
            details = listOf(DetailSpec.CurvePath("M 500 845 Q 500 905 435 885", 16f))
        ),
        // 5. Clock
        ColoringPage(
            id = "obj_clock",
            title = "Clock",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("bells", "Alarm Bells", "gold", Union(listOf(Circle(285f, 255f, 88f), Circle(715f, 255f, 88f)))),
                ColoringRegion("frame", "Clock Frame", "red", Circle(500f, 545f, 305f)),
                ColoringRegion("face", "Clock Face", "white", Circle(500f, 545f, 235f))
            ),
            details = listOf(
                DetailSpec.Line(500f, 545f, 500f, 385f, 14f),
                DetailSpec.Line(500f, 545f, 635f, 545f, 14f),
                DetailSpec.Dot(500f, 545f, 20f)
            )
        ),
        // 6. School Bag
        ColoringPage(
            id = "obj_school_bag",
            title = "School Bag",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("handle", "Handle", "orange", ArcBand(500f, 275f, 115f, 65f, 180f, 180f)),
                ColoringRegion("body", "Backpack", "blue", RoundRect(245f, 265f, 755f, 845f, 95f)),
                ColoringRegion("flap", "Top Flap", "sky_blue", RoundRect(265f, 285f, 735f, 485f, 75f)),
                ColoringRegion("pocket", "Front Pocket", "yellow", RoundRect(315f, 555f, 685f, 785f, 42f))
            )
        ),
        // 7. Shoes
        ColoringPage(
            id = "obj_shoes",
            title = "Shoes",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("sole", "Shoe Sole", "white", RoundRect(175f, 655f, 835f, 765f, 42f)),
                ColoringRegion("upper", "Sneaker", "red", SvgPath("M 205 665 L 225 385 L 435 385 L 555 515 L 815 555 Q 845 615 815 665 Z")),
                ColoringRegion("toe", "Toe Cap", "yellow", Circle(765f, 615f, 72f))
            ),
            details = listOf(DetailSpec.Line(445f, 455f, 525f, 455f, 10f), DetailSpec.Line(485f, 505f, 565f, 505f, 10f))
        ),
        // 8. Cup
        ColoringPage(
            id = "obj_cup",
            title = "Cup",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("handle", "Cup Handle", "yellow", ArcBand(715f, 545f, 145f, 82f, -90f, 180f)),
                ColoringRegion("body", "Mug Body", "sky_blue", RoundRect(245f, 345f, 715f, 785f, 65f)),
                ColoringRegion("heart", "Heart Badge", "red", Heart(480f, 565f, 175f, 165f))
            )
        ),
        // 9. Teddy Bear
        ColoringPage(
            id = "obj_teddy_bear",
            title = "Teddy Bear",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("ears", "Ears", "brown", Union(listOf(Circle(355f, 235f, 75f), Circle(645f, 235f, 75f)))),
                ColoringRegion("body", "Teddy Body", "brown", Oval(500f, 665f, 215f, 195f)),
                ColoringRegion("belly", "Tummy", "tan", Oval(500f, 675f, 125f, 125f)),
                ColoringRegion("head", "Head", "brown", Circle(500f, 365f, 165f)),
                ColoringRegion("snout", "Snout", "cream", Oval(500f, 415f, 78f, 55f)),
                ColoringRegion("bow", "Bow Tie", "red", Union(listOf(Polygon(listOf(Pt(395f, 505f), Pt(500f, 545f), Pt(395f, 585f))), Polygon(listOf(Pt(605f, 505f), Pt(500f, 545f), Pt(605f, 585f))))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 345f, 105f, 17f), DetailSpec.Dot(500f, 395f, 16f), DetailSpec.Smile(500f, 425f, 42f, 22f))
        ),
        // 10. Toy (Toy Blocks)
        ColoringPage(
            id = "obj_toy",
            title = "Toy",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("block_top", "Top Block", "yellow", RoundRect(365f, 225f, 635f, 485f, 28f)),
                ColoringRegion("block_l", "Left Block", "red", RoundRect(215f, 495f, 485f, 765f, 28f)),
                ColoringRegion("block_r", "Right Block", "blue", RoundRect(515f, 495f, 785f, 765f, 28f)),
                ColoringRegion("star", "Block Star", "orange", Star(500f, 355f, 78f, 38f, 5))
            )
        ),
        // 11. Pencil
        ColoringPage(
            id = "obj_pencil",
            title = "Pencil",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("eraser", "Pink Eraser", "pink", RoundRect(395f, 165f, 605f, 275f, 42f)),
                ColoringRegion("ferrule", "Metal Band", "silver", RoundRect(395f, 265f, 605f, 335f, 12f)),
                ColoringRegion("barrel", "Pencil Body", "yellow", RoundRect(395f, 335f, 605f, 685f, 12f)),
                ColoringRegion("wood", "Wood Cone", "peach", Polygon(listOf(Pt(395f, 685f), Pt(605f, 685f), Pt(500f, 865f)))),
                ColoringRegion("tip", "Color Tip", "red", Polygon(listOf(Pt(455f, 785f), Pt(545f, 785f), Pt(500f, 865f))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 495f, 88f, 16f), DetailSpec.Smile(500f, 545f, 44f, 24f))
        ),
        // 12. Book
        ColoringPage(
            id = "obj_book",
            title = "Book",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("cover", "Book Cover", "purple", RoundRect(165f, 265f, 835f, 765f, 32f)),
                ColoringRegion("left_page", "Left Page", "cream", RoundRect(205f, 305f, 490f, 725f, 18f)),
                ColoringRegion("right_page", "Right Page", "white", RoundRect(510f, 305f, 795f, 725f, 18f)),
                ColoringRegion("bookmark", "Ribbon", "red", Polygon(listOf(Pt(595f, 265f), Pt(665f, 265f), Pt(665f, 475f), Pt(630f, 435f), Pt(595f, 475f))))
            )
        ),
        // 13. Chair
        ColoringPage(
            id = "obj_chair",
            title = "Chair",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("back", "Chair Back", "orange", RoundRect(305f, 185f, 695f, 495f, 36f)),
                ColoringRegion("seat", "Seat", "yellow", RoundRect(275f, 485f, 725f, 585f, 24f)),
                ColoringRegion("legs", "Chair Legs", "brown", Union(listOf(RoundRect(315f, 585f, 385f, 855f, 18f), RoundRect(615f, 585f, 685f, 855f, 18f))))
            )
        ),
        // 14. Table
        ColoringPage(
            id = "obj_table",
            title = "Table",
            category = ColoringCategory.EVERYDAY_OBJECTS,
            regions = listOf(
                ColoringRegion("top", "Table Top", "tan", RoundRect(145f, 345f, 855f, 455f, 28f)),
                ColoringRegion("legs", "Table Legs", "brown", Union(listOf(RoundRect(205f, 455f, 285f, 815f, 18f), RoundRect(715f, 455f, 795f, 815f, 18f)))),
                ColoringRegion("vase", "Flower Vase", "sky_blue", Oval(500f, 265f, 68f, 85f))
            )
        )
    )

    private fun underwaterWorld(): List<ColoringPage> = listOf(
        ColoringPage(
            id = "uw_coral_reef",
            title = "Coral Reef",
            category = ColoringCategory.UNDERWATER_WORLD,
            regions = listOf(
                ColoringRegion("sand", "Sea Floor", "yellow", Oval(500f, 815f, 395f, 105f)),
                ColoringRegion("coral_l", "Pink Coral", "coral", Union(listOf(RoundRect(265f, 415f, 345f, 755f, 40f), RoundRect(195f, 495f, 325f, 565f, 35f)))),
                ColoringRegion("coral_r", "Purple Coral", "violet", Union(listOf(RoundRect(645f, 385f, 735f, 755f, 42f), RoundRect(675f, 485f, 805f, 555f, 35f)))),
                ColoringRegion("fish", "Reef Fish", "orange", Oval(500f, 435f, 125f, 82f))
            ),
            details = listOf(DetailSpec.Dot(555f, 415f, 14f))
        ),
        ColoringPage(
            id = "uw_treasure_chest",
            title = "Treasure Chest",
            category = ColoringCategory.UNDERWATER_WORLD,
            regions = listOf(
                ColoringRegion("lid", "Chest Lid", "brown", ArcBand(500f, 475f, 295f, 0f, 180f, 180f)),
                ColoringRegion("gold", "Gold Coins", "gold", Cloud(500f, 485f, 515f, 155f)),
                ColoringRegion("box", "Chest Box", "brown", RoundRect(205f, 485f, 795f, 805f, 32f)),
                ColoringRegion("lock", "Golden Lock", "yellow", RoundRect(445f, 525f, 555f, 655f, 22f))
            )
        ),
        ColoringPage(
            id = "uw_submarine",
            title = "Submarine",
            category = ColoringCategory.UNDERWATER_WORLD,
            regions = listOf(
                ColoringRegion("scope", "Periscope", "orange", RoundRect(465f, 205f, 535f, 365f, 18f)),
                ColoringRegion("tower", "Top Hatch", "yellow", RoundRect(405f, 335f, 595f, 465f, 28f)),
                ColoringRegion("hull", "Submarine", "yellow", Oval(500f, 565f, 335f, 175f)),
                ColoringRegion("windows", "Portholes", "sky_blue", Union(listOf(Circle(355f, 565f, 65f), Circle(500f, 565f, 65f), Circle(645f, 565f, 65f))))
            )
        ),
        ColoringPage(
            id = "uw_mermaid_shell",
            title = "Mermaid Shell",
            category = ColoringCategory.UNDERWATER_WORLD,
            regions = listOf(
                ColoringRegion("shell", "Scallop Shell", "pink", ArcBand(500f, 685f, 365f, 0f, 195f, 150f)),
                ColoringRegion("base", "Shell Base", "coral", RoundRect(365f, 665f, 635f, 795f, 36f)),
                ColoringRegion("pearl", "Magic Pearl", "cream", Circle(500f, 535f, 115f))
            )
        ),
        ColoringPage(
            id = "uw_clownfish",
            title = "Clownfish",
            category = ColoringCategory.UNDERWATER_WORLD,
            regions = listOf(
                ColoringRegion("tail", "Tail Fin", "orange", Polygon(listOf(Pt(155f, 385f), Pt(315f, 525f), Pt(155f, 665f)), smooth = true)),
                ColoringRegion("body", "Fish Body", "orange", Oval(545f, 525f, 265f, 175f)),
                ColoringRegion("stripes", "White Stripes", "white", Union(listOf(RoundRect(415f, 365f, 485f, 685f, 24f), RoundRect(585f, 375f, 655f, 675f, 24f))))
            ),
            details = listOf(DetailSpec.Dot(725f, 495f, 18f), DetailSpec.Smile(745f, 545f, 36f, 20f))
        ),
        ColoringPage(
            id = "uw_sea_anemone",
            title = "Sea Anemone",
            category = ColoringCategory.UNDERWATER_WORLD,
            regions = listOf(
                ColoringRegion("rock", "Sea Rock", "grey", Oval(500f, 765f, 315f, 115f)),
                ColoringRegion("arms", "Wavy Arms", "magenta", Union(listOf(Oval(285f, 515f, 52f, 205f, -24f), Oval(425f, 455f, 52f, 225f, -8f), Oval(575f, 455f, 52f, 225f, 8f), Oval(715f, 515f, 52f, 205f, 24f)))),
                ColoringRegion("center", "Base", "pink", Oval(500f, 645f, 195f, 125f))
            )
        )
    )

    private fun space(): List<ColoringPage> = listOf(
        ColoringPage(
            id = "space_rocket",
            title = "Rocket Ship",
            category = ColoringCategory.SPACE,
            regions = listOf(
                ColoringRegion("flame", "Rocket Fire", "orange", Polygon(listOf(Pt(405f, 705f), Pt(595f, 705f), Pt(500f, 895f)), smooth = true)),
                ColoringRegion("fins", "Side Fins", "red", Union(listOf(Polygon(listOf(Pt(355f, 535f), Pt(225f, 735f), Pt(375f, 695f))), Polygon(listOf(Pt(645f, 535f), Pt(775f, 735f), Pt(625f, 695f)))))),
                ColoringRegion("body", "Rocket Body", "silver", Oval(500f, 465f, 165f, 285f)),
                ColoringRegion("nose", "Nose Cone", "red", Polygon(listOf(Pt(395f, 295f), Pt(500f, 135f), Pt(605f, 295f)))),
                ColoringRegion("window", "Space Window", "sky_blue", Circle(500f, 455f, 88f))
            )
        ),
        ColoringPage(
            id = "space_saturn",
            title = "Saturn Planet",
            category = ColoringCategory.SPACE,
            regions = listOf(
                ColoringRegion("planet", "Planet", "orange", Circle(500f, 505f, 235f)),
                ColoringRegion("ring", "Planet Ring", "yellow", Oval(500f, 525f, 385f, 88f, -18f)),
                ColoringRegion("stars", "Stars", "gold", Union(listOf(Star(235f, 265f, 62f, 28f, 5), Star(785f, 735f, 62f, 28f, 5))))
            )
        ),
        ColoringPage(
            id = "space_astronaut",
            title = "Astronaut",
            category = ColoringCategory.SPACE,
            regions = listOf(
                ColoringRegion("suit", "Space Suit", "white", RoundRect(315f, 565f, 685f, 845f, 65f)),
                ColoringRegion("helmet", "Helmet", "silver", Circle(500f, 375f, 215f)),
                ColoringRegion("visor", "Glass Visor", "sky_blue", Oval(500f, 385f, 155f, 125f)),
                ColoringRegion("badge", "Chest Panel", "red", RoundRect(425f, 645f, 575f, 745f, 20f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 375f, 95f, 16f), DetailSpec.Smile(500f, 425f, 44f, 24f))
        ),
        ColoringPage(
            id = "space_ufo",
            title = "Flying Saucer",
            category = ColoringCategory.SPACE,
            regions = listOf(
                ColoringRegion("beam", "Light Beam", "yellow", Polygon(listOf(Pt(375f, 595f), Pt(625f, 595f), Pt(745f, 855f), Pt(255f, 855f)))),
                ColoringRegion("dome", "Glass Dome", "sky_blue", ArcBand(500f, 475f, 195f, 0f, 180f, 180f)),
                ColoringRegion("saucer", "Spaceship", "purple", Oval(500f, 515f, 355f, 115f)),
                ColoringRegion("lights", "Lights", "light_green", Union(listOf(Circle(315f, 515f, 42f), Circle(500f, 535f, 42f), Circle(685f, 515f, 42f))))
            )
        ),
        ColoringPage(
            id = "space_comet",
            title = "Shooting Star",
            category = ColoringCategory.SPACE,
            regions = listOf(
                ColoringRegion("tail1", "Rainbow Tail", "sky_blue", Polygon(listOf(Pt(135f, 725f), Pt(565f, 365f), Pt(655f, 465f), Pt(235f, 815f)))),
                ColoringRegion("tail2", "Glow Trail", "pink", Polygon(listOf(Pt(175f, 645f), Pt(545f, 335f), Pt(615f, 415f), Pt(245f, 735f)))),
                ColoringRegion("star", "Shooting Star", "yellow", Star(645f, 345f, 195f, 92f, 5))
            ),
            details = listOf(DetailSpec.CuteEyes(645f, 335f, 75f, 15f), DetailSpec.Smile(645f, 375f, 36f, 20f))
        ),
        ColoringPage(
            id = "space_night_moon",
            title = "Space Moon",
            category = ColoringCategory.SPACE,
            regions = listOf(
                ColoringRegion("moon", "Full Moon", "cream", Circle(500f, 505f, 295f)),
                ColoringRegion("craters", "Moon Craters", "silver", Union(listOf(Circle(385f, 385f, 68f), Circle(615f, 445f, 52f), Circle(465f, 635f, 78f)))),
                ColoringRegion("flag", "Space Flag", "red", RoundRect(505f, 145f, 685f, 255f, 16f))
            ),
            details = listOf(DetailSpec.Line(505f, 145f, 505f, 315f, 12f))
        )
    )

    private fun dinosaurs(): List<ColoringPage> = listOf(
        ColoringPage(
            id = "dino_trex",
            title = "T-Rex",
            category = ColoringCategory.DINOSAURS,
            regions = listOf(
                ColoringRegion("tail", "Tail", "green", Polygon(listOf(Pt(145f, 665f), Pt(375f, 555f), Pt(385f, 725f)), smooth = true)),
                ColoringRegion("body", "T-Rex Body", "green", Oval(475f, 615f, 175f, 195f)),
                ColoringRegion("belly", "Belly", "light_green", Oval(525f, 645f, 105f, 135f)),
                ColoringRegion("head", "Big Head", "green", RoundRect(455f, 215f, 785f, 425f, 75f)),
                ColoringRegion("legs", "Legs", "dark_green", Union(listOf(RoundRect(365f, 745f, 455f, 875f, 24f), RoundRect(505f, 745f, 595f, 875f, 24f))))
            ),
            details = listOf(DetailSpec.Dot(605f, 295f, 18f), DetailSpec.Smile(665f, 355f, 78f, 26f))
        ),
        ColoringPage(
            id = "dino_stego",
            title = "Stegosaurus",
            category = ColoringCategory.DINOSAURS,
            regions = listOf(
                ColoringRegion("plates", "Back Plates", "orange", Union(listOf(Polygon(listOf(Pt(315f, 435f), Pt(375f, 295f), Pt(435f, 435f))), Polygon(listOf(Pt(445f, 405f), Pt(505f, 255f), Pt(565f, 405f))), Polygon(listOf(Pt(575f, 435f), Pt(635f, 295f), Pt(695f, 435f)))))),
                ColoringRegion("body", "Dino Body", "turquoise", Oval(505f, 585f, 265f, 165f)),
                ColoringRegion("head", "Head", "turquoise", Circle(785f, 565f, 92f)),
                ColoringRegion("legs", "Legs", "green", Union(listOf(RoundRect(345f, 715f, 425f, 855f, 24f), RoundRect(585f, 715f, 665f, 855f, 24f))))
            ),
            details = listOf(DetailSpec.Dot(805f, 545f, 15f), DetailSpec.Smile(805f, 585f, 34f, 18f))
        ),
        ColoringPage(
            id = "dino_tricera",
            title = "Triceratops",
            category = ColoringCategory.DINOSAURS,
            regions = listOf(
                ColoringRegion("frill", "Head Frill", "yellow", Circle(625f, 425f, 165f)),
                ColoringRegion("body", "Body", "blue", Oval(425f, 615f, 235f, 165f)),
                ColoringRegion("head", "Face", "sky_blue", Oval(715f, 485f, 135f, 115f)),
                ColoringRegion("horns", "Horns", "cream", Union(listOf(Polygon(listOf(Pt(695f, 395f), Pt(825f, 305f), Pt(745f, 435f))), Polygon(listOf(Pt(785f, 465f), Pt(875f, 425f), Pt(815f, 505f)))))),
                ColoringRegion("legs", "Legs", "dark_blue", Union(listOf(RoundRect(275f, 735f, 365f, 865f, 24f), RoundRect(485f, 735f, 575f, 865f, 24f))))
            ),
            details = listOf(DetailSpec.Dot(725f, 465f, 16f))
        ),
        ColoringPage(
            id = "dino_brachio",
            title = "Brachiosaurus",
            category = ColoringCategory.DINOSAURS,
            regions = listOf(
                ColoringRegion("neck", "Long Neck", "purple", RoundRect(565f, 205f, 665f, 585f, 42f)),
                ColoringRegion("head", "Head", "violet", Oval(675f, 225f, 105f, 72f)),
                ColoringRegion("body", "Body", "purple", Oval(445f, 635f, 225f, 155f)),
                ColoringRegion("spots", "Spots", "pink", Union(listOf(Circle(375f, 615f, 48f), Circle(505f, 645f, 48f)))),
                ColoringRegion("legs", "Legs", "violet", Union(listOf(RoundRect(295f, 745f, 385f, 875f, 22f), RoundRect(505f, 745f, 595f, 875f, 22f))))
            ),
            details = listOf(DetailSpec.Dot(705f, 215f, 14f))
        ),
        ColoringPage(
            id = "dino_egg",
            title = "Baby Dino Egg",
            category = ColoringCategory.DINOSAURS,
            regions = listOf(
                ColoringRegion("baby", "Baby Dino", "light_green", Circle(500f, 385f, 175f)),
                ColoringRegion("egg", "Cracked Egg", "cream", SvgPath("M 265 535 L 345 465 L 425 545 L 500 455 L 575 545 L 655 465 L 735 535 C 745 735 645 865 500 865 C 355 865 255 735 265 535 Z")),
                ColoringRegion("spots", "Egg Spots", "orange", Union(listOf(Circle(385f, 665f, 48f), Circle(605f, 685f, 52f))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 365f, 105f, 17f), DetailSpec.Smile(500f, 415f, 46f, 24f))
        ),
        ColoringPage(
            id = "dino_ptero",
            title = "Pterodactyl",
            category = ColoringCategory.DINOSAURS,
            regions = listOf(
                ColoringRegion("wings", "Big Wings", "coral", Union(listOf(Polygon(listOf(Pt(455f, 515f), Pt(125f, 315f), Pt(255f, 615f))), Polygon(listOf(Pt(545f, 515f), Pt(875f, 315f), Pt(745f, 615f)))))),
                ColoringRegion("body", "Body", "orange", Oval(500f, 555f, 115f, 175f)),
                ColoringRegion("head", "Head & Crest", "yellow", Polygon(listOf(Pt(425f, 345f), Pt(500f, 205f), Pt(575f, 345f), Pt(500f, 465f))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 345f, 56f, 13f))
        )
    )
}
