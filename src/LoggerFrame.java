/**
 * This class creates the frame for Logger.
 */
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JPanel;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
public class LoggerFrame extends JFrame{
	public LoggerFrame(){
		//label
		JLabel pathLabel = new JLabel();
		pathLabel.setText("Enter Path: ");
		//single line text field
		JTextField pathField = new JTextField();
		//two submit buttons
		JButton enterPath = new JButton("ENTER PATH");
		JButton submitChanges = new JButton("UPDATE LOG");
		//text-area box
		JTextArea contentspace = new JTextArea("Pick a file to edit its content.", 10, 5);
		
		JPanel pathComponents = new JPanel();
		pathComponents.add(pathLabel);
		pathComponents.add(pathField);
		pathComponents.add(enterPath);
		pathComponents.setLayout(new BoxLayout(pathComponents, BoxLayout.X_AXIS));
		
		JPanel comprehensive = new JPanel();
		comprehensive.add(pathComponents);
		comprehensive.add(contentspace);
		comprehensive.setLayout(new BoxLayout(comprehensive, BoxLayout.Y_AXIS));
		comprehensive.setBounds(100, 100, 500, 200);
		this.add(comprehensive);
		
		this.setSize(800,680); //sets size, width x height
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //the whole app closes when x (close button) is pressed.
		ImageIcon logo = new ImageIcon("../icon/loggerlogo96px.png"); //creating image object
		this.setIconImage(logo.getImage()); //setting logo
		this.getContentPane().setBackground(new Color(100,173,153)); //setting background color
		this.setVisible(true); //makes the app visible
		this.setTitle("Logger v2"); //sets title
	}
}
