package com.example.data.catalog

import com.example.model.ColoringCategory
import com.example.model.ColoringPage
import com.example.model.ColoringRegion
import com.example.model.DetailSpec
import com.example.model.Pt
import com.example.model.ShapeSpec.*

object BirdsAnimalsCatalog {

    val pages: List<ColoringPage> = birds() + animals()

    private fun birdTemplate(
        id: String,
        title: String,
        bodyColor: String,
        wingColor: String,
        beakColor: String,
        bellyColor: String,
        tailColor: String = wingColor,
        crestColor: String? = null
    ): ColoringPage {
        val regions = mutableListOf(
            ColoringRegion("tail", "Tail", tailColor, Polygon(listOf(Pt(165f, 580f), Pt(345f, 535f), Pt(335f, 675f), Pt(155f, 735f)), smooth = true)),
            ColoringRegion("body", "$title Body", bodyColor, Oval(495f, 585f, 205f, 165f, -10f)),
            ColoringRegion("belly", "Belly", bellyColor, Oval(550f, 625f, 120f, 105f, -10f)),
            ColoringRegion("head", "Head", bodyColor, Circle(625f, 355f, 125f)),
            ColoringRegion("wing", "Wing", wingColor, Oval(445f, 575f, 135f, 82f, -22f)),
            ColoringRegion("beak", "Beak", beakColor, Polygon(listOf(Pt(725f, 325f), Pt(845f, 365f), Pt(725f, 405f)), smooth = true))
        )
        if (crestColor != null) {
            regions.add(ColoringRegion("crest", "Crest", crestColor, Leaf(605f, 215f, 135f, 62f, -70f)))
        }
        return ColoringPage(
            id = id,
            title = title,
            category = ColoringCategory.BIRDS,
            regions = regions,
            details = listOf(
                DetailSpec.Dot(655f, 335f, 18f),
                DetailSpec.Line(455f, 745f, 445f, 855f, 12f),
                DetailSpec.Line(555f, 745f, 565f, 855f, 12f),
                DetailSpec.Line(415f, 855f, 485f, 855f, 10f),
                DetailSpec.Line(530f, 855f, 600f, 855f, 10f)
            )
        )
    }

