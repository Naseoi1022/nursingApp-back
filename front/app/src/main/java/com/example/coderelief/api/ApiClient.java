package com.example.coderelief.api;

import android.util.Log;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import okhttp3.OkHttpClient;

/**
 * Retrofit을 사용한 API 클라이언트
 */
public class ApiClient {
    
    private static final String TAG = "ApiClient";
    
    // 환경별 BASE_URL 설정
    private static final String BASE_URL_EMULATOR = "http://10.0.2.2:8080/"; // Android 에뮬레이터 (HTTP)
    private static final String BASE_URL_LOCAL = "http://localhost:8080/";   // 로컬 테스트 (HTTP)
    private static final String BASE_URL_DEVICE = "http://192.168.1.100:8080/"; // 실제 기기 (HTTP)
    
    // 현재 사용할 BASE_URL 선택
    // Android 에뮬레이터용 HTTP 사용 (10.0.2.2:8080)
    private static final String BASE_URL = BASE_URL_EMULATOR;
    
    private static Retrofit retrofit = null;
    
    public static Retrofit getClient() {
        if (retrofit == null) {
            Log.d(TAG, "Creating Retrofit client with BASE_URL: " + BASE_URL);
            
            // OkHttpClient 설정 (HTTP 사용으로 SSL 설정 불필요)
            OkHttpClient client = new OkHttpClient.Builder()
                .build();
            
            retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .client(client)
                .build();
        }
        return retrofit;
    }
    
    public static ApiService getApiService() {
        return getClient().create(ApiService.class);
    }
    
    // 현재 BASE_URL 반환 (디버깅용)
    public static String getCurrentBaseUrl() {
        return BASE_URL;
    }
}
