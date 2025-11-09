import com.example.mycity.R
import com.example.mycity.model.MyCity

object LocalMyCityDataProvider {
    val CATEGORY_CAFE = R.string.cafeteria
    val CATEGORY_RESTAURANT = R.string.restaurantes
    val CATEGORY_PARK = R.string.parques
    val CATEGORY_MALL = R.string.centros_comerciales

    val allRecommendations: List<MyCity> = listOf(
        MyCity(
            id = 101,
            categoryResourceId = CATEGORY_CAFE,
            titleResourceId = R.string.cafe_number1_title,
            subtitleResourceId = R.string.cafe_number1_subtitle,
            imageResourceId = R.drawable.cafeteria,
            myCityImageBanner = R.drawable.cafeteria_banner,
            myCityDetails = R.string.cafe_number1_description
        ),
        MyCity(
            id = 102,
            categoryResourceId = CATEGORY_CAFE,
            titleResourceId = R.string.cafe_number2_title,
            subtitleResourceId = R.string.cafe_number2_subtitle,
            imageResourceId = R.drawable.cafeteria,
            myCityImageBanner = R.drawable.cafeteria_banner,
            myCityDetails = R.string.cafe_number2_description
        ),
        MyCity(
            id = 103,
            categoryResourceId = CATEGORY_CAFE,
            titleResourceId = R.string.cafe_number3_title,
            subtitleResourceId = R.string.cafe_number3_subtitle,
            imageResourceId = R.drawable.cafeteria,
            myCityImageBanner = R.drawable.cafeteria_banner,
            myCityDetails = R.string.cafe_number3_description
        ),

        MyCity(
            id = 201,
            categoryResourceId = CATEGORY_RESTAURANT,
            titleResourceId = R.string.rest_num1_title,
            subtitleResourceId = R.string.rest_num1_subtitle,
            imageResourceId = R.drawable.restaurante,
            myCityImageBanner = R.drawable.restaurante_banner,
            myCityDetails = R.string.rest_num1_description
        ),
        MyCity(
            id = 202,
            categoryResourceId = CATEGORY_RESTAURANT,
            titleResourceId = R.string.rest_num2_title,
            subtitleResourceId = R.string.rest_num2_subtitle,
            imageResourceId = R.drawable.restaurante,
            myCityImageBanner = R.drawable.restaurante_banner,
            myCityDetails = R.string.rest_num2_description
        ),
        MyCity(
            id = 203,
            categoryResourceId = CATEGORY_RESTAURANT,
            titleResourceId = R.string.rest_num3_title,
            subtitleResourceId = R.string.rest_num3_subtitle,
            imageResourceId = R.drawable.restaurante,
            myCityImageBanner = R.drawable.restaurante_banner,
            myCityDetails = R.string.rest_num3_description
        ),

        MyCity(
            id = 301,
            categoryResourceId = CATEGORY_PARK,
            titleResourceId = R.string.parque_num1_title,
            subtitleResourceId = R.string.parque_num1_subtitle,
            imageResourceId = R.drawable.parque,
            myCityImageBanner = R.drawable.parque_banner,
            myCityDetails = R.string.parque_num1_description
        ),
        MyCity(
            id = 302,
            categoryResourceId = CATEGORY_PARK,
            titleResourceId = R.string.parque_num2_title,
            subtitleResourceId = R.string.parque_num2_subtitle,
            imageResourceId = R.drawable.parque,
            myCityImageBanner = R.drawable.parque_banner,
            myCityDetails = R.string.parque_num2_description
        ),
        MyCity(
            id = 303,
            categoryResourceId = CATEGORY_PARK,
            titleResourceId = R.string.parque_num3_title,
            subtitleResourceId = R.string.parque_num3_subtitle,
            imageResourceId = R.drawable.parque,
            myCityImageBanner = R.drawable.parque_banner,
            myCityDetails = R.string.rest_num3_description
        ),

        MyCity(
            id = 401,
            categoryResourceId = CATEGORY_MALL,
            titleResourceId = R.string.mall_num1_title,
            subtitleResourceId = R.string.mall_num1_subtitle,
            imageResourceId = R.drawable.centrocomercial,
            myCityImageBanner = R.drawable.centrocomercial_banner,
            myCityDetails = R.string.mall_num1_description
        ),
        MyCity(
            id = 402,
            categoryResourceId = CATEGORY_MALL,
            titleResourceId = R.string.mall_num2_title,
            subtitleResourceId = R.string.mall_num2_subtitle,
            imageResourceId = R.drawable.centrocomercial,
            myCityImageBanner = R.drawable.centrocomercial_banner,
            myCityDetails = R.string.mall_num2_description
        ),
        MyCity(
            id = 403,
            categoryResourceId = CATEGORY_MALL,
            titleResourceId = R.string.mall_num3_title,
            subtitleResourceId = R.string.mall_num3_subtitle,
            imageResourceId = R.drawable.centrocomercial,
            myCityImageBanner = R.drawable.centrocomercial_banner,
            myCityDetails = R.string.mall_num3_description
        )
    )

    val defaultMyCity = allRecommendations[0]

    fun getCategories(): List<Int> {
        return allRecommendations.map { it.categoryResourceId }.distinct()
    }

    fun getRecommendationsByCategory(categoryResourceId: Int): List<MyCity> {
        return allRecommendations.filter { it.categoryResourceId == categoryResourceId }
    }
}