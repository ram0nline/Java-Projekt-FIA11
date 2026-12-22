import java.awt.EventQueue;
import java.io.*;
import java.net.URI;
import javax.swing.*;
import javax.swing.border.EmptyBorder;



//test
public class GUItest extends JFrame
{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;


	public static void main(String[] args)
	{
		EventQueue.invokeLater(new Runnable()
		{
			public void run()
			{
				APItest.sucheSong();
			}
		});
	}
 GUItest()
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
	private void alterCode()
	{
		try {
			GUItest frame = new GUItest();
			frame.setVisible(true);
			URI fileURL = new URI("https://cdnt-preview.dzcdn.net/api/1/1/6/a/2/0/6a2c0a5670afe821e08fc5154909534a.mp3?hdnea=exp=1797928395~acl=/api/1/1/6/a/2/0/6a2c0a5670afe821e08fc5154909534a.mp3*~data=user_id=0,application_id=42~hmac=8211b0da6c8306820c29846944254fcb34094facf55061c1d2fe3c450b0a47b2");
	        String saveDir = "H://test.mp3";
			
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

}

