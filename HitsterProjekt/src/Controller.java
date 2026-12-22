import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

public class Controller
{
	private API api = new API();
	private GUIstartseite startseite;
	private GUIgame game;
	private DHL dhl;
	private String dateiname = "H:\\Spieler.txt";
	private String speicherort = "H:\\";
	private Track track;
	private User user;
	private ArrayList<User> listUser = new ArrayList<User>();
	
	public Controller()
	{
		startseite = new GUIstartseite(this);
	}
	
	public void startGame(User user)
	{
		this.user = user;
		game = new GUIgame(this, user);
		neuesSpiel(user);
		
	}
	
	public void userCheck()
	{
		User user = null;
		JOptionPane pane = new JOptionPane();
		if(startseite.getTfUsername().getText().isBlank() != true)
		{
			String name = startseite.getTfUsername().getText();
			boolean da = false;
			
			for (User u : listUser) //checkt, ob der user bereits existiert
			{
				if(u.getName().matches(name))
				{
					user = u;
					da = true;
				}
			}
			
			if(da != true)
			{
				user = new User(name);
				listUser.add(user);
				System.out.println(user.getName() + " " + user.getPunkte());
			}
			
			else
			{
				System.out.println("User existiert bereits.");
				System.out.println(user.getName());
			}
			startGame(user);
		}
		
		else
		{
			pane.showMessageDialog(pane, "Bitte geben Sie einen validen Nickname ein.");
		}
	}
	
	public void neuesSpiel(User user)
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
			user.setPunkte(user.getPunkte()+1);
			game.getLblPunkte().setText("Punktestand: " + user.getPunkte());
			pane.showMessageDialog(pane, "Richtig getippt! +1 Punkt");
			game.getBtnCheck().setEnabled(false);
		}
		else
		{
			pane.showMessageDialog(pane, "Leider falsch :(");
		}
	}
	
	public void lesen()
	{
		dhl = new DHLIO(dateiname);
		listUser = dhl.auslesen(dhl.getIn());
		System.out.println(listUser.toString());
	}
	
	public void speichern()
	{
		dhl = new DHLIO();
		dhl.schreibenDatei(dhl.schreiben(speicherort, "Spieler.txt"), listUser);
	}
	
}
