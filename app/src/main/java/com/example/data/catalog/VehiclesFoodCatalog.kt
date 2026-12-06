package com.example.data.catalog

import com.example.model.ColoringCategory
import com.example.model.ColoringPage
import com.example.model.ColoringRegion
import com.example.model.DetailSpec
import com.example.model.Pt
import com.example.model.ShapeSpec.*

object VehiclesFoodCatalog {

    val pages: List<ColoringPage> = vehicles() + food()

    private fun vehicles(): List<ColoringPage> = listOf(
        // 1. Car
        ColoringPage(
            id = "veh_car",
            title = "Car",
            category = ColoringCategory.VEHICLES,
            regions = listOf(
                ColoringRegion("roof", "Car Roof", "red", SvgPath("M 285 485 L 365 325 L 635 325 L 715 485 Z")),
                ColoringRegion("body", "Car Body", "red", RoundRect(155f, 475f, 845f, 675f, 52f)),
                ColoringRegion("windows", "Windows", "sky_blue", Union(listOf(RoundRect(345f, 355f, 485f, 465f, 18f), RoundRect(515f, 355f, 655f, 465f, 18f)))),
                ColoringRegion("wheels", "Wheels", "black", Union(listOf(Circle(315f, 685f, 92f), Circle(685f, 685f, 92f)))),
                ColoringRegion("hubs", "Wheel Hubs", "silver", Union(listOf(Circle(315f, 685f, 42f), Circle(685f, 685f, 42f))))
            ),
            details = listOf(DetailSpec.Dot(805f, 545f, 20f, false))
        ),
        // 2. Bus
        ColoringPage(
            id = "veh_bus",
            title = "Bus",
            category = ColoringCategory.VEHICLES,
            regions = listOf(
                ColoringRegion("body", "School Bus", "yellow", RoundRect(145f, 295f, 855f, 675f, 46f)),
                ColoringRegion("windows", "Windows", "sky_blue", Union(listOf(RoundRect(195f, 355f, 325f, 495f, 18f), RoundRect(360f, 355f, 490f, 495f, 18f), RoundRect(525f, 355f, 655f, 495f, 18f), RoundRect(690f, 355f, 815f, 495f, 18f)))),
                ColoringRegion("stripe", "Stripe", "orange", RoundRect(155f, 545f, 845f, 595f, 12f)),
                ColoringRegion("wheels", "Wheels", "black", Union(listOf(Circle(295f, 685f, 88f), Circle(705f, 685f, 88f))))
            )
        ),
        // 3. Truck
        ColoringPage(
            id = "veh_truck",
            title = "Truck",
            category = ColoringCategory.VEHICLES,
            regions = listOf(
                ColoringRegion("cargo", "Cargo Box", "blue", RoundRect(145f, 305f, 595f, 655f, 28f)),
                ColoringRegion("cab", "Truck Cab", "orange", RoundRect(585f, 405f, 855f, 655f, 34f)),
                ColoringRegion("window", "Window", "sky_blue", RoundRect(635f, 445f, 805f, 545f, 18f)),
                ColoringRegion("wheels", "Wheels", "black", Union(listOf(Circle(285f, 675f, 88f), Circle(725f, 675f, 88f))))
            )
        ),
        // 4. Bicycle
        ColoringPage(
            id = "veh_bicycle",
            title = "Bicycle",
            category = ColoringCategory.VEHICLES,
            regions = listOf(
                ColoringRegion("wheel_l", "Back Wheel", "blue", Circle(275f, 645f, 145f)),
                ColoringRegion("wheel_r", "Front Wheel", "blue", Circle(725f, 645f, 145f)),
                ColoringRegion("frame", "Bike Frame", "red", Polygon(listOf(Pt(275f, 645f), Pt(435f, 435f), Pt(655f, 435f), Pt(515f, 645f)))),
                ColoringRegion("seat", "Seat", "brown", RoundRect(365f, 355f, 485f, 415f, 24f)),
                ColoringRegion("basket", "Basket", "yellow", RoundRect(695f, 355f, 815f, 465f, 18f))
            ),
            details = listOf(DetailSpec.Line(635f, 345f, 725f, 645f, 14f), DetailSpec.Line(595f, 335f, 705f, 335f, 14f))
        ),
        // 5. Airplane
        ColoringPage(
            id = "veh_airplane",
            title = "Airplane",
            category = ColoringCategory.VEHICLES,
            regions = listOf(
                ColoringRegion("wings", "Wings", "blue", Union(listOf(Polygon(listOf(Pt(385f, 455f), Pt(545f, 215f), Pt(635f, 235f), Pt(545f, 465f))), Polygon(listOf(Pt(385f, 565f), Pt(545f, 805f), Pt(635f, 785f), Pt(545f, 555f)))))),
                ColoringRegion("tail", "Tail Fin", "red", Polygon(listOf(Pt(155f, 485f), Pt(225f, 335f), Pt(305f, 355f), Pt(275f, 495f)))),
                ColoringRegion("body", "Plane Body", "sky_blue", Oval(505f, 515f, 345f, 105f)),
                ColoringRegion("windows", "Windows", "yellow", Union(listOf(Circle(425f, 515f, 36f), Circle(535f, 515f, 36f), Circle(645f, 515f, 36f))))
            )
        ),
        // 6. Helicopter
        ColoringPage(
            id = "veh_helicopter",
            title = "Helicopter",
            category = ColoringCategory.VEHICLES,
            regions = listOf(
                ColoringRegion("rotor", "Top Blades", "grey", RoundRect(195f, 235f, 805f, 285f, 22f)),
                ColoringRegion("tail", "Tail", "orange", RoundRect(155f, 475f, 425f, 545f, 24f)),
                ColoringRegion("body", "Body", "green", Oval(595f, 525f, 235f, 165f)),
                ColoringRegion("cockpit", "Glass Cockpit", "sky_blue", ArcBand(625f, 525f, 165f, 0f, -90f, 110f)),
                ColoringRegion("skids", "Landing Skids", "black", RoundRect(395f, 735f, 805f, 785f, 20f))
            ),
            details = listOf(DetailSpec.Line(500f, 285f, 500f, 365f, 14f), DetailSpec.Line(485f, 685f, 485f, 745f, 12f), DetailSpec.Line(685f, 685f, 685f, 745f, 12f))
        ),
        // 7. Train
        ColoringPage(
            id = "veh_train",
            title = "Train",
            category = ColoringCategory.VEHICLES,
            regions = listOf(
                ColoringRegion("chimney", "Chimney", "black", RoundRect(655f, 245f, 745f, 415f, 16f)),
                ColoringRegion("cab", "Engine Cab", "red", RoundRect(185f, 285f, 445f, 655f, 26f)),
                ColoringRegion("boiler", "Train Body", "blue", RoundRect(435f, 405f, 825f, 655f, 32f)),
                ColoringRegion("window", "Window", "sky_blue", RoundRect(235f, 335f, 395f, 475f, 18f)),
                ColoringRegion("wheels", "Wheels", "yellow", Union(listOf(Circle(305f, 695f, 95f), Circle(555f, 715f, 75f), Circle(725f, 715f, 75f))))
            )
        ),
        // 8. Boat
        ColoringPage(
            id = "veh_boat",
            title = "Boat",
            category = ColoringCategory.VEHICLES,
            regions = listOf(
                ColoringRegion("sail_l", "Big Sail", "red", Polygon(listOf(Pt(485f, 185f), Pt(485f, 555f), Pt(235f, 555f)))),
                ColoringRegion("sail_r", "Small Sail", "yellow", Polygon(listOf(Pt(525f, 245f), Pt(745f, 555f), Pt(525f, 555f)))),
                ColoringRegion("hull", "Boat Hull", "brown", Polygon(listOf(Pt(165f, 595f), Pt(835f, 595f), Pt(735f, 775f), Pt(265f, 775f)))),
                ColoringRegion("waves", "Ocean Waves", "sky_blue", Oval(500f, 825f, 395f, 68f))
            ),
            details = listOf(DetailSpec.Line(505f, 175f, 505f, 605f, 14f))
        ),
        // 9. Tractor
        ColoringPage(
            id = "veh_tractor",
            title = "Tractor",
            category = ColoringCategory.VEHICLES,
            regions = listOf(
                ColoringRegion("cab", "Tractor Cab", "green", RoundRect(225f, 265f, 495f, 565f, 28f)),
                ColoringRegion("hood", "Engine Hood", "light_green", RoundRect(485f, 415f, 825f, 625f, 28f)),
                ColoringRegion("window", "Window", "sky_blue", RoundRect(265f, 305f, 455f, 445f, 16f)),
                ColoringRegion("big_wheel", "Big Wheel", "black", Circle(335f, 655f, 145f)),
                ColoringRegion("small_wheel", "Front Wheel", "black", Circle(735f, 705f, 95f))
            )
        ),
        // 10. Motorcycle
        ColoringPage(
            id = "veh_motorcycle",
            title = "Motorcycle",
            category = ColoringCategory.VEHICLES,
            regions = listOf(
                ColoringRegion("wheels", "Wheels", "black", Union(listOf(Circle(265f, 675f, 125f), Circle(745f, 675f, 125f)))),
                ColoringRegion("body", "Bike Body", "red", SvgPath("M 265 565 L 475 435 L 695 455 L 625 625 L 335 635 Z")),
                ColoringRegion("seat", "Seat", "brown", RoundRect(315f, 465f, 505f, 525f, 24f)),
                ColoringRegion("tank", "Fuel Tank", "yellow", Oval(575f, 475f, 105f, 55f, -15f))
            )
        ),
        // 11. Fire Engine
        ColoringPage(
            id = "veh_fire_engine",
            title = "Fire Engine",
            category = ColoringCategory.VEHICLES,
            regions = listOf(
                ColoringRegion("ladder", "Ladder", "silver", RoundRect(195f, 265f, 685f, 345f, 16f)),
                ColoringRegion("siren", "Siren Light", "yellow", Circle(745f, 335f, 48f)),
                ColoringRegion("body", "Fire Truck", "red", RoundRect(155f, 365f, 845f, 665f, 36f)),
                ColoringRegion("window", "Cab Window", "sky_blue", RoundRect(655f, 415f, 805f, 535f, 18f)),
                ColoringRegion("wheels", "Wheels", "black", Union(listOf(Circle(305f, 685f, 92f), Circle(705f, 685f, 92f))))
            )
        ),
        // 12. Police Car
        ColoringPage(
            id = "veh_police_car",
            title = "Police Car",
            category = ColoringCategory.VEHICLES,
            regions = listOf(
                ColoringRegion("siren", "Police Light", "red", RoundRect(455f, 255f, 545f, 325f, 22f)),
                ColoringRegion("roof", "Car Roof", "white", SvgPath("M 285 485 L 365 325 L 635 325 L 715 485 Z")),
                ColoringRegion("body", "Car Body", "dark_blue", RoundRect(155f, 475f, 845f, 675f, 48f)),
                ColoringRegion("door", "White Door", "white", RoundRect(365f, 495f, 635f, 655f, 22f)),
                ColoringRegion("wheels", "Wheels", "black", Union(listOf(Circle(315f, 685f, 92f), Circle(685f, 685f, 92f))))
            )
        )
    )

