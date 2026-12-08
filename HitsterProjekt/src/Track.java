import java.util.Date;

public class Track
{
	private String title;
	private String artist;
	private Date date;

	// Konstruktoren
	public Track(String title, String artist, Date date)
	{
		super();
		this.title = title;
		this.artist = artist;
		this.date = date;
	}

	// getter und setter
	public String getTitle()
	{
		return title;
	}

	public void setTitle(String title)
	{
		this.title = title;
	}

	public String getArtist()
	{
		return artist;
	}

	public void setArtist(String artist)
	{
		this.artist = artist;
	}

	public Date getDate()
	{
		return date;
	}

	public void setDate(Date date)
	{
		this.date = date;
	}

	// Methoden
	@Override
	public String toString()
	{
		return "Track: " + title + " Artist: " + artist + " Date: " + date;
	}
}
