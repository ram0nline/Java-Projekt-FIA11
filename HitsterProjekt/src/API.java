import java.io.BufferedReader;

import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;


import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;

public class API 
{

	public static void main(String[] args) 
	{
		System.out.println(sucheSong());
	}

	public static String sucheSong()
	{
		String content;
		do
		{
			String URL = "https://api.deezer.com/track/" + randInt();
			content = getUrl(URL);
		}while(content.contains("error"));
		//content = content.replace("{\"id\":", "");
		int i2 = content.indexOf("\"title\":");
		int i = content.lastIndexOf("\"title\":");
		content = content.substring(i2, i);
		//String[] array = content.split(":");
		return content;
	}
	
	public static String getUrl(String URL)
	{
		CloseableHttpClient httpClient = HttpClients.createMinimal();
		HttpGet httpget = new HttpGet(URL);
		
		String urlContent = "";
		
		ResponseHandler<String> rh = new ResponseHandler<String>() 
		{
			@Override
			public String handleResponse(HttpResponse hr) throws ClientProtocolException, IOException 
			{
				HttpEntity entity = hr.getEntity();
				if(entity == null)
				{
					throw new ClientProtocolException("Response contains no content");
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
	
	public static int randInt()
	{
		Random r = new Random();
		int random = r.nextInt(100000000);
		System.out.println(random);
		return random;
	}
}
