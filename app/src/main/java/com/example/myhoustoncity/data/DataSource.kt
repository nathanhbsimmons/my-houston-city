package com.example.myhoustoncity.data

import com.example.myhoustoncity.R

object DataSource {

    val places: List<Place> = listOf(
        // Coffee Shops
        Place(
            id = 1,
            nameRes = R.string.place_blacksmith_name,
            descriptionRes = R.string.place_blacksmith_description,
            addressRes = R.string.place_blacksmith_address,
            category = PlaceCategory.COFFEE_SHOPS,
            imageRes = R.drawable.img_blacksmith
        ),
        Place(
            id = 2,
            nameRes = R.string.place_antidote_name,
            descriptionRes = R.string.place_antidote_description,
            addressRes = R.string.place_antidote_address,
            category = PlaceCategory.COFFEE_SHOPS,
            imageRes = R.drawable.img_antidote
        ),
        Place(
            id = 3,
            nameRes = R.string.place_agora_name,
            descriptionRes = R.string.place_agora_description,
            addressRes = R.string.place_agora_address,
            category = PlaceCategory.COFFEE_SHOPS,
            imageRes = R.drawable.img_agora
        ),
        // Restaurants
        Place(
            id = 4,
            nameRes = R.string.place_pappadeaux_name,
            descriptionRes = R.string.place_pappadeaux_description,
            addressRes = R.string.place_pappadeaux_address,
            category = PlaceCategory.RESTAURANTS,
            imageRes = R.drawable.img_pappadeaux
        ),
        Place(
            id = 5,
            nameRes = R.string.place_ninfas_name,
            descriptionRes = R.string.place_ninfas_description,
            addressRes = R.string.place_ninfas_address,
            category = PlaceCategory.RESTAURANTS,
            imageRes = R.drawable.img_ninfas
        ),
        Place(
            id = 6,
            nameRes = R.string.place_killens_name,
            descriptionRes = R.string.place_killens_description,
            addressRes = R.string.place_killens_address,
            category = PlaceCategory.RESTAURANTS,
            imageRes = R.drawable.img_killens
        ),
        // Kid-Friendly
        Place(
            id = 7,
            nameRes = R.string.place_space_center_name,
            descriptionRes = R.string.place_space_center_description,
            addressRes = R.string.place_space_center_address,
            category = PlaceCategory.KID_FRIENDLY,
            imageRes = R.drawable.img_space_center
        ),
        Place(
            id = 8,
            nameRes = R.string.place_childrens_museum_name,
            descriptionRes = R.string.place_childrens_museum_description,
            addressRes = R.string.place_childrens_museum_address,
            category = PlaceCategory.KID_FRIENDLY,
            imageRes = R.drawable.img_childrens_museum
        ),
        Place(
            id = 9,
            nameRes = R.string.place_houston_zoo_name,
            descriptionRes = R.string.place_houston_zoo_description,
            addressRes = R.string.place_houston_zoo_address,
            category = PlaceCategory.KID_FRIENDLY,
            imageRes = R.drawable.img_houston_zoo
        ),
        // Parks
        Place(
            id = 10,
            nameRes = R.string.place_hermann_park_name,
            descriptionRes = R.string.place_hermann_park_description,
            addressRes = R.string.place_hermann_park_address,
            category = PlaceCategory.PARKS,
            imageRes = R.drawable.img_hermann_park
        ),
        Place(
            id = 11,
            nameRes = R.string.place_buffalo_bayou_name,
            descriptionRes = R.string.place_buffalo_bayou_description,
            addressRes = R.string.place_buffalo_bayou_address,
            category = PlaceCategory.PARKS,
            imageRes = R.drawable.img_buffalo_bayou
        ),
        Place(
            id = 12,
            nameRes = R.string.place_memorial_park_name,
            descriptionRes = R.string.place_memorial_park_description,
            addressRes = R.string.place_memorial_park_address,
            category = PlaceCategory.PARKS,
            imageRes = R.drawable.img_memorial_park
        ),
        // Shopping
        Place(
            id = 13,
            nameRes = R.string.place_galleria_name,
            descriptionRes = R.string.place_galleria_description,
            addressRes = R.string.place_galleria_address,
            category = PlaceCategory.SHOPPING,
            imageRes = R.drawable.img_galleria
        ),
        Place(
            id = 14,
            nameRes = R.string.place_rice_village_name,
            descriptionRes = R.string.place_rice_village_description,
            addressRes = R.string.place_rice_village_address,
            category = PlaceCategory.SHOPPING,
            imageRes = R.drawable.img_rice_village
        ),
        Place(
            id = 15,
            nameRes = R.string.place_highland_village_name,
            descriptionRes = R.string.place_highland_village_description,
            addressRes = R.string.place_highland_village_address,
            category = PlaceCategory.SHOPPING,
            imageRes = R.drawable.img_highland_village
        )
    )

    fun getPlacesByCategory(category: PlaceCategory): List<Place> {
        return places.filter { it.category == category }
    }
}
