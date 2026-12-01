package com.avsemprize.ebay.callers;

import com.avsemprize.ebay.models.inventory.inventoryitem.InventoryItem;
import com.avsemprize.ebay.models.inventory.inventoryitem.InventoryResponse;
import com.avsemprize.ebay.models.inventory.inventoryitem.OfferResponse;
import com.avsemprize.ebay.models.inventory.offer.EbayOffer;
import com.avsemprize.ebay.models.token.EbayToken;
import com.avsemprize.ebay.services.EbayInventoryAPI;
import retrofit2.Call;
import retrofit2.Retrofit;

import java.util.Map;

public class EbayInventory extends BaseCaller{
    private final EbayInventoryAPI inventoryAPI;
    public static final String INVENTORY_API_SCOPE = "https://api.ebay.com/oauth/api_scope/sell.inventory.readonly https://api.ebay.com/oauth/api_scope/sell.inventory";


    public EbayInventory(Retrofit retrofit){
        this.inventoryAPI = retrofit.create(EbayInventoryAPI.class);
    }
    public Call<InventoryResponse> insertInventoryItem(String sku, InventoryItem item, EbayToken token){
        String authToken = getAuthToken(token);
        return inventoryAPI.insertInventoryItem(authToken, sku, item);
    }
    public Call<OfferResponse> createOffer(EbayOffer offer, EbayToken token){
        String authToken = getAuthToken(token);
        return inventoryAPI.createOffer(authToken, offer);
    }

    public Call<Map<String, Object>> publishListing(String offerId,  EbayToken token){
        String authToken = getAuthToken(token);
        return inventoryAPI.publishOffer(authToken, offerId, null);
    }

}
