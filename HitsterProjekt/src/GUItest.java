import java.awt.EventQueue;
import javax.sound.sampled.*;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import java.lang.Object;
import java.net.URI;
import java.net.URL;
import java.awt.Component;
import java.awt.Container;
import javax.swing.JComponent;



public class GUItest extends JFrame
{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args)
	{
		EventQueue.invokeLater(new Runnable()
		{
			public void run()
			{
				try {
						GUItest frame = new GUItest();
						frame.setVisible(true);
						URL url = new URI("http://translate.google.com/translate_tts?ie=UTF-8&tl=ja&q="+"block").toURL();
					    Clip clip = AudioSystem.getClip();
	
					    AudioInputStream ais = AudioSystem.getAudioInputStream( url );
					    clip.open(ais);
					    clip.loop(Clip.LOOP_CONTINUOUSLY);
					    SwingUtilities.invokeLater(new Runnable() {
					    public void run() 
					    {      
					          JOptionPane.showMessageDialog(null, "Close to exit!");
					    }
					    });
					
				    }
				    catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public GUItest()
	{
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		
	}

}
