package com.avsemprize.ebay.services;

import com.avsemprize.ebay.models.token.EbayToken;
import retrofit2.Call;
import retrofit2.http.*;

public interface EbayTokenAPI {
    @POST("identity/v1/oauth2/token")
    @Headers({"Content-Type: application/x-www-form-urlencoded"})
    Call<EbayToken> getToken(
            @Header("Authorization") String basic,      // "Basic " + base64(id:secret)
            @Field("grant_type") String grantType,      // "client_credentials" | "refresh_token" | "authorization_code"
            @Field("scope") String scopes,              // space-separated
            @Field("refresh_token") String refreshToken,// null/omitted for client_credentials
            @Field("code") String authCode,             // only for authorization_code exchange
            @Field("redirect_uri") String redirectUri   // RuName again, only for authorization_code
    );

}
