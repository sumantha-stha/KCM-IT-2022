package com.example.kcmitapp.apicall;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiService {

    private static Retrofit retrofit = null;

    //    private static String BASE_URL = "https://user-api.ayushbajagain.com.np/api/v1/";
    private static String BASE_URL = "http://172.237.44.29:7777/api/v1/";

    private ApiService() {

    }

    public static Retrofit getInstance() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }

        return retrofit;
    }
}
