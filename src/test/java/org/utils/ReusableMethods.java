package org.utils;

import io.restassured.path.json.JsonPath;

public class ReusableMethods {
	
	public static String jsonToString(String res,String path) {
		// TODO Auto-generated method stub
		
		JsonPath jp = new JsonPath(res);
		String value = jp.getString(path);
		return value;

	}
	
//  JsonPath jp2 = new JsonPath(getRes);
//  String actualAddress = jp2.getString("address");

}
