import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
//test
public class GUIstartseite extends JFrame
{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton bttnPlay;
	private Controller controller;
	private JButton btnNewButton;

	public GUIstartseite(Controller controller)
	{
		this.controller = controller;
		initialize();
		setVisible(true);
	}
	private void initialize() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getBttnPlay());
		contentPane.add(getBtnNewButton());
	}
	private JButton getBttnPlay() {
		if (bttnPlay == null) {
			bttnPlay = new JButton("Spiel starten");
			bttnPlay.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					controller.startGame();
				}
			});
			bttnPlay.setBounds(137, 95, 136, 38);
		}
		return bttnPlay;
	}
	private JButton getBtnNewButton() {
		if (btnNewButton == null) {
			btnNewButton = new JButton("test Gui");
			btnNewButton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					
				}
			});
			btnNewButton.setBounds(150, 185, 89, 23);
		}
		return btnNewButton;
	}
}
