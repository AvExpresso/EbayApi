package com.avsemprize.ebay.callers;

import com.avsemprize.ebay.config.EbayConfig;
import lombok.Builder;
import lombok.Data;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Data

public class Ebay {
    private final EbayConfig config;
    private final EbayAuth auth;
    private final EbayBrowser browser;
    private final EbayInventory inventory;
    private final EbayCatalog catalog;

    @Builder
    private Ebay(EbayConfig config){
        this.config = config;

        OkHttpClient client = new OkHttpClient.Builder()
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(config.getBaseUrl())
                .addConverterFactory(GsonConverterFactory.create())
                .client(client)
                .build();
        this.auth = new EbayAuth(config, config.getBaseUrl(), config.getDataScope() );
        this.browser = new EbayBrowser(retrofit);
        this.inventory = new EbayInventory(retrofit);
        this.catalog = new EbayCatalog(retrofit);
    }


}
