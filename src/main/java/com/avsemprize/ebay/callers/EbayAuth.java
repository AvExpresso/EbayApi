package com.avsemprize.ebay.callers;

import com.avsemprize.ebay.config.EbayConfig;
import com.avsemprize.ebay.models.token.EbayToken;
import com.avsemprize.ebay.services.EbayTokenAPI;
import okhttp3.HttpUrl;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;


public class EbayAuth extends BaseCaller{
    public static final String PRODUCTION_AUTH_URL = "https://auth.ebay.com/oauth2/authorize";
    public static final String SANDBOX_AUTH_URL = "https://auth.sandbox.ebay.com/oauth2/authorize";

    private final EbayConfig config;
    private EbayTokenAPI ebayTokenAPI;

    public EbayAuth(Retrofit retrofit, EbayConfig config){
        this.config = config;
        ebayTokenAPI = retrofit.create(EbayTokenAPI.class);
    }

    public EbayToken getToken(String clientId, String clientSecret, String grantType, String scopes, String refreshToken, String authCode){
        try {
            String credentials = clientId + ":" + clientSecret;
            String encodedCredentials = Base64.getEncoder().encodeToString(credentials.getBytes());
            String authHeader = "Basic " + encodedCredentials;
            Call<EbayToken> call = ebayTokenAPI.getToken(authHeader, grantType, scopes, refreshToken, authCode, this.config.getRedirectURL());
            Response<EbayToken> response = call.execute();
            if(response.isSuccessful()) return response.body();
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    public EbayToken getAppToken(String clientId, String clientSecret, String scopes){
        return getToken(clientId, clientSecret, "client_credentials", scopes, null, null);
    }

    public EbayToken refreshAppToken(String clientId, String clientSecret, String refreshToken){
       return getToken(clientId, clientSecret, "refresh_token", null, refreshToken, null);
    }
    public HttpUrl buildConsentUrl(String authURL, String clientId, String scopes, String state, String redirectURI) {

        HttpUrl base = HttpUrl.parse(authURL);   // https://auth.sandbox.ebay.com/oauth2/authorize
        if (base == null) throw new IllegalArgumentException("bad authorize URL");
        return base.newBuilder()
                .addQueryParameter("client_id", clientId)
                .addQueryParameter("redirect_uri", redirectURI)   // ← RuName, spelled redirect_uri
                .addQueryParameter("response_type", "code")
                .addQueryParameter("scope", scopes)
                .addQueryParameter("prompt", "login")                    // optional
                .addQueryParameter("state", state)
                .build();
    }
    private String encodeValue(String value){
        try {
            return URLEncoder.encode(value, StandardCharsets.UTF_8.toString());
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }
}
