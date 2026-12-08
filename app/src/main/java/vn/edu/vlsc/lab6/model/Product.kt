package vn.edu.vlsc.lab6.model

import com.google.gson.annotations.SerializedName

data class Rating(
    @SerializedName("rate") val rate: Double,
    @SerializedName("count") val count: Int
)

data class Product(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("price") val price: Double,
    @SerializedName("image") val imageUrl: String,
    @SerializedName("description") val description: String? = null,
    @SerializedName("category") val category: String? = null,
    @SerializedName("rating") val rating: Rating? = null
)
