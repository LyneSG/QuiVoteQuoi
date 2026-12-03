package sguichard.receipemanager.datasource.api

import retrofit2.http.GET
import retrofit2.http.Path
import sguichard.receipemanager.data.DataGroupeS
import sguichard.receipemanager.data.DataSingleS

interface ScrutinsService {

    @GET("scrutins")
    suspend fun getScrutins(): DataGroupeS

    @GET("scrutins/{uid}")
    suspend fun getScrutinByUid(@Path("uid") uid: String) : DataSingleS
}