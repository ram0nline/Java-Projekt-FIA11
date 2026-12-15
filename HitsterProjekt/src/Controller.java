
public class Controller
{
	private API api = new API();
	private GUIstartseite startseite;
	private GUIgame game;
	
	public Controller()
	{
		System.out.println(api.sucheSong());
		startseite = new GUIstartseite(this);
	}
	
	public void startGame()
	{
		game = new GUIgame(this);
	}
	
}
