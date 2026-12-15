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

public class GUIgame extends JFrame
{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblTitle;
	private JRadioButton rb1910;
	private JRadioButton rb1920;
	private JRadioButton rb1940;
	private JRadioButton rb1950;
	private JRadioButton rb1970;
	private JRadioButton rb1980;
	private JRadioButton rb1930;
	private JRadioButton rb1960;
	private JRadioButton rb1990;
	private JButton btnCheck;
	private JPanel panel;
	private JRadioButton rb2000;
	private JRadioButton rb2010;
	
	private Controller controller;
	private JRadioButton rb2020;

	public GUIgame(Controller controller)
	{
		this.controller = controller;
		initialize();
		setVisible(true);
	}
	private void initialize() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 739, 458);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getLblTitle());
		contentPane.add(getBtnCheck());
		contentPane.add(getPanel());
	}
	private JLabel getLblTitle() {
		if (lblTitle == null) {
			lblTitle = new JLabel("Track Title: ");
			lblTitle.setVerticalAlignment(SwingConstants.TOP);
			lblTitle.setFont(new Font("Tahoma", Font.PLAIN, 30));
			lblTitle.setBounds(10, 11, 703, 87);
		}
		return lblTitle;
	}
	private JRadioButton getRb1910() {
		if (rb1910 == null) {
			rb1910 = new JRadioButton("1910er");
			rb1910.setBounds(6, 7, 70, 23);
		}
		return rb1910;
	}
	private JRadioButton getRb1920() {
		if (rb1920 == null) {
			rb1920 = new JRadioButton("1920er");
			rb1920.setBounds(6, 33, 70, 23);
		}
		return rb1920;
	}
	private JRadioButton getRb1940() {
		if (rb1940 == null) {
			rb1940 = new JRadioButton("1940er");
			rb1940.setBounds(6, 85, 70, 23);
		}
		return rb1940;
	}
	private JRadioButton getRb1950() {
		if (rb1950 == null) {
			rb1950 = new JRadioButton("1950er");
			rb1950.setBounds(6, 111, 70, 23);
		}
		return rb1950;
	}
	private JRadioButton getRb1970() {
		if (rb1970 == null) {
			rb1970 = new JRadioButton("1970er");
			rb1970.setBounds(78, 7, 70, 23);
		}
		return rb1970;
	}
	private JRadioButton getRb1980() {
		if (rb1980 == null) {
			rb1980 = new JRadioButton("1980er");
			rb1980.setBounds(78, 33, 70, 23);
		}
		return rb1980;
	}
	private JRadioButton getRb1930() {
		if (rb1930 == null) {
			rb1930 = new JRadioButton("1930er");
			rb1930.setBounds(6, 59, 70, 23);
		}
		return rb1930;
	}
	private JRadioButton getRb1960() {
		if (rb1960 == null) {
			rb1960 = new JRadioButton("1960er");
			rb1960.setBounds(6, 137, 70, 23);
		}
		return rb1960;
	}
	private JRadioButton getRb1990() {
		if (rb1990 == null) {
			rb1990 = new JRadioButton("1990er");
			rb1990.setBounds(78, 59, 70, 23);
		}
		return rb1990;
	}
	private JButton getBtnCheck() {
		if (btnCheck == null) {
			btnCheck = new JButton("Eingabe");
			btnCheck.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
				}
			});
			btnCheck.setBounds(584, 284, 109, 23);
		}
		return btnCheck;
	}
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.setBounds(558, 109, 155, 164);
			panel.setLayout(null);
			panel.add(getRb1910());
			panel.add(getRb1920());
			panel.add(getRb1930());
			panel.add(getRb1940());
			panel.add(getRb1950());
			panel.add(getRb1960());
			panel.add(getRb1970());
			panel.add(getRb1980());
			panel.add(getRb1990());
			panel.add(getRb2000());
			panel.add(getRb2010());
			panel.add(getRb2020());
		}
		return panel;
	}
	private JRadioButton getRb2000() {
		if (rb2000 == null) {
			rb2000 = new JRadioButton("2000er");
			rb2000.setBounds(78, 85, 70, 23);
		}
		return rb2000;
	}
	private JRadioButton getRb2010() {
		if (rb2010 == null) {
			rb2010 = new JRadioButton("2010er");
			rb2010.setBounds(78, 111, 70, 23);
		}
		return rb2010;
	}
	private JRadioButton getRb2020() {
		if (rb2020 == null) {
			rb2020 = new JRadioButton("2020er");
			rb2020.setBounds(78, 137, 70, 23);
		}
		return rb2020;
	}
}
