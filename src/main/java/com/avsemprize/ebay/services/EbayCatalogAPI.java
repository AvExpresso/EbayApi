package com.avsemprize.ebay.services;

import com.avsemprize.ebay.models.browse.itemsummarysearch.BrowseItemSummarySearch;
import com.avsemprize.ebay.models.catalog.EbayProductSearchSummary;
import com.avsemprize.ebay.models.catalog.ProductSummary;
import com.avsemprize.ebay.models.token.EbayToken;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.Map;

public interface EbayCatalogAPI{

    /**
     *
     * @param q
     * @param gtin
     * @param mpn
     * @param categoryIds
     * @param aspectFilter
     * @param fieldGroups
     * @param limit
     * @param offset
     * @return
     */
    @GET("commerce/catalog/v1_beta/product_summary/search")
    @Headers({"X-EBAY-C-MARKETPLACE-ID: EBAY_US"})
    Call<EbayProductSearchSummary>  searchProducts(
            @Header("Authorization") String authHeader,
            @Query("q") String q,
            @Query("gtin") String gtin,
            @Query("mpn") String mpn,
            @Query("category_ids") String categoryIds,
            @Query("aspect_filter") Map<String, Object> aspectFilter,
            @Query("fieldgroups") String fieldGroups,
            @Query("limit") String limit,
            @Query("offset") String offset
    );
    @GET("commerce/catalog/v1_beta/product/{epid}")
    @Headers({"X-EBAY-C-MARKETPLACE-ID: EBAY_US"})
    Call<ProductSummary> getProduct(@Header("Authorization") String authHeader, @Path("epid") String epid);

}
