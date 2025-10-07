package com.example.testretrofit.network;

import com.example.testretrofit.api.JsonPlaceholderApi;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Retrofit Client Manager - Singleton pattern
 * This class demonstrates proper Retrofit setup with:
 * - Base URL configuration
 * - Gson converter for JSON parsing
 * - HTTP logging interceptor for debugging
 * - OkHttpClient customization
 * - Singleton pattern for efficient resource usage
 */
public class RetrofitClient {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/";
    private static RetrofitClient instance;
    private static Retrofit retrofit;

    // Private constructor for singleton pattern
    private RetrofitClient() {
        // Create HTTP logging interceptor
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

        // Build OkHttpClient with interceptors
        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                // You can add more interceptors here:
                // .addInterceptor(new AuthInterceptor()) // For authentication
                // .connectTimeout(30, TimeUnit.SECONDS) // Connection timeout
                // .readTimeout(30, TimeUnit.SECONDS)    // Read timeout
                // .writeTimeout(30, TimeUnit.SECONDS)   // Write timeout
                .build();

        // Build Retrofit instance
        retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                // You can add more converter factories:
                // .addConverterFactory(ScalarsConverterFactory.create()) // For String responses
                // .addCallAdapterFactory(RxJava2CallAdapterFactory.create()) // For RxJava
                .build();
    }

    /**
     * Get singleton instance of RetrofitClient
     */
    public static synchronized RetrofitClient getInstance() {
        if (instance == null) {
            instance = new RetrofitClient();
        }
        return instance;
    }

    /**
     * Get API service instance
     */
    public JsonPlaceholderApi getApiService() {
        return retrofit.create(JsonPlaceholderApi.class);
    }

    /**
     * Get Retrofit instance (for advanced usage)
     */
    public Retrofit getRetrofit() {
        return retrofit;
    }
}
