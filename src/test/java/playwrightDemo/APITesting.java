package playwrightDemo;

import java.util.HashMap;
import java.util.List;

import org.assertj.core.api.Assertions;
import org.json.JSONObject;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;

public class APITesting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// request build
		Playwright playwright = Playwright.create();

		HashMap<String, String> headerMap = new HashMap<String, String>();
		headerMap.put("Content-Type", "application/json");
		headerMap.put("Accept", "application/json");

		APIRequestContext requestContext = playwright.request().newContext(new APIRequest.NewContextOptions()
				.setBaseURL("https://jsonplaceholder.typicode.com").setExtraHTTPHeaders(headerMap));
		
		
		//get request
		
		APIResponse response= requestContext.get("/users/1");
		System.out.println(response);
		System.out.println(response.statusText()+" "+response.status());
		System.out.println(response.text());
		Assertions.assertThat(response.status()).isIn(200,201);
		
		JSONObject jsonObject=new JSONObject(response.text());
		System.out.println(jsonObject.get("username"));
		Assertions.assertThat(jsonObject.get("username")).isEqualTo("Bret");
		
		//post request
		
		HashMap<String,Object>postBody=new HashMap<String,Object>();
		postBody.put("title", "Playwright API Automation");
        postBody.put("body", "Testing POST from Java");
        postBody.put("userId", 10);
        
        APIResponse postResponse= requestContext.post("/posts",RequestOptions.create().setData(postBody));
        System.out.println(postResponse.status()+" "+postResponse.statusText()+" "+postResponse.ok());
        System.out.println(postResponse.text());
        
        JSONObject responseJsonObject=new JSONObject(postResponse.text());
        Assertions.assertThat(responseJsonObject.get("title")).isEqualTo("Playwright API Automation");
        Assertions.assertThat(responseJsonObject.get("userId")).isEqualTo(10);
        
        //put request
        HashMap<String,Object>putBody=new HashMap<String,Object>();
        putBody.put("id", 1);
        putBody.put("title", "Playwright API Automation");
        putBody.put("body", "Testing PUT from Java");
        putBody.put("userId", 10);
        
        String url="/posts/{id}".replace("{id}", "1");
      APIResponse putResponse=  requestContext.put(url,RequestOptions.create().setData(putBody));
      System.out.println(putResponse.status()+" "+putResponse.statusText()+" "+putResponse.ok());
      System.out.println(putResponse.text());
      
      JSONObject responsePut=new JSONObject(putResponse.text());
      Assertions.assertThat(responsePut.get("body")).isEqualTo("Testing PUT from Java");
      Assertions.assertThat(responsePut.get("userId")).isEqualTo(10);
      
      
      //delete
      
      String deleteUrl="/posts/{id}".replace("{id}", "1");
      APIResponse deleteResponse= requestContext.delete(deleteUrl);
      Assertions.assertThat(deleteResponse.status()).isIn(200,201);
      System.out.println(deleteResponse.ok());
      System.out.println(deleteResponse.text());
      
      requestContext.dispose();
      playwright.close();
        

	}

}
