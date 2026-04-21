package com.example.p2.basic_api.data.repository

import com.example.p2.basic_api.data.local.dao.ProductDao
import com.example.p2.basic_api.data.local.entity.ProductEntity
import com.example.p2.basic_api.data.model.ProductRequest
import com.example.p2.basic_api.data.model.ProductResponse
import com.example.p2.basic_api.data.network.ApiService
import kotlinx.coroutines.flow.Flow

class ProductRepository(
    private val api: ApiService,
    private val productDao: ProductDao,
    ) {
    private val tokenBearer = "Bearer x6WxpZW2lCyQWgXubWOCgGgdB1lle01b64-wbDBu4L6asNJeSA"

    suspend fun fetchProduct(): ProductResponse {
        return api.getProducts(tokenBearer)
    }

    suspend fun createProduct(products: List<ProductRequest>): ProductResponse {
        return api.createProduct(tokenBearer, products)
    }

    //Room Database P13
    suspend fun insertProductRoom(product: ProductEntity){
        return productDao.insertProduct(product)
    }

    suspend fun deleteProductRoom(product: ProductEntity) {
        return productDao.deleteProduct(product)
    }

    fun getProductRoom(): Flow<List<ProductEntity>> {
        return productDao.getAllProducts()
    }
}