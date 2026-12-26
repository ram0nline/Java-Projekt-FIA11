package testBrowser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.http.HttpClient;
/*
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
*/
import org.json.simple.JSONObject;
import org.json.simple.JSONValue;

//import com.google.gson.*;

public class TestProjekt 
{

	public static void main(String[] args) 
	{
		testGson();
	}
	public static void testGson()
	{
		// JSON string
        //String jsonString = "{\"name\":\"John\",\"age\":30,\"isStudent\":false,\"hobbies\":[\"reading\",\"swimming\"]}";
 
        // Create a Gson instance
        //Gson gson = new Gson();

        // Convert the string to a JsonObject
        //JsonObject obj = gson.fromJson(jsonString, name.class);
        
		String jsonString ="{\"Full Name\":\"Ritu Sharma\",\"Tuition Fees\":65400.0,\"Roll No.\":1704310046}";

        Object obj = JSONValue.parse(jsonString);
        JSONObject jsonObject = (JSONObject) obj;
        String name = (String) jsonObject.get("Full Name");
        double fees = (Double) jsonObject.get("Tuition Fees");
        long rollNo = (Long) jsonObject.get("Roll No.");

        System.out.println(name + " " + fees + " " + rollNo);
        

        
	}
	/*public static String sucheSerien(String searchTerm) 
	{
		String URL = "http://api.tvmaze.com/search/shows?q=" + searchTerm;
	
		String content = getUrl(URL);
			
		return content;
	}
			
	public static String getUrl(String url) 
	{
		CloseableHttpClient httpClient = HttpClients.createDefault();
		HttpGet httpget = new HttpGet(url);
			
		String urlContent = "";
			
		ResponseHandler<String> rh = new ResponseHandler<String>() 
		{
			
			@Override
			public String handleResponse(HttpResponse hr) throws ClientProtocolException, IOException 
			{
				HttpEntity entity = hr.getEntity();
							
				if(entity == null)
				{
					throw new ClientProtocolException("Resonse contains no content"); 
				}
							
				BufferedReader br = new BufferedReader(new InputStreamReader(entity.getContent()));
							
				StringBuilder sb = new StringBuilder();
				String output;
				while((output = br.readLine()) != null)
				{
					sb.append(output);
				}
				return sb.toString();
			}
						
		};
					
		try
		{
			urlContent = httpClient.execute(httpget, rh);
		}
					
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return urlContent;
	}
	*/
}
