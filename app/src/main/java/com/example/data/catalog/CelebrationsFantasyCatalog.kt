package com.example.data.catalog

import com.example.model.ColoringCategory
import com.example.model.ColoringPage
import com.example.model.ColoringRegion
import com.example.model.DetailSpec
import com.example.model.Pt
import com.example.model.ShapeSpec.*

object CelebrationsFantasyCatalog {

    val pages: List<ColoringPage> = christmas() + birthdayParty() + farmAnimals() + fairyTale()

    private fun christmas(): List<ColoringPage> = listOf(
        ColoringPage(
            id = "xmas_tree",
            title = "Christmas Tree",
            category = ColoringCategory.CHRISTMAS,
            regions = listOf(
                ColoringRegion("trunk", "Trunk", "brown", RoundRect(435f, 735f, 565f, 875f, 18f)),
                ColoringRegion("tier3", "Bottom Tree", "green", Polygon(listOf(Pt(185f, 755f), Pt(500f, 475f), Pt(815f, 755f)))),
                ColoringRegion("tier2", "Middle Tree", "green", Polygon(listOf(Pt(245f, 565f), Pt(500f, 325f), Pt(755f, 565f)))),
                ColoringRegion("tier1", "Top Tree", "light_green", Polygon(listOf(Pt(315f, 395f), Pt(500f, 215f), Pt(685f, 395f)))),
                ColoringRegion("star", "Top Star", "gold", Star(500f, 175f, 88f, 42f, 5)),
                ColoringRegion("ornaments", "Ornaments", "red", Union(listOf(Circle(425f, 495f, 42f), Circle(585f, 515f, 42f), Circle(375f, 675f, 44f), Circle(615f, 675f, 44f))))
            )
        ),
        ColoringPage(
            id = "xmas_snowman",
            title = "Snowman",
            category = ColoringCategory.CHRISTMAS,
            regions = listOf(
                ColoringRegion("hat", "Top Hat", "black", Union(listOf(RoundRect(395f, 135f, 605f, 275f, 18f), RoundRect(325f, 255f, 675f, 305f, 20f)))),
                ColoringRegion("head", "Snowman Head", "white", Circle(500f, 395f, 135f)),
                ColoringRegion("scarf", "Warm Scarf", "red", RoundRect(365f, 495f, 635f, 565f, 28f)),
                ColoringRegion("body", "Snowman Body", "white", Circle(500f, 705f, 185f)),
                ColoringRegion("nose", "Carrot Nose", "orange", Polygon(listOf(Pt(500f, 385f), Pt(635f, 415f), Pt(500f, 435f))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 365f, 85f, 15f), DetailSpec.Dot(500f, 655f, 16f), DetailSpec.Dot(500f, 735f, 16f))
        ),
        ColoringPage(
            id = "xmas_santa_hat",
            title = "Santa Hat",
            category = ColoringCategory.CHRISTMAS,
            regions = listOf(
                ColoringRegion("hat", "Red Hat", "red", SvgPath("M 215 655 C 245 335 455 185 695 295 C 765 325 795 455 775 525 C 685 455 595 465 565 655 Z")),
                ColoringRegion("pom", "Pom-Pom", "white", Circle(765f, 535f, 88f)),
                ColoringRegion("brim", "Fluffy Brim", "white", RoundRect(175f, 625f, 645f, 775f, 75f))
            )
        ),
        ColoringPage(
            id = "xmas_gift_box",
            title = "Gift Box",
            category = ColoringCategory.CHRISTMAS,
            regions = listOf(
                ColoringRegion("bow", "Ribbon Bow", "gold", Union(listOf(Oval(395f, 265f, 105f, 65f, -25f), Oval(605f, 265f, 105f, 65f, 25f)))),
                ColoringRegion("box", "Gift Box", "red", RoundRect(225f, 365f, 775f, 835f, 32f)),
                ColoringRegion("ribbon", "Ribbon", "yellow", Union(listOf(RoundRect(455f, 365f, 545f, 835f, 12f), RoundRect(225f, 545f, 775f, 635f, 12f))))
            )
        ),
        ColoringPage(
            id = "xmas_candy_cane",
            title = "Candy Cane",
            category = ColoringCategory.CHRISTMAS,
            regions = listOf(
                ColoringRegion("cane", "Candy Cane", "white", SvgPath("M 425 845 L 425 365 C 425 205 685 205 685 365 L 685 445 L 585 445 L 585 365 C 585 315 525 315 525 365 L 525 845 Z")),
                ColoringRegion("stripes", "Red Stripes", "red", Union(listOf(RoundRect(425f, 435f, 525f, 505f, 12f), RoundRect(425f, 585f, 525f, 655f, 12f), RoundRect(425f, 725f, 525f, 795f, 12f)))),
                ColoringRegion("bow", "Holiday Bow", "green", Union(listOf(Circle(395f, 425f, 58f), Circle(555f, 425f, 58f))))
            )
        ),
        ColoringPage(
            id = "xmas_gingerbread",
            title = "Gingerbread Man",
            category = ColoringCategory.CHRISTMAS,
            regions = listOf(
                ColoringRegion("body", "Cookie Body", "tan", Union(listOf(Circle(500f, 315f, 135f), RoundRect(215f, 455f, 785f, 565f, 55f), RoundRect(375f, 445f, 625f, 715f, 45f), RoundRect(345f, 665f, 465f, 865f, 52f), RoundRect(535f, 665f, 655f, 865f, 52f)))),
                ColoringRegion("buttons", "Candy Buttons", "red", Union(listOf(Circle(500f, 525f, 38f), Circle(500f, 625f, 38f))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 295f, 85f, 16f), DetailSpec.Smile(500f, 345f, 48f, 24f))
        )
    )

    private fun birthdayParty(): List<ColoringPage> = listOf(
        ColoringPage(
            id = "bday_party_hat",
            title = "Party Hat",
            category = ColoringCategory.BIRTHDAY_PARTY,
            regions = listOf(
                ColoringRegion("pom", "Fluffy Top", "yellow", Circle(500f, 185f, 72f)),
                ColoringRegion("cone", "Party Hat", "purple", Polygon(listOf(Pt(255f, 815f), Pt(500f, 225f), Pt(745f, 815f)))),
                ColoringRegion("dots", "Polka Dots", "pink", Union(listOf(Circle(455f, 495f, 48f), Circle(565f, 585f, 48f), Circle(405f, 695f, 52f)))),
                ColoringRegion("brim", "Hat Trim", "sky_blue", RoundRect(225f, 765f, 775f, 845f, 36f))
            )
        ),
        ColoringPage(
            id = "bday_balloons",
            title = "Balloon Bunch",
            category = ColoringCategory.BIRTHDAY_PARTY,
            regions = listOf(
                ColoringRegion("b1", "Red Balloon", "red", Oval(335f, 415f, 145f, 185f, -12f)),
                ColoringRegion("b2", "Yellow Balloon", "yellow", Oval(665f, 415f, 145f, 185f, 12f)),
                ColoringRegion("b3", "Blue Balloon", "sky_blue", Oval(500f, 335f, 155f, 195f))
            ),
            details = listOf(
                DetailSpec.Line(365f, 595f, 500f, 855f, 8f),
                DetailSpec.Line(635f, 595f, 500f, 855f, 8f),
                DetailSpec.Line(500f, 530f, 500f, 855f, 8f)
            )
        ),
        ColoringPage(
            id = "bday_banner",
            title = "Party Flags",
            category = ColoringCategory.BIRTHDAY_PARTY,
            regions = listOf(
                ColoringRegion("f1", "Flag 1", "red", Polygon(listOf(Pt(145f, 345f), Pt(325f, 375f), Pt(225f, 645f)))),
                ColoringRegion("f2", "Flag 2", "yellow", Polygon(listOf(Pt(325f, 375f), Pt(500f, 395f), Pt(415f, 685f)))),
                ColoringRegion("f3", "Flag 3", "sky_blue", Polygon(listOf(Pt(500f, 395f), Pt(675f, 375f), Pt(585f, 685f)))),
                ColoringRegion("f4", "Flag 4", "pink", Polygon(listOf(Pt(675f, 375f), Pt(855f, 345f), Pt(775f, 645f))))
            ),
            details = listOf(DetailSpec.CurvePath("M 115 335 Q 500 425 885 335", 12f))
        ),
        ColoringPage(
            id = "bday_present",
            title = "Birthday Present",
            category = ColoringCategory.BIRTHDAY_PARTY,
            regions = listOf(
                ColoringRegion("bow", "Big Bow", "magenta", Union(listOf(Circle(405f, 275f, 75f), Circle(595f, 275f, 75f)))),
                ColoringRegion("lid", "Box Lid", "sky_blue", RoundRect(205f, 335f, 795f, 455f, 26f)),
                ColoringRegion("box", "Gift Box", "blue", RoundRect(235f, 445f, 765f, 835f, 28f)),
                ColoringRegion("ribbon", "Ribbon", "yellow", RoundRect(455f, 335f, 545f, 835f, 12f))
            )
        ),
        ColoringPage(
            id = "bday_candle",
            title = "Birthday Candle",
            category = ColoringCategory.BIRTHDAY_PARTY,
            regions = listOf(
                ColoringRegion("flame", "Flame", "orange", Teardrop(500f, 235f, 125f, 185f)),
                ColoringRegion("candle", "Candle", "pink", RoundRect(385f, 365f, 615f, 835f, 36f)),
                ColoringRegion("stripes", "Stripes", "yellow", Union(listOf(RoundRect(385f, 465f, 615f, 535f, 12f), RoundRect(385f, 645f, 615f, 715f, 12f))))
            )
        ),
        ColoringPage(
            id = "bday_pinata",
            title = "Party Star",
            category = ColoringCategory.BIRTHDAY_PARTY,
            regions = listOf(
                ColoringRegion("star", "Pinata Star", "gold", Star(500f, 475f, 335f, 155f, 5)),
                ColoringRegion("center", "Smile Badge", "pink", Circle(500f, 485f, 135f)),
                ColoringRegion("streamers", "Streamers", "turquoise", Union(listOf(RoundRect(355f, 735f, 415f, 885f, 20f), RoundRect(470f, 755f, 530f, 905f, 20f), RoundRect(585f, 735f, 645f, 885f, 20f))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 465f, 88f, 16f), DetailSpec.Smile(500f, 515f, 46f, 26f))
        )
    )

    private fun farmAnimals(): List<ColoringPage> = listOf(
        ColoringPage(
            id = "farm_barn",
            title = "Red Barn",
            category = ColoringCategory.FARM_ANIMALS,
            regions = listOf(
                ColoringRegion("roof", "Barn Roof", "brown", Polygon(listOf(Pt(155f, 475f), Pt(295f, 265f), Pt(500f, 175f), Pt(705f, 265f), Pt(845f, 475f)))),
                ColoringRegion("walls", "Barn Walls", "red", RoundRect(215f, 465f, 785f, 845f, 20f)),
                ColoringRegion("doors", "Barn Doors", "white", RoundRect(365f, 565f, 635f, 845f, 18f)),
                ColoringRegion("loft", "Hay Window", "yellow", RoundRect(435f, 315f, 565f, 435f, 18f))
            ),
            details = listOf(DetailSpec.Line(375f, 575f, 625f, 835f, 10f), DetailSpec.Line(625f, 575f, 375f, 835f, 10f))
        ),
        ColoringPage(
            id = "farm_chick",
            title = "Baby Chick",
            category = ColoringCategory.FARM_ANIMALS,
            regions = listOf(
                ColoringRegion("wings", "Wings", "gold", Union(listOf(Oval(265f, 575f, 75f, 115f, 20f), Oval(735f, 575f, 75f, 115f, -20f)))),
                ColoringRegion("body", "Chick Body", "yellow", Circle(500f, 565f, 235f)),
                ColoringRegion("beak", "Beak", "orange", Polygon(listOf(Pt(455f, 535f), Pt(545f, 535f), Pt(500f, 605f)))),
                ColoringRegion("feet", "Feet", "orange", Union(listOf(Oval(415f, 825f, 68f, 34f), Oval(585f, 825f, 68f, 34f))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 485f, 115f, 18f))
        ),
        ColoringPage(
            id = "farm_piggy",
            title = "Happy Piggy",
            category = ColoringCategory.FARM_ANIMALS,
            regions = listOf(
                ColoringRegion("ears", "Pig Ears", "pink", Union(listOf(Polygon(listOf(Pt(315f, 315f), Pt(365f, 175f), Pt(455f, 265f)), smooth = true), Polygon(listOf(Pt(685f, 315f), Pt(635f, 175f), Pt(545f, 265f)), smooth = true)))),
                ColoringRegion("body", "Pig Body", "pink", Oval(500f, 675f, 215f, 175f)),
                ColoringRegion("head", "Pig Face", "pink", Circle(500f, 405f, 175f)),
                ColoringRegion("snout", "Pig Snout", "coral", Oval(500f, 455f, 88f, 62f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 365f, 115f, 17f), DetailSpec.Dot(472f, 455f, 14f), DetailSpec.Dot(528f, 455f, 14f))
        ),
        ColoringPage(
            id = "farm_rooster",
            title = "Rooster",
            category = ColoringCategory.FARM_ANIMALS,
            regions = listOf(
                ColoringRegion("comb", "Red Comb", "red", Cloud(565f, 225f, 185f, 115f)),
                ColoringRegion("tail", "Tail Feathers", "green", Union(listOf(Leaf(235f, 495f, 185f, 78f, 145f), Leaf(275f, 435f, 185f, 78f, 125f)))),
                ColoringRegion("body", "Rooster Body", "orange", Oval(485f, 595f, 205f, 165f)),
                ColoringRegion("head", "Head", "yellow", Circle(595f, 365f, 115f)),
                ColoringRegion("beak", "Beak", "gold", Polygon(listOf(Pt(695f, 345f), Pt(795f, 385f), Pt(695f, 415f))))
            ),
            details = listOf(DetailSpec.Dot(625f, 345f, 16f))
        ),
        ColoringPage(
            id = "farm_duckling",
            title = "Pond Duckling",
            category = ColoringCategory.FARM_ANIMALS,
            regions = listOf(
                ColoringRegion("pond", "Blue Pond", "sky_blue", Oval(500f, 765f, 375f, 105f)),
                ColoringRegion("body", "Duckling", "yellow", Oval(475f, 605f, 195f, 145f)),
                ColoringRegion("head", "Head", "yellow", Circle(615f, 385f, 115f)),
                ColoringRegion("wing", "Wing", "gold", Oval(445f, 595f, 125f, 75f, -12f)),
                ColoringRegion("beak", "Beak", "orange", Oval(745f, 405f, 65f, 32f))
            ),
            details = listOf(DetailSpec.Dot(645f, 365f, 16f))
        ),
        ColoringPage(
            id = "farm_hay_wagon",
            title = "Hay Wagon",
            category = ColoringCategory.FARM_ANIMALS,
            regions = listOf(
                ColoringRegion("hay", "Golden Hay", "yellow", Cloud(500f, 435f, 545f, 255f)),
                ColoringRegion("cart", "Red Wagon", "red", RoundRect(195f, 515f, 805f, 685f, 28f)),
                ColoringRegion("wheels", "Wheels", "brown", Union(listOf(Circle(325f, 725f, 98f), Circle(675f, 725f, 98f))))
            )
        )
    )

    private fun fairyTale(): List<ColoringPage> = listOf(
        ColoringPage(
            id = "fairy_castle",
            title = "Magic Castle",
            category = ColoringCategory.FAIRY_TALE,
            regions = listOf(
                ColoringRegion("roofs", "Tower Roofs", "purple", Union(listOf(Polygon(listOf(Pt(195f, 415f), Pt(285f, 225f), Pt(375f, 415f))), Polygon(listOf(Pt(405f, 345f), Pt(500f, 145f), Pt(595f, 345f))), Polygon(listOf(Pt(625f, 415f), Pt(715f, 225f), Pt(805f, 415f)))))),
                ColoringRegion("towers", "Castle Towers", "pink", Union(listOf(RoundRect(215f, 405f, 355f, 835f, 18f), RoundRect(415f, 335f, 585f, 835f, 18f), RoundRect(645f, 405f, 785f, 835f, 18f)))),
                ColoringRegion("wall", "Center Wall", "cream", RoundRect(335f, 525f, 665f, 835f, 18f)),
                ColoringRegion("gate", "Castle Gate", "brown", RoundRect(435f, 635f, 565f, 835f, 58f))
            )
        ),
        ColoringPage(
            id = "fairy_crown",
            title = "Royal Crown",
            category = ColoringCategory.FAIRY_TALE,
            regions = listOf(
                ColoringRegion("crown", "Gold Crown", "gold", Polygon(listOf(Pt(195f, 735f), Pt(165f, 335f), Pt(365f, 505f), Pt(500f, 245f), Pt(635f, 505f), Pt(835f, 335f), Pt(805f, 735f)))),
                ColoringRegion("band", "Crown Band", "yellow", RoundRect(185f, 675f, 815f, 765f, 28f)),
                ColoringRegion("gems", "Sparkle Gems", "magenta", Union(listOf(Circle(345f, 615f, 45f), Circle(500f, 585f, 55f), Circle(655f, 615f, 45f))))
            )
        ),
        ColoringPage(
            id = "fairy_wand",
            title = "Magic Wand",
            category = ColoringCategory.FAIRY_TALE,
            regions = listOf(
                ColoringRegion("stick", "Wand Stick", "pink", RoundRect(465f, 495f, 535f, 875f, 24f)),
                ColoringRegion("star", "Magic Star", "yellow", Star(500f, 355f, 235f, 112f, 5)),
                ColoringRegion("heart", "Star Heart", "magenta", Heart(500f, 365f, 125f, 115f))
            )
        ),
        ColoringPage(
            id = "fairy_unicorn",
            title = "Unicorn",
            category = ColoringCategory.FAIRY_TALE,
            regions = listOf(
                ColoringRegion("horn", "Magic Horn", "gold", Polygon(listOf(Pt(455f, 255f), Pt(500f, 115f), Pt(545f, 255f)))),
                ColoringRegion("mane", "Rainbow Mane", "pink", Cloud(345f, 395f, 235f, 265f)),
                ColoringRegion("body", "Unicorn Body", "white", Oval(500f, 685f, 205f, 165f)),
                ColoringRegion("head", "Unicorn Face", "white", Circle(515f, 385f, 155f)),
                ColoringRegion("snout", "Snout", "peach", Oval(515f, 445f, 88f, 58f))
            ),
            details = listOf(DetailSpec.CuteEyes(515f, 365f, 105f, 17f), DetailSpec.Smile(515f, 455f, 42f, 22f))
        ),
        ColoringPage(
            id = "fairy_dragon",
            title = "Friendly Dragon",
            category = ColoringCategory.FAIRY_TALE,
            regions = listOf(
                ColoringRegion("wings", "Dragon Wings", "orange", Union(listOf(Polygon(listOf(Pt(345f, 545f), Pt(155f, 355f), Pt(245f, 655f))), Polygon(listOf(Pt(655f, 545f), Pt(845f, 355f), Pt(755f, 655f)))))),
                ColoringRegion("body", "Dragon Body", "green", Oval(500f, 645f, 195f, 185f)),
                ColoringRegion("belly", "Belly", "yellow", Oval(500f, 665f, 115f, 125f)),
                ColoringRegion("head", "Dragon Head", "light_green", Circle(500f, 365f, 155f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 345f, 105f, 17f), DetailSpec.Smile(500f, 405f, 52f, 26f))
        ),
        ColoringPage(
            id = "fairy_dress",
            title = "Princess Dress",
            category = ColoringCategory.FAIRY_TALE,
            regions = listOf(
                ColoringRegion("sleeves", "Puff Sleeves", "pink", Union(listOf(Circle(355f, 305f, 72f), Circle(645f, 305f, 72f)))),
                ColoringRegion("bodice", "Dress Top", "magenta", Polygon(listOf(Pt(385f, 265f), Pt(615f, 265f), Pt(575f, 475f), Pt(425f, 475f)))),
                ColoringRegion("skirt", "Ball Gown", "pink", Polygon(listOf(Pt(425f, 475f), Pt(575f, 475f), Pt(785f, 845f), Pt(215f, 845f)))),
                ColoringRegion("bow", "Waist Bow", "gold", Oval(500f, 475f, 115f, 48f))
            )
        )
    )
}
