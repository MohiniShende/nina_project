
package com.ninza.hrm.api.baseClass;


import java.sql.SQLException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.ninza.hrm.api.genericutility.DataBaseUtility;
import com.ninza.hrm.api.genericutility.JavaUtility;
import com.ninza.hrm.api.genericutility.fileUtility;

import  static io.restassured.RestAssured.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseApiClass {
	public JavaUtility jlib= new JavaUtility();
	public fileUtility flib= new fileUtility ();
	public DataBaseUtility dblib= new DataBaseUtility();
	 public static RequestSpecification specReqObj;
	public  static ResponseSpecification responsespecObj;
    
	@BeforeSuite
	public void configBeforeSuite() throws Throwable {
		dblib.connectToDB();
		System.out.println("== connect DB===");
		RequestSpecBuilder builder= new RequestSpecBuilder();
		builder.setContentType(ContentType.JSON);
		builder.setAuth(basic("username", "password"));
	    builder.addHeader("", "");
	    builder.setBaseUri(flib.getDataFromPropertiesFile("BASEURI"));
	    specReqObj = builder.build();
	     
	     ResponseSpecBuilder   resbuilder= new ResponseSpecBuilder();
	     resbuilder.expectContentType(ContentType.JSON);
	     responsespecObj = resbuilder.build();
	      
	}
	
	@AfterSuite
     public void configAfterSuite() throws SQLException{
   	  dblib.closeDbconnection();
   	System.out.println("== disconnect DB===");
     }

}
