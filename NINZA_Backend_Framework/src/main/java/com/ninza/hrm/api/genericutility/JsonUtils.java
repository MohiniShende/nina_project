package com.ninza.hrm.api.genericutility;

import java.util.List;

import com.jayway.jsonpath.JsonPath;

import  static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class JsonUtils {
	fileUtility flib= new fileUtility();
	public String getDataOnJsonPath(Response resp,String jsonXpath) {
		List<Object> list=JsonPath.read(resp.asString(),jsonXpath);
		return list.get(0).toString();
		
	}
	public String getDataOnxmlPath(Response resp,String xmlXpath) {
		return resp.xmlPath().get(xmlXpath);
		
	}
	
	public boolean VerifyDataOnJsonPath(Response resp,String jsonXpath,String expectedData) {
		List<String>list =JsonPath.read(resp.asString(), jsonXpath);
		boolean flag= false;
		for(String str: list) {
			if(str.equals(expectedData)) {
				System.out.println(expectedData+"is available==pass");
				flag=true;
			}
		}
		if(flag==false) {
			System.out.println(expectedData +"is not availalbe");
		}
		return flag;
	}
	public String getAcessToken() throws Throwable {
		
		Response resp= given()
				.formParam("client_id", flib.getDataFromPropertiesFile("clientId"))
				.formParam("client_Secret", flib.getDataFromPropertiesFile("clientSecret"))
				.formParam("grant_type", "client_credentials")
				.when()
				.post("http://49.249.28.218:8091/auth/realms/ninza/protocol/openid-connect/token");
		
		//capture data from the response
		String token=resp.jsonPath().get("access_token");
		return token;
		
				
	}

}
