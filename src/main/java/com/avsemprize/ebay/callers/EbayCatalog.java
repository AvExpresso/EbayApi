package com.avsemprize.ebay.callers;

import com.avsemprize.ebay.models.catalog.EbayProductSearchSummary;
import com.avsemprize.ebay.models.catalog.ProductSummary;
import com.avsemprize.ebay.models.token.EbayToken;
import com.avsemprize.ebay.services.EbayCatalogAPI;
import retrofit2.Call;
import retrofit2.Retrofit;

import java.util.Map;

public class EbayCatalog extends BaseCaller {
    public static final String CATALOG_API_SCOPE = "https://api.ebay.com/oauth/api_scope/commerce.catalog.readonly https://api.ebay.com/oauth/api_scope/sell.inventory";
    private final EbayCatalogAPI catalogAPI;

    public EbayCatalog(Retrofit retrofit){
        this.catalogAPI = retrofit.create(EbayCatalogAPI.class);
    }

    public Call<EbayProductSearchSummary> ebayProductSearchSummary(String q,
                                                                   String gtin,
                                                                   String mpn,
                                                                   String categoryIds,
                                                                   Map<String, Object> aspectFilter,
                                                                   String fieldGroups,
                                                                   String limit,
                                                                   String offset, EbayToken ebayToken){
        String authToken = getAuthToken(ebayToken);
        return catalogAPI.searchProducts(authToken, q, gtin, mpn, categoryIds, aspectFilter, fieldGroups, limit, offset);
    }
    Call<ProductSummary> ebayProduct(String epid, EbayToken token){
        String authToken = getAuthToken(token);
        return  catalogAPI.getProduct(authToken, epid);
    }
}
