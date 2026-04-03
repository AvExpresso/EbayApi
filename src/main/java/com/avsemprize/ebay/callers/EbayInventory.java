package com.avsemprize.ebay.callers;

import com.avsemprize.ebay.models.inventory.inventoryitem.InventoryItem;
import com.avsemprize.ebay.models.inventory.inventoryitem.InventoryResponse;
import com.avsemprize.ebay.models.inventory.offer.EbayOffer;
import com.avsemprize.ebay.models.token.EbayToken;
import com.avsemprize.ebay.services.EbayInventoryAPI;
import retrofit2.Call;
import retrofit2.Retrofit;

public class EbayInventory extends BaseCaller{
    private final EbayInventoryAPI inventoryAPI;

    public EbayInventory(Retrofit retrofit){
       this.inventoryAPI = retrofit.create(EbayInventoryAPI.class);
    }
    public Call<InventoryResponse> insertInventoryItem(String sku, InventoryItem item, EbayToken token){
        String authToken = getAuthToken(token);
        return inventoryAPI.insertInventoryItem(authToken, sku, item);
    }
    public Call<InventoryResponse> createOffer(EbayOffer offer, EbayToken token){
        String authToken = getAuthToken(token);
        return inventoryAPI.createOffer(authToken, offer);
    }

}