    private fun food(): List<ColoringPage> = listOf(
        // 1. Ice Cream
        ColoringPage(
            id = "food_ice_cream",
            title = "Ice Cream",
            category = ColoringCategory.FOOD,
            regions = listOf(
                ColoringRegion("cone", "Waffle Cone", "tan", Polygon(listOf(Pt(345f, 535f), Pt(655f, 535f), Pt(500f, 885f)))),
                ColoringRegion("scoop1", "Bottom Scoop", "pink", Circle(500f, 455f, 175f)),
                ColoringRegion("scoop2", "Top Scoop", "cream", Circle(500f, 315f, 135f)),
                ColoringRegion("cherry", "Cherry", "red", Circle(500f, 175f, 52f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 455f, 105f, 16f), DetailSpec.Smile(500f, 495f, 48f, 26f))
        ),
        // 2. Cake
        ColoringPage(
            id = "food_cake",
            title = "Cake",
            category = ColoringCategory.FOOD,
            regions = listOf(
                ColoringRegion("bottom_tier", "Bottom Cake", "pink", RoundRect(215f, 565f, 785f, 825f, 34f)),
                ColoringRegion("top_tier", "Top Cake", "yellow", RoundRect(305f, 355f, 695f, 575f, 32f)),
                ColoringRegion("frosting", "Icing", "white", Cloud(500f, 365f, 425f, 135f)),
                ColoringRegion("candles", "Candles", "sky_blue", Union(listOf(RoundRect(395f, 215f, 445f, 345f, 12f), RoundRect(475f, 195f, 525f, 345f, 12f), RoundRect(555f, 215f, 605f, 345f, 12f)))),
                ColoringRegion("flames", "Flames", "orange", Union(listOf(Teardrop(420f, 165f, 45f, 75f), Teardrop(500f, 145f, 45f, 75f), Teardrop(580f, 165f, 45f, 75f))))
            )
        ),
        // 3. Pizza
        ColoringPage(
            id = "food_pizza",
            title = "Pizza",
            category = ColoringCategory.FOOD,
            regions = listOf(
                ColoringRegion("crust", "Crust", "tan", ArcBand(500f, 835f, 655f, 545f, 232f, 76f)),
                ColoringRegion("cheese", "Melted Cheese", "yellow", Polygon(listOf(Pt(500f, 835f), Pt(205f, 345f), Pt(795f, 345f)))),
                ColoringRegion("toppings", "Pepperoni", "red", Union(listOf(Circle(425f, 475f, 55f), Circle(585f, 475f, 55f), Circle(500f, 635f, 55f))))
            )
        ),
        // 4. Burger
        ColoringPage(
            id = "food_burger",
            title = "Burger",
            category = ColoringCategory.FOOD,
            regions = listOf(
                ColoringRegion("top_bun", "Top Bun", "tan", ArcBand(500f, 455f, 315f, 0f, 180f, 180f)),
                ColoringRegion("lettuce", "Lettuce", "light_green", RoundRect(175f, 455f, 825f, 535f, 42f)),
                ColoringRegion("cheese", "Cheese", "yellow", RoundRect(195f, 525f, 805f, 595f, 22f)),
                ColoringRegion("patty", "Patty", "brown", RoundRect(195f, 585f, 805f, 685f, 42f)),
                ColoringRegion("bot_bun", "Bottom Bun", "tan", RoundRect(215f, 675f, 785f, 795f, 48f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 335f, 125f, 16f), DetailSpec.Smile(500f, 375f, 52f, 26f))
        ),
        // 5. Donut
        ColoringPage(
            id = "food_donut",
            title = "Donut",
            category = ColoringCategory.FOOD,
            regions = listOf(
                ColoringRegion("dough", "Donut Ring", "tan", Circle(500f, 515f, 325f)),
                ColoringRegion("icing", "Pink Icing", "pink", Circle(500f, 515f, 265f)),
                ColoringRegion("hole", "Center Hole", "white", Circle(500f, 515f, 105f)),
                ColoringRegion("sprinkles", "Sprinkles", "yellow", Union(listOf(RoundRect(335f, 345f, 405f, 385f, 16f, 25f), RoundRect(595f, 345f, 665f, 385f, 16f, -25f), RoundRect(315f, 615f, 385f, 655f, 16f, -20f), RoundRect(615f, 615f, 685f, 655f, 16f, 20f))))
            )
        ),
        // 6. Candy
        ColoringPage(
            id = "food_candy",
            title = "Candy",
            category = ColoringCategory.FOOD,
            regions = listOf(
                ColoringRegion("wrap_l", "Left Wrapper", "pink", Polygon(listOf(Pt(135f, 355f), Pt(335f, 515f), Pt(135f, 675f)))),
                ColoringRegion("wrap_r", "Right Wrapper", "pink", Polygon(listOf(Pt(865f, 355f), Pt(665f, 515f), Pt(865f, 675f)))),
                ColoringRegion("body", "Sweet Candy", "red", Circle(500f, 515f, 205f)),
                ColoringRegion("stripe", "Candy Stripe", "yellow", RoundRect(435f, 325f, 565f, 705f, 45f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 495f, 95f, 16f), DetailSpec.Smile(500f, 545f, 44f, 24f))
        ),
        // 7. Lollipop
        ColoringPage(
            id = "food_lollipop",
            title = "Lollipop",
            category = ColoringCategory.FOOD,
            regions = listOf(
                ColoringRegion("stick", "Stick", "white", RoundRect(475f, 595f, 525f, 885f, 18f)),
                ColoringRegion("outer", "Outer Swirl", "magenta", Circle(500f, 395f, 245f)),
                ColoringRegion("mid", "Middle Swirl", "yellow", Circle(500f, 395f, 165f)),
                ColoringRegion("inner", "Center Swirl", "sky_blue", Circle(500f, 395f, 85f))
            )
        ),
        // 8. Cupcake
        ColoringPage(
            id = "food_cupcake",
            title = "Cupcake",
            category = ColoringCategory.FOOD,
            regions = listOf(
                ColoringRegion("wrapper", "Cupcake Cup", "sky_blue", Polygon(listOf(Pt(275f, 545f), Pt(725f, 545f), Pt(655f, 845f), Pt(345f, 845f)))),
                ColoringRegion("frosting", "Swirl Frosting", "pink", Cloud(500f, 435f, 495f, 315f)),
                ColoringRegion("cherry", "Cherry", "red", Circle(500f, 215f, 62f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 685f, 105f, 16f), DetailSpec.Smile(500f, 735f, 48f, 26f))
        ),
        // 9. Chocolate
        ColoringPage(
            id = "food_chocolate",
            title = "Chocolate",
            category = ColoringCategory.FOOD,
            regions = listOf(
                ColoringRegion("bar", "Chocolate Bar", "brown", RoundRect(255f, 195f, 745f, 605f, 28f)),
                ColoringRegion("foil", "Gold Foil", "gold", RoundRect(245f, 535f, 755f, 615f, 18f)),
                ColoringRegion("wrapper", "Wrapper", "red", RoundRect(235f, 595f, 765f, 865f, 28f))
            ),
            details = listOf(
                DetailSpec.Line(500f, 205f, 500f, 535f, 8f),
                DetailSpec.Line(265f, 365f, 735f, 365f, 8f),
                DetailSpec.CuteEyes(500f, 715f, 115f, 17f),
                DetailSpec.Smile(500f, 765f, 54f, 28f)
            )
        ),
        // 10. Juice
        ColoringPage(
            id = "food_juice",
            title = "Juice",
            category = ColoringCategory.FOOD,
            regions = listOf(
                ColoringRegion("straw", "Straw", "red", SvgPath("M 565 365 L 615 175 L 735 165 L 745 215 L 650 225 L 615 365 Z")),
                ColoringRegion("glass", "Juice Glass", "orange", Polygon(listOf(Pt(305f, 355f), Pt(695f, 355f), Pt(635f, 845f), Pt(365f, 845f)))),
                ColoringRegion("slice", "Orange Slice", "yellow", Circle(315f, 355f, 95f))
            ),
            details = listOf(DetailSpec.CuteEyes(500f, 585f, 105f, 17f), DetailSpec.Smile(500f, 635f, 48f, 28f))
        ),
        // 11. Watermelon Slice
        ColoringPage(
            id = "food_watermelon_slice",
            title = "Watermelon Slice",
            category = ColoringCategory.FOOD,
            regions = listOf(
                ColoringRegion("rind", "Green Rind", "green", ArcBand(500f, 415f, 395f, 315f, 0f, 180f)),
                ColoringRegion("white_ring", "Light Ring", "light_green", ArcBand(500f, 415f, 315f, 270f, 0f, 180f)),
                ColoringRegion("flesh", "Red Watermelon", "red", ArcBand(500f, 415f, 270f, 0f, 0f, 180f))
            ),
            details = listOf(
                DetailSpec.Dot(395f, 535f, 14f), DetailSpec.Dot(500f, 585f, 14f), DetailSpec.Dot(605f, 535f, 14f),
                DetailSpec.CuteEyes(500f, 485f, 95f, 15f), DetailSpec.Smile(500f, 525f, 44f, 22f)
            )
        )
    )
}
