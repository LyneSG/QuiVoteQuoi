package sguichard.receipemanager.datasource.api

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import sguichard.receipemanager.constant.LEGISLATURE
import sguichard.receipemanager.data.DataGroupD
import sguichard.receipemanager.data.DataSingleD

interface DeputesService {

    @GET("deputes")
    suspend fun getDeputes(
        @Query("page")page: Int = 1,
        @Query("legislature")legislature: Int = LEGISLATURE,
        @Query("page_size")pageSize: Int = 50
    ): DataGroupD

    @GET("deputes/{uid}")
    suspend fun getDeputeByUID(@Path("uid") uid: String): DataSingleD
}