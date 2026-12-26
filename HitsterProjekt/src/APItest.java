import java.io.*;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.LocalDate;
import java.util.Random;

import org.json.simple.JSONObject;
import org.json.simple.JSONValue;


import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;

import org.json.simple.JSONObject;
import org.json.simple.JSONValue;

public class APItest
{
	public static void sucheSong()
	{
		String content = "error";
		String title, release, artist, cover, preview;
		LocalDate releaseDate;
		Object objContent;
		JSONObject jsonContent;
		Track track;
		
		do	//available in Deutschland und preview available (preview nicht empty/blank?)
		{
			String URL = "https://api.deezer.com/track/" + randInt();
			content = getUrl(URL);
			objContent = JSONValue.parse(content);
			jsonContent = (JSONObject) objContent;
			
		
		title = (String) jsonContent.get("title_short");
		release = (String) jsonContent.get("release_date");
		preview = (String) jsonContent.get("preview");

		releaseDate = LocalDate.parse(release);
		track = new Track(title, releaseDate, preview);
		
		}while(!content.contains("DE") && preview.isEmpty());
		
    	System.out.println(track);
	}
	
	public static int randInt()
	{
		Random r = new Random();
		int random = r.nextInt(1000000, 10000000);	//mögliche Deezer-IDs
		System.out.println(random);
		return random;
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
	
	public static void sucheSongAlt()
	{
		String content, title, release, artist, cover, preview;
		LocalDate releaseDate;
		int i1, i2;
		
		do	//solange kein Error und available in Deutschland und preview available
		{
			String URL = "https://api.deezer.com/track/" + randInt();
			content = getUrl(URL);
		}while(content.contains("error") && !content.contains("DE") && content.contains("preview\":\"\""));

		System.out.println(content.length());
		content = content.replaceAll("\"", "");
		
		System.out.println(content.length());
		System.out.println(content.substring(0,300));
		
		//Titel aus String finden
		i1 = content.indexOf(",title:") + 7;		//nicht möglich mit last index of, da mehrfachnennung
		i2 = content.indexOf(",title_");
		System.out.println("title:" + i1 + " " + i2);
		//title = content.substring(i1,i2);
		
		//Release aus String finden
		i1 = content.indexOf(",release_date:") + 14;		//nicht möglich mit last index of, da mehrfachnennung
		i2 = content.indexOf(",explicit");
		System.out.println("date" + i1 + " " + i2);
		//release = content.substring(i1,i2);
		//releaseDate = LocalDate.parse(release);
		
		//artist aus String finden
		i1 = content.lastIndexOf(",name:");		//letzte nennung von name ist die artist yaay, aber kein eindeutiges ende
		i2 = content.substring(i1,content.length()).indexOf(",link:");
		//artist = content.substring(i1,i2);
		
		//cover aus string finden
		i1 = content.lastIndexOf(",cover_medium:");
		i2 = content.indexOf(",cover_big");
		System.out.println("cover" + i1 + " " + i2);
		//cover = content.substring(i1,i2);
		
		//preview aus string finden
		i1 = content.indexOf(",preview:") + 9;
		i2 = content.indexOf(",bpm:");
		System.out.println("preview" + i1 + " " + i2);
		//preview = content.substring(i1, i2);
		
		/*Track track = new Track(title, artist, releaseDate, cover, preview);
		System.out.println(track);
		System.out.println(cover);
		System.out.println(preview);*/
	}
	
}
