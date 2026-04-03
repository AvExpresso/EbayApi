package com.avsemprize.ebay.callers;

import com.avsemprize.ebay.config.EbayConfig;
import com.avsemprize.ebay.interceptor.EbayTokenInterceptor;
import com.avsemprize.ebay.services.EbayTokenAPI;
import okhttp3.OkHttpClient;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class EbayAuth extends BaseCaller{

    private final String clientId, clientSecret;
    private EbayTokenAPI ebayTokenAPI;

    public EbayAuth(EbayConfig config, String baseUrl, String scopes){
        this.clientId = config.getClientId();
        this.clientSecret = config.getClientSecret();
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(new EbayTokenInterceptor(clientId, clientSecret, scopes))
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(GsonConverterFactory.create())
                .client(client)
                .build();
        ebayTokenAPI = retrofit.create(EbayTokenAPI.class);
    }

    public Call<com.avsemprize.ebay.models.token.EbayToken> callGetToken(){
        return ebayTokenAPI.getAuthToken();
    }
    public com.avsemprize.ebay.models.token.EbayToken getToken(){
        try {
            return ebayTokenAPI.getAuthToken().execute().body();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private String encodeValue(String value){
        try {
            return URLEncoder.encode(value, StandardCharsets.UTF_8.toString());
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }
}
