import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.data.api.CoursesApi
import com.example.data.api.JsonCoursesApi
import org.koin.android.ext.koin.androidContext


val networkModule = module {
    single<CoursesApi> {
        JsonCoursesApi(androidContext())
//        Retrofit.Builder()
//            .baseUrl("http://10.0.2.2:5000/")
//            .addConverterFactory(GsonConverterFactory.create())
//            .build()
//            .create(CoursesApi::class.java)
    }
}