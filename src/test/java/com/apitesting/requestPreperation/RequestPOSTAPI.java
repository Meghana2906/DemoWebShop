package com.apitesting.requestPreperation;


import com.apitesting.POJO.POSTDATA;

import java.util.HashMap;
import java.util.Map;

public class RequestPOSTAPI {

    public Map<String, String> prepareTheRequestBody() {


        Map<String, String> dataMap = new HashMap<String, String>();
        dataMap.put("name", "XYZZ Devicel");
        return dataMap;
    }

    public Object prepareTheRequestBodyUsingPOJO() {
        POSTDATA dataInPostRequest = new POSTDATA();
        dataInPostRequest.setName("XYZ Device");
        return dataInPostRequest;
    }
}