    private fun birds(): List<ColoringPage> = listOf(
        // 1. Parrot
        birdTemplate("bird_parrot", "Parrot", "green", "red", "yellow", "light_green", "blue", "red"),
        // 2. Peacock
        ColoringPage(
            id = "bird_peacock",
            title = "Peacock",
            category = ColoringCategory.BIRDS,
            regions = listOf(
                ColoringRegion("fan_outer", "Tail Fan", "green", ArcBand(500f, 605f, 370f, 140f, 180f, 180f)),
                ColoringRegion("fan_inner", "Feather Eyes", "turquoise", Union(listOf(Circle(265f, 435f, 52f), Circle(395f, 325f, 52f), Circle(605f, 325f, 52f), Circle(735f, 435f, 52f)))),
                ColoringRegion("body", "Peacock Body", "blue", Oval(500f, 650f, 135f, 175f)),
                ColoringRegion("head", "Head", "dark_blue", Circle(500f, 425f, 88f)),
                ColoringRegion("beak", "Beak", "yellow", Polygon(listOf(Pt(470f, 445f), Pt(530f, 445f), Pt(500f, 505f))))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 410f, 64f, 13f),
                DetailSpec.Line(465f, 820f, 465f, 880f, 10f),
                DetailSpec.Line(535f, 820f, 535f, 880f, 10f)
            )
        ),
        // 3. Duck
        birdTemplate("bird_duck", "Duck", "yellow", "gold", "orange", "cream", "yellow"),
        // 4. Hen
        birdTemplate("bird_hen", "Hen", "white", "tan", "orange", "cream", "brown", "red"),
        // 5. Eagle
        birdTemplate("bird_eagle", "Eagle", "brown", "tan", "yellow", "white", "brown"),
        // 6. Owl
        ColoringPage(
            id = "bird_owl",
            title = "Owl",
            category = ColoringCategory.BIRDS,
            regions = listOf(
                ColoringRegion("ears", "Ear Tufts", "brown", Union(listOf(Polygon(listOf(Pt(315f, 285f), Pt(360f, 165f), Pt(435f, 250f))), Polygon(listOf(Pt(685f, 285f), Pt(640f, 165f), Pt(565f, 250f)))))),
                ColoringRegion("body", "Owl Body", "brown", Oval(500f, 535f, 245f, 295f)),
                ColoringRegion("belly", "Belly", "tan", Oval(500f, 640f, 155f, 165f)),
                ColoringRegion("wing_l", "Left Wing", "tan", Oval(265f, 570f, 82f, 165f, 15f)),
                ColoringRegion("wing_r", "Right Wing", "tan", Oval(735f, 570f, 82f, 165f, -15f)),
                ColoringRegion("eyes_bg", "Eye Rings", "cream", Union(listOf(Circle(415f, 415f, 82f), Circle(585f, 415f, 82f)))),
                ColoringRegion("beak", "Beak", "orange", Polygon(listOf(Pt(465f, 455f), Pt(535f, 455f), Pt(500f, 525f))))
            ),
            details = listOf(
                DetailSpec.Dot(415f, 415f, 24f),
                DetailSpec.Dot(585f, 415f, 24f)
            )
        ),
        // 7. Pigeon
        birdTemplate("bird_pigeon", "Pigeon", "grey", "silver", "orange", "white", "grey"),
        // 8. Sparrow
        birdTemplate("bird_sparrow", "Sparrow", "tan", "brown", "orange", "cream", "brown"),
        // 9. Flamingo
        ColoringPage(
            id = "bird_flamingo",
            title = "Flamingo",
            category = ColoringCategory.BIRDS,
            regions = listOf(
                ColoringRegion("neck", "Long Neck", "pink", SvgPath("M 520 515 Q 585 385 520 275 L 575 265 Q 645 385 575 525 Z")),
                ColoringRegion("body", "Flamingo Body", "pink", Oval(465f, 575f, 185f, 125f)),
                ColoringRegion("wing", "Wing", "coral", Oval(445f, 565f, 125f, 75f, -10f)),
                ColoringRegion("head", "Head", "pink", Circle(545f, 255f, 78f)),
                ColoringRegion("beak", "Beak", "black", Polygon(listOf(Pt(610f, 245f), Pt(710f, 285f), Pt(665f, 330f), Pt(605f, 290f))))
            ),
            details = listOf(
                DetailSpec.Dot(565f, 245f, 14f),
                DetailSpec.Line(455f, 695f, 455f, 885f, 12f),
                DetailSpec.Line(515f, 695f, 565f, 785f, 12f),
                DetailSpec.Line(565f, 785f, 465f, 795f, 12f)
            )
        ),
        // 10. Penguin
        ColoringPage(
            id = "bird_penguin",
            title = "Penguin",
            category = ColoringCategory.BIRDS,
            regions = listOf(
                ColoringRegion("body", "Penguin Body", "black", Oval(500f, 535f, 225f, 295f)),
                ColoringRegion("belly", "White Belly", "white", Oval(500f, 600f, 155f, 205f)),
                ColoringRegion("flippers", "Flippers", "dark_blue", Union(listOf(Oval(265f, 560f, 65f, 145f, 22f), Oval(735f, 560f, 65f, 145f, -22f)))),
                ColoringRegion("beak", "Beak", "orange", Polygon(listOf(Pt(455f, 415f), Pt(545f, 415f), Pt(500f, 485f)))),
                ColoringRegion("feet", "Feet", "orange", Union(listOf(Oval(410f, 835f, 72f, 38f), Oval(590f, 835f, 72f, 38f))))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 365f, 105f, 18f)
            )
        ),
        // 11. Kingfisher
        birdTemplate("bird_kingfisher", "Kingfisher", "sky_blue", "blue", "orange", "orange", "dark_blue"),
        // 12. Swan
        ColoringPage(
            id = "bird_swan",
            title = "Swan",
            category = ColoringCategory.BIRDS,
            regions = listOf(
                ColoringRegion("water", "Pond Water", "sky_blue", Oval(500f, 775f, 365f, 95f)),
                ColoringRegion("body", "Swan Body", "white", Oval(475f, 625f, 225f, 145f)),
                ColoringRegion("wing", "Wing", "cream", Oval(440f, 605f, 155f, 85f, -15f)),
                ColoringRegion("neck", "Neck & Head", "white", Union(listOf(SvgPath("M 595 575 Q 695 445 615 295 L 670 280 Q 765 445 650 605 Z"), Circle(625f, 275f, 75f)))),
                ColoringRegion("beak", "Beak", "orange", Polygon(listOf(Pt(690f, 260f), Pt(795f, 295f), Pt(690f, 325f))))
            ),
            details = listOf(DetailSpec.Dot(645f, 265f, 14f))
        ),
        // 13. Crow
        birdTemplate("bird_crow", "Crow", "black", "grey", "yellow", "grey", "black"),
        // 14. Woodpecker
        birdTemplate("bird_woodpecker", "Woodpecker", "black", "white", "gold", "white", "black", "red"),
        // 15. Hummingbird
        birdTemplate("bird_hummingbird", "Hummingbird", "turquoise", "green", "yellow", "pink", "blue")
    )

    private fun animalTemplate(
        id: String,
        title: String,
        bodyColor: String,
        headColor: String,
        bellyColor: String,
        earColor: String,
        tallEars: Boolean = false,
        longNeck: Boolean = false,
        spotsColor: String? = null
    ): ColoringPage {
        val headY = if (longNeck) 265f else 365f
        val ears = if (tallEars) {
            Union(listOf(Oval(415f, headY - 145f, 48f, 115f, -14f), Oval(585f, headY - 145f, 48f, 115f, 14f)))
        } else {
            Union(listOf(Circle(375f, headY - 95f, 64f), Circle(625f, headY - 95f, 64f)))
        }
        val regions = mutableListOf<ColoringRegion>()
        regions.add(ColoringRegion("ears", "Ears", earColor, ears))
        if (longNeck) {
            regions.add(ColoringRegion("neck", "Long Neck", bodyColor, RoundRect(445f, 330f, 555f, 565f, 32f)))
        }
        regions.add(ColoringRegion("body", "$title Body", bodyColor, Oval(500f, 665f, 215f, 185f)))
        regions.add(ColoringRegion("belly", "Belly", bellyColor, Oval(500f, 685f, 130f, 120f)))
        regions.add(ColoringRegion("head", "Head", headColor, Circle(500f, headY, 155f)))
        regions.add(ColoringRegion("snout", "Snout", bellyColor, Oval(500f, headY + 55f, 75f, 52f)))
        if (spotsColor != null) {
            regions.add(ColoringRegion("spots", "Spots", spotsColor, Union(listOf(Circle(365f, 640f, 42f), Circle(635f, 640f, 42f)))))
        }
        return ColoringPage(
            id = id,
            title = title,
            category = ColoringCategory.ANIMALS,
            regions = regions,
            details = listOf(
                DetailSpec.CuteEyes(500f, headY - 15f, 110f, 17f),
                DetailSpec.Dot(500f, headY + 38f, 15f),
                DetailSpec.Smile(500f, headY + 62f, 42f, 22f)
            )
        )
    }

    private fun animals(): List<ColoringPage> = listOf(
        // 1. Lion
        ColoringPage(
            id = "animal_lion",
            title = "Lion",
            category = ColoringCategory.ANIMALS,
            regions = listOf(
                ColoringRegion("mane", "Lion Mane", "orange", Star(500f, 390f, 245f, 185f, 12)),
                ColoringRegion("body", "Lion Body", "tan", Oval(500f, 705f, 195f, 155f)),
                ColoringRegion("head", "Lion Face", "yellow", Circle(500f, 390f, 155f)),
                ColoringRegion("snout", "Snout", "cream", Oval(500f, 445f, 72f, 48f)),
                ColoringRegion("tail", "Tail Tuft", "brown", Circle(745f, 665f, 58f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 375f, 105f, 17f),
                DetailSpec.Dot(500f, 428f, 16f),
                DetailSpec.Smile(500f, 455f, 44f, 24f),
                DetailSpec.CurvePath("M 685 700 Q 745 720 745 665", 10f)
            )
        ),
        // 2. Tiger
        animalTemplate("animal_tiger", "Tiger", "orange", "orange", "cream", "black", spotsColor = "black"),
        // 3. Elephant
        ColoringPage(
            id = "animal_elephant",
            title = "Elephant",
            category = ColoringCategory.ANIMALS,
            regions = listOf(
                ColoringRegion("ears", "Big Ears", "grey", Union(listOf(Oval(255f, 395f, 125f, 175f, -12f), Oval(745f, 395f, 125f, 175f, 12f)))),
                ColoringRegion("body", "Body", "grey", Oval(500f, 685f, 215f, 175f)),
                ColoringRegion("head", "Head", "silver", Circle(500f, 405f, 175f)),
                ColoringRegion("trunk", "Trunk", "grey", SvgPath("M 455 465 Q 455 625 565 655 Q 605 660 605 615 Q 530 595 545 465 Z")),
                ColoringRegion("tusks", "Tusks", "white", Union(listOf(Leaf(405f, 515f, 115f, 42f, 130f), Leaf(595f, 515f, 115f, 42f, 50f))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 385f, 125f, 18f))
        ),
        // 4. Rabbit
        animalTemplate("animal_rabbit", "Rabbit", "white", "white", "pink", "pink", tallEars = true),
        // 5. Monkey
        animalTemplate("animal_monkey", "Monkey", "brown", "brown", "peach", "tan"),
        // 6. Giraffe
        animalTemplate("animal_giraffe", "Giraffe", "yellow", "yellow", "cream", "brown", longNeck = true, spotsColor = "brown"),
        // 7. Zebra
        animalTemplate("animal_zebra", "Zebra", "white", "white", "silver", "black", spotsColor = "black"),
        // 8. Bear
        animalTemplate("animal_bear", "Bear", "brown", "brown", "tan", "brown"),
        // 9. Deer
        animalTemplate("animal_deer", "Deer", "tan", "tan", "cream", "brown", tallEars = true, spotsColor = "white"),
        // 10. Fox
        animalTemplate("animal_fox", "Fox", "orange", "orange", "white", "black", tallEars = true),
        // 11. Dog
        animalTemplate("animal_dog", "Dog", "tan", "tan", "cream", "brown"),
        // 12. Cat
        animalTemplate("animal_cat", "Cat", "peach", "peach", "white", "pink"),
        // 13. Cow
        animalTemplate("animal_cow", "Cow", "white", "white", "pink", "black", spotsColor = "black"),
        // 14. Horse
        animalTemplate("animal_horse", "Horse", "brown", "brown", "tan", "dark_blue", longNeck = true),
        // 15. Panda
        animalTemplate("animal_panda", "Panda", "white", "white", "black", "black", spotsColor = "black"),
        // 16. Kangaroo
        animalTemplate("animal_kangaroo", "Kangaroo", "tan", "tan", "peach", "brown", tallEars = true),
        // 17. Dinosaur
        ColoringPage(
            id = "animal_dinosaur",
            title = "Dinosaur",
            category = ColoringCategory.ANIMALS,
            regions = listOf(
                ColoringRegion("tail", "Tail", "green", Polygon(listOf(Pt(155f, 705f), Pt(365f, 595f), Pt(375f, 755f)), smooth = true)),
                ColoringRegion("body", "Dino Body", "light_green", Oval(505f, 645f, 205f, 165f)),
                ColoringRegion("neck", "Neck & Head", "green", Union(listOf(RoundRect(575f, 265f, 675f, 545f, 45f), Oval(685f, 285f, 115f, 82f)))),
                ColoringRegion("belly", "Belly", "yellow", Oval(525f, 695f, 125f, 95f)),
                ColoringRegion("legs", "Legs", "dark_green", Union(listOf(RoundRect(395f, 755f, 475f, 875f, 24f), RoundRect(545f, 755f, 625f, 875f, 24f))))
            ),
            details = listOf(DetailSpec.Dot(715f, 265f, 16f), DetailSpec.Smile(715f, 305f, 42f, 20f))
        ),
        // 18. Camel
        animalTemplate("animal_camel", "Camel", "tan", "tan", "gold", "brown", longNeck = true),
        // 19. Goat
        animalTemplate("animal_goat", "Goat", "white", "white", "grey", "tan", tallEars = true),
        // 20. Sheep
        ColoringPage(
            id = "animal_sheep",
            title = "Sheep",
            category = ColoringCategory.ANIMALS,
            regions = listOf(
                ColoringRegion("wool", "Fluffy Wool", "white", Cloud(500f, 560f, 560f, 385f)),
                ColoringRegion("head", "Face", "peach", Circle(500f, 465f, 125f)),
                ColoringRegion("ears", "Ears", "tan", Union(listOf(Oval(350f, 455f, 65f, 36f, -20f), Oval(650f, 455f, 65f, 36f, 20f)))),
                ColoringRegion("legs", "Legs", "brown", Union(listOf(RoundRect(385f, 735f, 455f, 865f, 22f), RoundRect(545f, 735f, 615f, 865f, 22f))))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 455f, 85f, 15f), DetailSpec.Smile(500f, 495f, 38f, 20f))
        ),
        // 21. Wolf
        animalTemplate("animal_wolf", "Wolf", "grey", "grey", "white", "black", tallEars = true),
        // 22. Squirrel
        ColoringPage(
            id = "animal_squirrel",
            title = "Squirrel",
            category = ColoringCategory.ANIMALS,
            regions = listOf(
                ColoringRegion("tail", "Fluffy Tail", "brown", SvgPath("M 375 745 C 185 715 165 445 275 305 C 345 220 445 295 395 425 C 355 525 415 615 445 695 Z")),
                ColoringRegion("body", "Body", "tan", Oval(555f, 655f, 155f, 175f)),
                ColoringRegion("belly", "Belly", "cream", Oval(585f, 675f, 95f, 115f)),
                ColoringRegion("head", "Head", "tan", Circle(585f, 415f, 125f)),
                ColoringRegion("ears", "Ears", "brown", Union(listOf(Oval(515f, 295f, 36f, 62f), Oval(645f, 295f, 36f, 62f))))
            ),
            details = listOf(DetailSpec.CuteEyes(605f, 405f, 75f, 15f), DetailSpec.Smile(605f, 445f, 34f, 18f))
        )
    )
}
