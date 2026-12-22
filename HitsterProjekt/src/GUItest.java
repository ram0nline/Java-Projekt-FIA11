import java.awt.EventQueue;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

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
import javax.swing.JSlider;
import javax.swing.JScrollBar;
import javax.swing.JProgressBar;


//test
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
						URI fileURL = new URI("https://www.deezer.com/track/3135556/%22");
				        String saveDir = "H://meow.mp3";
						
					    try (BufferedInputStream in = new BufferedInputStream(fileURL.toURL().openStream());
					    FileOutputStream fileOutputStream = new FileOutputStream(saveDir)) {
					          byte dataBuffer[] = new byte[1024];
					          int bytesRead;
					          while ((bytesRead = in.read(dataBuffer, 0, 1024)) != -1)
					          {
					        	  fileOutputStream.write(dataBuffer, 0, bytesRead);
					          }
					          System.out.println("Downloaded file to: " + saveDir);
					        } 
					    catch (IOException e) 
					    {
					        e.printStackTrace();
					    }
					    finally
					    {
					    	
					    }
					    
				}
				
				catch(Exception e)
				{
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
		
		
		initialize();
	}
	private void initialize() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
	}
}
