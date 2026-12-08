import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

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
		System.out.println(sucheSong("Killer_Queen"));
	}

	public static String sucheSong(String searchTerm)
	{
		String URL = "https://api.deezer.com/search/track/?q=" + searchTerm;
		
		String content = getUrl(URL);
		
		return content;
	}
	
	public static String getUrl(String URL)
	{
		CloseableHttpClient httpClient = HttpClients.createDefault();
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
}
