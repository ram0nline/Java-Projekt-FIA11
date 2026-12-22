import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;

public abstract class DHL
{
	protected ArrayList<User> listUser = new ArrayList<User>();
	protected BufferedReader in;
	protected BufferedWriter out;
	
	public abstract BufferedWriter schreiben(String speicherort, String dateiname);
	
	public ArrayList<User> auslesen(BufferedReader in)
	{
		try
		{
			String zeile = null;
			try
			{
				while((zeile = in.readLine()) != null)
				{
					String[] split = zeile.split(";");
					listUser.add(new User(split[0], Integer.valueOf(split[1])));
				}
			}
			
			catch(IOException e)
			{
				e.printStackTrace();
			}
			
			finally
			{
				in.close();
			}
		}
		
		catch(IOException e)
		{
			e.printStackTrace();
		}
		return listUser;
	}

	public BufferedReader getIn()
	{
		return in;
	}

	public BufferedWriter getOut()
	{
		return out;
	}

	public void schreibenDatei(BufferedWriter out, ArrayList<User> listUser)
	{
		try
		{
			for (User user : listUser) 
			{
				out.write(user.getName()+";"+user.getPunkte());
				out.newLine();
			}
			
		}
		
		catch(IOException e)
		{
			e.printStackTrace();
		}
		
		finally
		{
			try
			{
				out.close();
			}
			catch(IOException e)
			{
				e.printStackTrace();
			}
		}
	}
}
