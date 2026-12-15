import java.time.LocalDate;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

public class Controller
{
	private API api = new API();
	private GUIstartseite startseite;
	private GUIgame game;
	private Track track;
	
	public Controller()
	{
		startseite = new GUIstartseite(this);
	}
	
	public void startGame()
	{
		game = new GUIgame(this);
		neuesSpiel();
		
	}
	public void neuesSpiel()
	{
		//wähle neuen random track aus
		track = api.sucheSong();
		System.out.println(track);
		game.getLblTitle().setText("Songtitel: " + track.getTitle());
		
	}
	
	public void testeAntwort(String guess)
	{
		String year = Integer.toString(track.getDate().getYear() / 10 * 10);
		JOptionPane pane = new JOptionPane();
		if(year.equals(guess))
		{
			pane.showMessageDialog(pane, "Richtig getippt!");
		}
		else
		{
			pane.showMessageDialog(pane, "Leider falsch :(");
		}
			
		
	}
	
}
