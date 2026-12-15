
public class Controller
{
	private API api = new API();
	private  GUIstartseite startseite;
	
	public Controller()
	{
		System.out.println(api.sucheSong());
		startseite = new GUIstartseite(this);
	}
	
}
