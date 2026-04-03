package com.avsemprize.ebay.config;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EbayConfig {

    public static final String VIEW_PUBLIC_DATA_SCOPE = "https://api.ebay.com/oauth/api_scope";
    public static final String VIEW_SIGNED_IN_CATALOG_DATA = "https://api.ebay.com/oauth/api_scope/commerce.catalog.readonly";
    public static final String BASE_URL = "https://api.ebay.com/";
    public static final String BASE_SANDBOX_URL = "https://api.sandbox.ebay.com/";

    private final String clientId;
    private final String clientSecret;
    private final String baseUrl;
    private final String dataScope;

    public EbayConfig(String clientId, String clientSecret, String baseUrl, String dataScope){
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.baseUrl = baseUrl;
        this.dataScope = dataScope;
    }
}
