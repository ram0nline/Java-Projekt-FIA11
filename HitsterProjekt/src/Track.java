import java.time.LocalDate;

public class Track
{
	private String title;
	private String artist;
	private LocalDate date;
	private String cover;
	private String preview;

	// Konstruktoren
	public Track(String title, String artist, LocalDate date)
	{
		this.title = title;
		this.artist = artist;
		this.date = date;
	}
	
	public Track(String title, String artist, LocalDate date, String cover, String preview)
	{
		this.title = title;
		this.artist = artist;
		this.date = date;
		this.cover = cover;
		this.preview = preview;
	}
	public Track()
	{}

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

	public LocalDate getDate()
	{
		return date;
	}

	public void setDate(LocalDate date)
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
