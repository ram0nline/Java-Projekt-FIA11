import java.util.Objects;

public class User
{
	private String name;
	private int punkte = 0;
	
	//Konstruktor
	public User(String name)
	{
		super();
		this.name = name;
	}
	
	public User(String name, int punkte)
	{
		super();
		this.name = name;
		this.punkte = punkte;
	}

	//getter und setter
	public String getName()
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	public int getPunkte()
	{
		return punkte;
	}

	public void setPunkte(int punkte)
	{
		this.punkte = punkte;
	}

	//Methoden
	@Override
	public String toString()
	{
		return "User: " + name + " Punkte: "+ punkte + "\n";
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(name);
	}

	@Override
	public boolean equals(Object obj)
	{
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		User other = (User) obj;
		return Objects.equals(name, other.name);
	}
}
