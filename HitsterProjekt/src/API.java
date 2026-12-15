import java.io.BufferedReader;
import java.util.Date;
import java.util.Locale;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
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


	public static Track sucheSong()
	{
		String content;
		do
		{
			String URL = "https://api.deezer.com/track/" + randInt();
			content = getUrl(URL);
		}while(content.contains("error"));
		int i1 = content.indexOf("\"title\":");
		int i2 = content.lastIndexOf("\"title\":");
		content = content.substring(i1, i2);
		content = content.replaceAll("\"", "");
		int j = content.indexOf("\"");

		String[] array = content.split(":");
		array[1] = array[1].replaceAll(",title_short", "");
		
		String title = array[1];
		String release = null;
		String artist = null;
		
		for(int i = 0;i < array.length;i++)
		{
			if(array[i].contains(",explicit_lyrics") == true)
			{
				release = array[i];
				i = array.length;
				release = release.replaceAll(",explicit_lyrics", "");
			}
		}
		
		for(int i = 0;i < array.length;i++)
		{
			if(array[i].contains("artist") == true)
			{
				artist = array[i-2];
				i = array.length;
				artist = artist.replaceAll(",link", "");
			}
		}
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-mm-dd");
		Date releaseDate;
		Track track = new Track();
		try {
			releaseDate = formatter.parse(release);
			track.setArtist(artist);
			track.setTitle(title);
			track.setDate(releaseDate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		return track;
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
