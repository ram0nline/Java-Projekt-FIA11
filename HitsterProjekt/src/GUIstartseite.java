import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

//test
public class GUIstartseite extends JFrame
{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton bttnPlay;
	private Controller controller;
	private JTextField tfUsername;
	private JLabel lblUsername;
	private ArrayList<User> listUser = new ArrayList<User>();

	public GUIstartseite(Controller controller)
	{
		this.controller = controller;
		controller.lesen();
		initialize();
		setVisible(true);
	}

	private void initialize()
	{
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getBttnPlay());
		contentPane.add(getTfUsername());
		contentPane.add(getLblUsername());
	}

	private JButton getBttnPlay()
	{
		if (bttnPlay == null) {
			bttnPlay = new JButton("Spiel starten");
			bttnPlay.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent e)
				{
					controller.userCheck();
				}
			});
			bttnPlay.setBounds(137, 95, 136, 38);
		}
		return bttnPlay;
	}

	protected JTextField getTfUsername()
	{
		if (tfUsername == null) {
			tfUsername = new JTextField();
			tfUsername.setBounds(67, 230, 86, 20);
			tfUsername.setColumns(10);
		}
		return tfUsername;
	}

	private JLabel getLblUsername()
	{
		if (lblUsername == null) {
			lblUsername = new JLabel("Nickname:");
			lblUsername.setBounds(11, 233, 57, 14);
		}
		return lblUsername;
	}
}
