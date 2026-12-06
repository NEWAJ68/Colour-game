package com.example.data.catalog

import com.example.model.ColoringCategory
import com.example.model.ColoringPage
import com.example.model.ColoringRegion
import com.example.model.DetailSpec
import com.example.model.Pt
import com.example.model.ShapeSpec
import com.example.model.ShapeSpec.*

object FruitsVegetablesCatalog {

    val pages: List<ColoringPage> = fruits() + vegetables()

    private fun fruits(): List<ColoringPage> = listOf(
        // 1. Apple (Hero Example: Body -> Red, Leaf -> Green, Stem -> Brown)
        ColoringPage(
            id = "fruit_apple",
            title = "Apple",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion(
                    "body", "Apple", "red",
                    SvgPath("M 500 330 C 420 265 215 290 215 515 C 215 730 360 855 460 845 C 485 840 500 822 500 822 C 500 822 515 840 540 845 C 640 855 785 730 785 515 C 785 290 580 265 500 330 Z")
                ),
                ColoringRegion("leaf", "Leaf", "green", Leaf(615f, 225f, 185f, 88f, -26f)),
                ColoringRegion("stem", "Stem", "brown", SvgPath("M 480 335 Q 485 225 520 170 L 555 182 Q 522 238 518 335 Z"))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 520f, 120f, 18f),
                DetailSpec.Smile(500f, 565f, 58f, 38f),
                DetailSpec.Line(545f, 250f, 680f, 198f, 6f)
            )
        ),
        // 2. Mango
        ColoringPage(
            id = "fruit_mango",
            title = "Mango",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion(
                    "body", "Mango", "orange",
                    SvgPath("M 470 250 C 660 245 775 390 745 585 C 715 760 555 860 390 835 C 275 815 235 725 275 635 C 310 555 280 430 335 335 C 370 275 415 252 470 250 Z")
                ),
                ColoringRegion("leaf", "Leaf", "green", Leaf(615f, 220f, 180f, 80f, -20f)),
                ColoringRegion("stem", "Stem", "brown", RoundRect(468f, 175f, 512f, 265f, 16f, -10f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(515f, 520f, 110f, 17f),
                DetailSpec.Smile(515f, 565f, 54f, 34f)
            )
        ),
        // 3. Banana
        ColoringPage(
            id = "fruit_banana",
            title = "Banana",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion(
                    "body", "Banana", "yellow",
                    SvgPath("M 270 735 C 445 785 680 655 740 340 C 745 305 715 265 680 285 C 615 510 465 620 265 640 C 215 645 215 718 270 735 Z")
                ),
                ColoringRegion("tip_top", "Top Stem", "brown", RoundRect(678f, 225f, 745f, 305f, 18f, 14f)),
                ColoringRegion("tip_bot", "Tip", "brown", Circle(238f, 686f, 32f))
            ),
            details = listOf(
                DetailSpec.CurvePath("M 310 690 Q 520 650 675 395", 8f),
                DetailSpec.CuteEyes(555f, 555f, 70f, 14f),
                DetailSpec.Smile(560f, 588f, 34f, 22f)
            )
        ),
        // 4. Orange
        ColoringPage(
            id = "fruit_orange",
            title = "Orange",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion("body", "Orange", "orange", Circle(500f, 555f, 285f)),
                ColoringRegion("leaf", "Leaf", "green", Leaf(605f, 235f, 175f, 82f, -24f)),
                ColoringRegion("stem", "Stem", "brown", RoundRect(478f, 200f, 522f, 285f, 16f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 525f, 120f, 18f),
                DetailSpec.Smile(500f, 570f, 60f, 36f),
                DetailSpec.Dot(320f, 470f, 8f),
                DetailSpec.Dot(350f, 640f, 8f),
                DetailSpec.Dot(680f, 480f, 8f),
                DetailSpec.Dot(655f, 650f, 8f)
            )
        ),
        // 5. Grapes
        ColoringPage(
            id = "fruit_grapes",
            title = "Grapes",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion("stem", "Stem", "brown", RoundRect(478f, 155f, 522f, 275f, 16f)),
                ColoringRegion("leaf", "Leaf", "green", Leaf(615f, 225f, 185f, 92f, -18f)),
                ColoringRegion(
                    "top_grapes", "Top Grapes", "purple",
                    Union(listOf(Circle(360f, 360f, 86f), Circle(500f, 350f, 88f), Circle(640f, 360f, 86f)))
                ),
                ColoringRegion(
                    "mid_grapes", "Middle Grapes", "violet",
                    Union(listOf(Circle(420f, 510f, 88f), Circle(580f, 510f, 88f)))
                ),
                ColoringRegion(
                    "bot_grapes", "Bottom Grapes", "purple",
                    Union(listOf(Circle(445f, 665f, 82f), Circle(555f, 665f, 82f), Circle(500f, 795f, 80f)))
                )
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 345f, 60f, 13f),
                DetailSpec.Smile(500f, 375f, 30f, 20f)
            )
        ),
        // 6. Strawberry
        ColoringPage(
            id = "fruit_strawberry",
            title = "Strawberry",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion(
                    "body", "Strawberry", "red",
                    SvgPath("M 500 860 C 330 820 225 570 250 400 C 270 270 390 255 500 285 C 610 255 730 270 750 400 C 775 570 670 820 500 860 Z")
                ),
                ColoringRegion(
                    "crown", "Leaves", "green",
                    Polygon(
                        listOf(
                            Pt(300f, 285f), Pt(385f, 240f), Pt(445f, 280f), Pt(500f, 215f),
                            Pt(555f, 280f), Pt(615f, 240f), Pt(700f, 285f), Pt(615f, 350f),
                            Pt(500f, 315f), Pt(385f, 350f)
                        ),
                        smooth = true
                    )
                ),
                ColoringRegion("stem", "Stem", "dark_green", RoundRect(480f, 155f, 520f, 245f, 14f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 505f, 110f, 16f),
                DetailSpec.Smile(500f, 548f, 48f, 30f),
                DetailSpec.Dot(350f, 445f, 10f), DetailSpec.Dot(650f, 445f, 10f),
                DetailSpec.Dot(375f, 640f, 10f), DetailSpec.Dot(625f, 640f, 10f),
                DetailSpec.Dot(500f, 735f, 10f)
            )
        ),
        // 7. Watermelon
        ColoringPage(
            id = "fruit_watermelon",
            title = "Watermelon",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion("rind", "Green Rind", "green", Circle(500f, 520f, 325f)),
                ColoringRegion("stripe1", "Left Stripe", "dark_green", Oval(340f, 520f, 50f, 250f, 12f)),
                ColoringRegion("stripe2", "Middle Stripe", "dark_green", Oval(500f, 520f, 52f, 295f, 0f)),
                ColoringRegion("stripe3", "Right Stripe", "dark_green", Oval(660f, 520f, 50f, 250f, -12f)),
                ColoringRegion("stem", "Stem", "brown", RoundRect(478f, 145f, 522f, 215f, 14f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 500f, 120f, 18f),
                DetailSpec.Smile(500f, 550f, 58f, 36f)
            )
        ),
        // 8. Pineapple
        ColoringPage(
            id = "fruit_pineapple",
            title = "Pineapple",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion(
                    "crown", "Leaf Crown", "green",
                    Union(
                        listOf(
                            Leaf(500f, 235f, 220f, 88f, -90f),
                            Leaf(415f, 260f, 195f, 80f, -125f),
                            Leaf(585f, 260f, 195f, 80f, -55f)
                        )
                    )
                ),
                ColoringRegion("body", "Pineapple", "yellow", Oval(500f, 610f, 235f, 265f)),
                ColoringRegion("band", "Golden Band", "gold", Oval(500f, 610f, 160f, 175f))
            ),
            details = listOf(
                DetailSpec.Line(340f, 500f, 650f, 730f, 6f),
                DetailSpec.Line(660f, 500f, 350f, 730f, 6f),
                DetailSpec.CuteEyes(500f, 585f, 100f, 17f),
                DetailSpec.Smile(500f, 635f, 50f, 30f)
            )
        ),
        // 9. Papaya
        ColoringPage(
            id = "fruit_papaya",
            title = "Papaya",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion("skin", "Papaya Skin", "light_green", Teardrop(500f, 540f, 440f, 620f)),
                ColoringRegion("flesh", "Juicy Inside", "orange", Teardrop(500f, 560f, 315f, 470f)),
                ColoringRegion("center", "Seed Pocket", "brown", Oval(500f, 595f, 95f, 155f))
            ),
            details = listOf(
                DetailSpec.Dot(475f, 540f, 14f), DetailSpec.Dot(525f, 565f, 14f),
                DetailSpec.Dot(480f, 610f, 14f), DetailSpec.Dot(520f, 650f, 14f)
            )
        ),
        // 10. Guava
        ColoringPage(
            id = "fruit_guava",
            title = "Guava",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion("body", "Guava", "light_green", Oval(500f, 560f, 255f, 275f)),
                ColoringRegion("leaf", "Leaf", "green", Leaf(610f, 240f, 175f, 78f, -25f)),
                ColoringRegion("stem", "Stem", "brown", RoundRect(480f, 210f, 520f, 295f, 14f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 535f, 110f, 17f),
                DetailSpec.Smile(500f, 580f, 52f, 32f)
            )
        ),
        // 11. Cherry
        ColoringPage(
            id = "fruit_cherry",
            title = "Cherry",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion("stem", "Stems", "brown", SvgPath("M 355 545 Q 410 315 510 215 Q 600 320 655 545 L 618 552 Q 575 365 510 272 Q 440 365 392 552 Z")),
                ColoringRegion("leaf", "Leaf", "green", Leaf(615f, 235f, 175f, 80f, -15f)),
                ColoringRegion("left_cherry", "Left Cherry", "red", Circle(355f, 675f, 165f)),
                ColoringRegion("right_cherry", "Right Cherry", "red", Circle(655f, 675f, 165f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(355f, 660f, 70f, 13f),
                DetailSpec.Smile(355f, 695f, 36f, 22f),
                DetailSpec.CuteEyes(655f, 660f, 70f, 13f),
                DetailSpec.Smile(655f, 695f, 36f, 22f)
            )
        ),
        // 12. Coconut
        ColoringPage(
            id = "fruit_coconut",
            title = "Coconut",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion("shell", "Brown Shell", "brown", Circle(500f, 535f, 305f)),
                ColoringRegion("meat", "White Coconut", "white", Circle(500f, 550f, 225f)),
                ColoringRegion("water", "Coconut Juice", "sky_blue", Circle(500f, 565f, 140f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 550f, 90f, 15f),
                DetailSpec.Smile(500f, 595f, 44f, 26f)
            )
        ),
        // 13. Pear
        ColoringPage(
            id = "fruit_pear",
            title = "Pear",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion(
                    "body", "Pear", "light_green",
                    SvgPath("M 500 245 C 580 245 615 355 635 455 C 675 545 735 610 725 715 C 715 825 615 875 500 875 C 385 875 285 825 275 715 C 265 610 325 545 365 455 C 385 355 420 245 500 245 Z")
                ),
                ColoringRegion("leaf", "Leaf", "green", Leaf(600f, 215f, 165f, 76f, -25f)),
                ColoringRegion("stem", "Stem", "brown", RoundRect(480f, 160f, 520f, 255f, 14f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 635f, 110f, 17f),
                DetailSpec.Smile(500f, 680f, 54f, 34f)
            )
        ),
        // 14. Peach
        ColoringPage(
            id = "fruit_peach",
            title = "Peach",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion(
                    "body", "Peach", "peach",
                    SvgPath("M 500 320 C 370 250 220 345 235 545 C 250 725 405 845 500 865 C 595 845 750 725 765 545 C 780 345 630 250 500 320 Z")
                ),
                ColoringRegion("leaf_l", "Left Leaf", "green", Leaf(395f, 235f, 165f, 78f, 24f)),
                ColoringRegion("leaf_r", "Right Leaf", "green", Leaf(605f, 235f, 165f, 78f, -24f))
            ),
            details = listOf(
                DetailSpec.CurvePath("M 500 325 Q 455 560 500 855", 8f),
                DetailSpec.CuteEyes(500f, 535f, 125f, 17f),
                DetailSpec.Smile(500f, 585f, 56f, 34f)
            )
        ),
        // 15. Kiwi
        ColoringPage(
            id = "fruit_kiwi",
            title = "Kiwi",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion("skin", "Kiwi Skin", "brown", Oval(500f, 520f, 315f, 265f)),
                ColoringRegion("flesh", "Green Kiwi", "light_green", Oval(500f, 520f, 265f, 215f)),
                ColoringRegion("core", "Cream Center", "cream", Oval(500f, 520f, 110f, 88f))
            ),
            details = listOf(
                DetailSpec.Dot(375f, 465f, 10f), DetailSpec.Dot(625f, 465f, 10f),
                DetailSpec.Dot(375f, 575f, 10f), DetailSpec.Dot(625f, 575f, 10f),
                DetailSpec.Dot(500f, 395f, 10f), DetailSpec.Dot(500f, 645f, 10f),
                DetailSpec.CuteEyes(500f, 505f, 72f, 13f),
                DetailSpec.Smile(500f, 538f, 36f, 20f)
            )
        ),
        // 16. Lemon
        ColoringPage(
            id = "fruit_lemon",
            title = "Lemon",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion(
                    "body", "Lemon", "yellow",
                    Union(listOf(Oval(500f, 540f, 305f, 220f), Circle(210f, 540f, 55f), Circle(790f, 540f, 55f)))
                ),
                ColoringRegion("leaf", "Leaf", "green", Leaf(595f, 265f, 175f, 82f, -22f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 520f, 115f, 17f),
                DetailSpec.Smile(500f, 565f, 54f, 32f)
            )
        ),
        // 17. Pomegranate
        ColoringPage(
            id = "fruit_pomegranate",
            title = "Pomegranate",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion(
                    "crown", "Crown", "red",
                    Polygon(listOf(Pt(415f, 275f), Pt(430f, 170f), Pt(475f, 225f), Pt(500f, 155f), Pt(525f, 225f), Pt(570f, 170f), Pt(585f, 275f)))
                ),
                ColoringRegion("body", "Pomegranate", "magenta", Circle(500f, 565f, 290f)),
                ColoringRegion("slice", "Ruby Seeds", "red", Circle(575f, 610f, 125f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(415f, 515f, 90f, 15f),
                DetailSpec.Smile(415f, 560f, 44f, 26f),
                DetailSpec.Dot(540f, 585f, 12f), DetailSpec.Dot(605f, 585f, 12f), DetailSpec.Dot(575f, 645f, 12f)
            )
        ),
        // 18. Dragon Fruit
        ColoringPage(
            id = "fruit_dragon_fruit",
            title = "Dragon Fruit",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion(
                    "fins", "Green Scales", "light_green",
                    Union(
                        listOf(
                            Leaf(325f, 330f, 165f, 75f, -140f),
                            Leaf(675f, 330f, 165f, 75f, -40f),
                            Leaf(260f, 540f, 160f, 72f, -170f),
                            Leaf(740f, 540f, 160f, 72f, -10f),
                            Leaf(500f, 215f, 165f, 75f, -90f)
                        )
                    )
                ),
                ColoringRegion("body", "Dragon Fruit", "magenta", Oval(500f, 560f, 240f, 290f)),
                ColoringRegion("inside", "Sweet Center", "white", Oval(500f, 565f, 160f, 210f))
            ),
            details = listOf(
                DetailSpec.Dot(440f, 480f, 9f), DetailSpec.Dot(560f, 480f, 9f),
                DetailSpec.Dot(450f, 645f, 9f), DetailSpec.Dot(550f, 645f, 9f),
                DetailSpec.CuteEyes(500f, 545f, 95f, 15f),
                DetailSpec.Smile(500f, 585f, 45f, 26f)
            )
        ),
        // 19. Avocado
        ColoringPage(
            id = "fruit_avocado",
            title = "Avocado",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion(
                    "skin", "Outer Skin", "dark_green",
                    SvgPath("M 500 185 C 625 185 675 340 715 470 C 765 620 715 865 500 865 C 285 865 235 620 285 470 C 325 340 375 185 500 185 Z")
                ),
                ColoringRegion(
                    "flesh", "Avocado Flesh", "light_green",
                    SvgPath("M 500 235 C 595 235 635 365 668 480 C 710 610 668 815 500 815 C 332 815 290 610 332 480 C 365 365 405 235 500 235 Z")
                ),
                ColoringRegion("pit", "Big Pit", "brown", Circle(500f, 635f, 130f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 415f, 95f, 16f),
                DetailSpec.Smile(500f, 455f, 44f, 26f)
            )
        ),
        // 20. Plum
        ColoringPage(
            id = "fruit_plum",
            title = "Plum",
            category = ColoringCategory.FRUITS,
            regions = listOf(
                ColoringRegion("body", "Plum", "purple", Oval(500f, 565f, 265f, 285f)),
                ColoringRegion("leaf", "Leaf", "green", Leaf(605f, 235f, 170f, 80f, -24f)),
                ColoringRegion("stem", "Stem", "brown", RoundRect(478f, 185f, 522f, 290f, 14f))
            ),
            details = listOf(
                DetailSpec.CurvePath("M 500 290 Q 455 565 500 845", 8f),
                DetailSpec.CuteEyes(500f, 540f, 120f, 17f),
                DetailSpec.Smile(500f, 590f, 52f, 32f)
            )
        )
    )

    private fun vegetables(): List<ColoringPage> = listOf(
        // 1. Carrot
        ColoringPage(
            id = "veg_carrot",
            title = "Carrot",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion(
                    "leaves", "Green Top", "green",
                    Union(
                        listOf(
                            Leaf(500f, 215f, 190f, 75f, -90f),
                            Leaf(415f, 240f, 175f, 70f, -125f),
                            Leaf(585f, 240f, 175f, 70f, -55f)
                        )
                    )
                ),
                ColoringRegion(
                    "body", "Carrot", "orange",
                    SvgPath("M 355 315 C 445 275 555 275 645 315 C 685 335 660 470 595 665 C 555 785 525 875 500 875 C 475 875 445 785 405 665 C 340 470 315 335 355 315 Z")
                )
            ),
            details = listOf(
                DetailSpec.Line(400f, 440f, 495f, 440f, 8f),
                DetailSpec.Line(505f, 545f, 595f, 545f, 8f),
                DetailSpec.Line(430f, 650f, 515f, 650f, 8f),
                DetailSpec.CuteEyes(500f, 385f, 95f, 15f),
                DetailSpec.Smile(500f, 420f, 42f, 25f)
            )
        ),
        // 2. Tomato
        ColoringPage(
            id = "veg_tomato",
            title = "Tomato",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion("body", "Tomato", "red", Oval(500f, 565f, 315f, 265f)),
                ColoringRegion(
                    "calyx", "Green Star", "green",
                    Star(500f, 305f, 155f, 62f, 5, -90f)
                )
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 550f, 125f, 18f),
                DetailSpec.Smile(500f, 600f, 60f, 36f)
            )
        ),
        // 3. Potato
        ColoringPage(
            id = "veg_potato",
            title = "Potato",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion(
                    "body", "Potato", "tan",
                    SvgPath("M 310 385 C 390 250 615 245 710 375 C 795 495 755 715 620 795 C 475 875 280 805 240 655 C 205 525 250 480 310 385 Z")
                ),
                ColoringRegion("spot1", "Spot", "brown", Oval(345f, 445f, 52f, 36f, -20f)),
                ColoringRegion("spot2", "Spot", "brown", Oval(655f, 655f, 58f, 40f, 18f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 525f, 115f, 17f),
                DetailSpec.Smile(500f, 575f, 54f, 32f)
            )
        ),
        // 4. Brinjal (Eggplant)
        ColoringPage(
            id = "veg_brinjal",
            title = "Brinjal",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion(
                    "body", "Brinjal", "purple",
                    SvgPath("M 495 275 C 585 275 640 420 695 570 C 750 720 675 865 515 865 C 350 865 265 735 305 585 C 345 435 405 275 495 275 Z")
                ),
                ColoringRegion(
                    "cap", "Green Cap", "green",
                    Polygon(
                        listOf(
                            Pt(380f, 355f), Pt(435f, 250f), Pt(565f, 250f), Pt(620f, 355f),
                            Pt(550f, 385f), Pt(500f, 330f), Pt(450f, 385f)
                        ),
                        smooth = true
                    )
                ),
                ColoringRegion("stem", "Stem", "dark_green", RoundRect(478f, 155f, 522f, 265f, 14f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 610f, 115f, 17f),
                DetailSpec.Smile(500f, 655f, 55f, 34f)
            )
        ),
        // 5. Pumpkin
        ColoringPage(
            id = "veg_pumpkin",
            title = "Pumpkin",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion("stem", "Stem", "brown", RoundRect(465f, 175f, 535f, 310f, 20f, 8f)),
                ColoringRegion("leaf", "Leaf", "green", Leaf(605f, 255f, 155f, 72f, -20f)),
                ColoringRegion("left_rib", "Left Pumpkin", "orange", Oval(345f, 585f, 165f, 245f)),
                ColoringRegion("right_rib", "Right Pumpkin", "orange", Oval(655f, 585f, 165f, 245f)),
                ColoringRegion("center_rib", "Center Pumpkin", "orange", Oval(500f, 585f, 165f, 260f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 555f, 115f, 18f),
                DetailSpec.Smile(500f, 610f, 64f, 36f)
            )
        ),
        // 6. Cabbage
        ColoringPage(
            id = "veg_cabbage",
            title = "Cabbage",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion("outer_l", "Left Leaf", "green", Circle(330f, 540f, 195f)),
                ColoringRegion("outer_r", "Right Leaf", "green", Circle(670f, 540f, 195f)),
                ColoringRegion("outer_t", "Top Leaf", "green", Circle(500f, 365f, 195f)),
                ColoringRegion("center", "Cabbage Heart", "light_green", Circle(500f, 555f, 235f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 535f, 105f, 17f),
                DetailSpec.Smile(500f, 585f, 52f, 30f)
            )
        ),
        // 7. Broccoli
        ColoringPage(
            id = "veg_broccoli",
            title = "Broccoli",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion("stalk", "Stalk", "light_green", SvgPath("M 405 510 L 595 510 L 560 855 L 440 855 Z")),
                ColoringRegion(
                    "florets", "Broccoli Top", "dark_green",
                    Union(
                        listOf(
                            Circle(350f, 435f, 145f),
                            Circle(500f, 345f, 165f),
                            Circle(650f, 435f, 145f),
                            Circle(500f, 475f, 145f)
                        )
                    )
                )
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 645f, 78f, 14f),
                DetailSpec.Smile(500f, 685f, 38f, 22f)
            )
        ),
        // 8. Onion
        ColoringPage(
            id = "veg_onion",
            title = "Onion",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion(
                    "shoots", "Green Shoots", "green",
                    Union(listOf(Leaf(470f, 220f, 170f, 55f, -105f), Leaf(530f, 220f, 170f, 55f, -75f)))
                ),
                ColoringRegion(
                    "body", "Onion Bulb", "violet",
                    SvgPath("M 500 285 C 585 375 760 460 760 635 C 760 790 645 865 500 865 C 355 865 240 790 240 635 C 240 460 415 375 500 285 Z")
                )
            ),
            details = listOf(
                DetailSpec.CurvePath("M 425 385 Q 350 585 435 845", 7f),
                DetailSpec.CurvePath("M 575 385 Q 650 585 565 845", 7f),
                DetailSpec.CuteEyes(500f, 610f, 110f, 17f),
                DetailSpec.Smile(500f, 655f, 52f, 32f)
            )
        ),
        // 9. Chilli
        ColoringPage(
            id = "veg_chilli",
            title = "Chilli",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion("stem", "Green Stem", "green", SvgPath("M 565 205 Q 625 225 655 295 L 600 325 Q 575 265 535 245 Z")),
                ColoringRegion(
                    "body", "Red Chilli", "red",
                    SvgPath("M 645 305 C 735 450 675 705 495 815 C 375 885 260 845 235 805 C 215 775 265 745 335 725 C 460 685 555 545 555 345 C 555 285 615 265 645 305 Z")
                )
            ),
            details = listOf(
                DetailSpec.CuteEyes(575f, 545f, 70f, 14f),
                DetailSpec.Smile(575f, 585f, 36f, 22f)
            )
        ),
        // 10. Corn
        ColoringPage(
            id = "veg_corn",
            title = "Corn",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion("cob", "Sweet Corn", "yellow", Oval(500f, 445f, 155f, 275f)),
                ColoringRegion("husk_l", "Left Husk", "green", SvgPath("M 335 475 Q 255 685 455 865 L 505 845 Q 405 680 395 510 Z")),
                ColoringRegion("husk_r", "Right Husk", "light_green", SvgPath("M 665 475 Q 745 685 545 865 L 495 845 Q 595 680 605 510 Z"))
            ),
            details = listOf(
                DetailSpec.Line(375f, 355f, 625f, 355f, 6f),
                DetailSpec.Line(355f, 455f, 645f, 455f, 6f),
                DetailSpec.Line(375f, 555f, 625f, 555f, 6f),
                DetailSpec.Line(445f, 210f, 445f, 675f, 6f),
                DetailSpec.Line(555f, 210f, 555f, 675f, 6f),
                DetailSpec.CuteEyes(500f, 405f, 80f, 14f),
                DetailSpec.Smile(500f, 440f, 38f, 22f)
            )
        ),
        // 11. Cucumber
        ColoringPage(
            id = "veg_cucumber",
            title = "Cucumber",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion("body", "Cucumber", "green", RoundRect(365f, 185f, 635f, 845f, 130f, -12f)),
                ColoringRegion("slice", "Cucumber Slice", "light_green", Circle(655f, 725f, 125f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(485f, 465f, 95f, 16f),
                DetailSpec.Smile(490f, 515f, 46f, 26f),
                DetailSpec.Dot(635f, 705f, 8f), DetailSpec.Dot(675f, 705f, 8f), DetailSpec.Dot(655f, 750f, 8f)
            )
        ),
        // 12. Radish
        ColoringPage(
            id = "veg_radish",
            title = "Radish",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion(
                    "leaves", "Leaves", "green",
                    Union(listOf(Leaf(430f, 240f, 185f, 80f, -120f), Leaf(570f, 240f, 185f, 80f, -60f), Leaf(500f, 215f, 195f, 84f, -90f)))
                ),
                ColoringRegion("top", "Radish Top", "magenta", Circle(500f, 535f, 225f)),
                ColoringRegion("tip", "White Tip", "white", Polygon(listOf(Pt(345f, 660f), Pt(655f, 660f), Pt(500f, 875f)), smooth = true))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 515f, 105f, 16f),
                DetailSpec.Smile(500f, 560f, 48f, 28f)
            )
        ),
        // 13. Peas
        ColoringPage(
            id = "veg_peas",
            title = "Peas",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion("pod", "Pea Pod", "green", SvgPath("M 185 605 Q 485 265 815 415 Q 725 785 185 605 Z")),
                ColoringRegion("pea1", "First Pea", "light_green", Circle(360f, 555f, 88f)),
                ColoringRegion("pea2", "Second Pea", "light_green", Circle(525f, 505f, 92f)),
                ColoringRegion("pea3", "Third Pea", "light_green", Circle(685f, 475f, 84f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(360f, 548f, 44f, 10f), DetailSpec.Smile(360f, 572f, 22f, 14f),
                DetailSpec.CuteEyes(525f, 498f, 46f, 10f), DetailSpec.Smile(525f, 522f, 24f, 14f),
                DetailSpec.CuteEyes(685f, 468f, 42f, 10f), DetailSpec.Smile(685f, 492f, 22f, 14f)
            )
        ),
        // 14. Capsicum
        ColoringPage(
            id = "veg_capsicum",
            title = "Capsicum",
            category = ColoringCategory.VEGETABLES,
            regions = listOf(
                ColoringRegion("stem", "Stem", "dark_green", RoundRect(475f, 165f, 525f, 290f, 16f)),
                ColoringRegion("left", "Left Side", "green", Oval(350f, 575f, 155f, 255f)),
                ColoringRegion("right", "Right Side", "green", Oval(650f, 575f, 155f, 255f)),
                ColoringRegion("middle", "Middle", "light_green", Oval(500f, 575f, 165f, 275f))
            ),
            details = listOf(
                DetailSpec.CuteEyes(500f, 545f, 110f, 17f),
                DetailSpec.Smile(500f, 595f, 52f, 32f)
            )
        )
    )
}
