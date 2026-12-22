import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class GUIgame extends JFrame
{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblTitle;
	private JButton btnCheck;

	private Controller controller;
	private JComboBox cbDecade;
	private JButton btnNew;
	private User user;
	private JLabel lblPunkte;
	private JButton btnSpeichern;

	public GUIgame(Controller controller, User user)
	{
		this.user = user;
		this.controller = controller;
		initialize();
		setVisible(true);
		getLblPunkte().setText("Punktestand: " + user.getPunkte());
	}

	private void initialize()
	{
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 740, 286);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getLblTitle());
		contentPane.add(getBtnCheck());
		contentPane.add(getCbDecade());
		contentPane.add(getBtnNew());
		contentPane.add(getLblPunkte());
		contentPane.add(getBtnSpeichern());
	}

	protected JLabel getLblTitle()
	{
		if (lblTitle == null) {
			lblTitle = new JLabel("Track Title: ");
			lblTitle.setVerticalAlignment(SwingConstants.TOP);
			lblTitle.setFont(new Font("Tahoma", Font.PLAIN, 30));
			lblTitle.setBounds(10, 11, 703, 87);
		}
		return lblTitle;
	}

	protected JButton getBtnCheck()
	{
		if (btnCheck == null) {
			btnCheck = new JButton("Eingabe");
			btnCheck.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent e)
				{
					controller.testeAntwort(cbDecade.getSelectedItem().toString());
				}
			});
			btnCheck.setBounds(584, 175, 109, 23);
		}
		return btnCheck;
	}

	protected JComboBox getCbDecade()
	{
		if (cbDecade == null) {
			cbDecade = new JComboBox();
			cbDecade.setModel(new DefaultComboBoxModel(new String[] { "1910", "1920", "1930", "1940", "1950", "1960",
					"1970", "1980", "1990", "2000", "2010", "2020" }));
			cbDecade.setBounds(426, 141, 267, 23);
		}
		return cbDecade;
	}

	private JButton getBtnNew()
	{
		if (btnNew == null) {
			btnNew = new JButton("Neuer Song");
			btnNew.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent e)
				{
					controller.neuesSpiel(user);
					btnCheck.setEnabled(true);
				}
			});
			btnNew.setBounds(584, 209, 109, 23);
		}
		return btnNew;
	}

	protected JLabel getLblPunkte()
	{
		if (lblPunkte == null) {
			lblPunkte = new JLabel("Punktestand: ");
			lblPunkte.setBounds(10, 72, 109, 14);
		}
		return lblPunkte;
	}

	private JButton getBtnSpeichern()
	{
		if (btnSpeichern == null) {
			btnSpeichern = new JButton("Beenden & Speichern");
			btnSpeichern.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent e)
				{
					
					controller.speichern();
				}
			});
			btnSpeichern.setBounds(10, 209, 135, 23);
		}
		return btnSpeichern;
	}
}
