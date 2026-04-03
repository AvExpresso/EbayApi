package com.avsemprize.ebay.callers;

import com.avsemprize.ebay.models.token.EbayToken;

public class BaseCaller {

    public String getAuthToken(EbayToken token){
        return "Bearer " + token.getAccess_token();
    }





}
