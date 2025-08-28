package com.ninza.hrm.api.project.test;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.ninja.hrm.api.pojoclass.ProjectPojo;
import com.ninja.hrm.constant.endpoints.IEndPoint;
import com.ninza.hrm.api.baseClass.BaseApiClass;
import com.ninza.hrm.api.genericutility.DataBaseUtility;
import com.ninza.hrm.api.genericutility.JavaUtility;
import com.ninza.hrm.api.genericutility.fileUtility;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static  io.restassured.RestAssured.*;
import static org.junit.Assert.assertThat;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

public class ProjectTest extends BaseApiClass {
	
	
 // 2 nd test case we can access 
ProjectPojo pobj;
@Test
public void addSingleProjectWithCreated() throws Throwable {
	
	
	//create an object  to pojo class
	/*Random random= new Random();
	
	int ranNum=random.nextInt(5000);

	*/
	String BASEURI=flib.getDataFromPropertiesFile("BASEUri");
	String expsucessmsg= "Successfully Added";
	String projectName="ABB_"+jlib.getRandomNumber();
	 pobj= new ProjectPojo(projectName,"Created","Deepak",0);
	
	// verify the projectname in api layer (Response body)
			Response resp=given()
			.spec(specReqObj)
	//		.contentType(ContentType.JSON)
			
		
			.body(pobj)
			.when()
			//.post(BASEURI+IEndPoint.ADD_PROJ);
			.post(IEndPoint.ADD_PROJ);
			resp.then()
			.assertThat().statusCode(201)
		     .assertThat().time(Matchers.lessThan(3000L))
		     //.assertThat().contentType(ContentType.JSON)
		     .spec(responsespecObj)
			.log().all();
			String actsucessmsg=resp.jsonPath().get("msg");// capture json from response
			Assert.assertEquals(expsucessmsg, actsucessmsg);
			
			//verify the projectName in DB layer(in database)
			/*boolean flag= false;
			Driver driverRef= new Driver();
		  DriverManager.registerDriver(driverRef);
			Connection con= DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninja_hrm","root@%","root");
			ResultSet result=con.createStatement().executeQuery("select* from project");
			while(result.next()) {
				if(result.getString(4).equals(projectName)) {
					flag= true;
					break;
					
				}
			}
			con.close();
			*/
			
		boolean	flag =dblib.executeQueryVerifyAndGetData("select * from project, 4,projectName", 0, actsucessmsg);
			Assert.assertTrue(flag,"project in DB is not verified");
			
}

      @Test(dependsOnMethods ="addSingleProjectWithCreated(")
public void  createDuplicateProjectTest() throws Throwable { // 2nd test always depends on first test test case becuase pojo clas  created in firest test case 
    	  String BASEURI=flib.getDataFromPropertiesFile("BASEUri");
    	  given()
			//.contentType(ContentType.JSON)
			.spec(specReqObj)
			.body(pobj)
			.when()
			//.post(BASEURI+IEndPoint.ADD_PROJ)
			.post(IEndPoint.ADD_PROJ)
			
			.then()
			//.assertThat().statusCode(409)
			
			.assertThat().statusCode(409)
			.spec(responsespecObj)
		.log().all();
    	  
			
	
}
      
}

