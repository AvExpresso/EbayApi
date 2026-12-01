package com.avsemprize.ebay.services;

import com.avsemprize.ebay.models.inventory.inventoryitem.InventoryItem;
import com.avsemprize.ebay.models.inventory.inventoryitem.InventoryResponse;
import com.avsemprize.ebay.models.inventory.inventoryitem.OfferResponse;
import com.avsemprize.ebay.models.inventory.offer.EbayOffer;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.Map;

public interface EbayInventoryAPI {
    /**
     * Create or replace an inventory item.
     *
     * @param sku   Your internal SKU (path param)
     * @param item  Body containing product, availability, images, etc.
     * @return      Raw response (you can map to a POJO if you need the response body)
     */
    @Headers("Content-Type: application/json")
    @PUT("sell/inventory/v1/inventory_item/{sku}")
    Call<InventoryResponse> insertInventoryItem(
            @Header("Authorization") String authHeader,
            @Path("sku") String sku,
            @Body InventoryItem item);

    /**
     * Create an offer (publishes the listing).
     *
     * @param offer  Body describing price, quantity, marketplace, policies…
     * @return       Raw response (normally 201 Created with an offerId in the Location header)
     */
    @Headers("Content-Type: application/json")
    @POST("sell/inventory/v1/offer")
    Call<OfferResponse> createOffer(@Header("Authorization") String authHeader, @Body EbayOffer offer);

    /**
     *  Publishes post to ebay
     * @param authHeader
     * @param offerId
     * @param body no body is needed
     * @return
     */
    @Headers("Content-Type: application/json")
    @POST("sell/inventory/v1/offer/{offerId}/publish")
    Call<Map<String, Object>> publishOffer(@Header("Authorization") String authHeader,
                           @Path("offerId") String offerId,
                           @Body Object body);
}
