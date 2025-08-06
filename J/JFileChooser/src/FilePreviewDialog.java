import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.beans.*;

@SuppressWarnings("serial")
public class FilePreviewDialog extends JDialog implements ActionListener, PropertyChangeListener 
{
   public FilePreviewDialog(Frame f, String title) 
   {
	this(f, title, null);
   }

   public FilePreviewDialog(Frame f, String title, String dir) 
   {
	super(f, title, true);		// Modal dialog
	File dirFile = dir == null ? null : new File(dir);
	chooser = new JFileChooser(dirFile);
	chooser.setMultiSelectionEnabled(false);
		
	// Create a text area to preview the file
	textArea = new JTextArea(LINES, COLUMNS);
	textArea.setEditable(false);
	textArea.setFont(new Font("Dialog", Font.BOLD, 10));

	JPanel controlPanel = new JPanel();
	controlPanel.setLayout(new BorderLayout());
	controlPanel.add(chooser, "Center");
	JPanel commentPanel = new JPanel();
	commentPanel.setLayout(new BorderLayout());
	commentArea = new JLabel("Select a file...", SwingConstants.LEFT);
	commentPanel.add(new JSeparator(), "North");
	commentPanel.add(commentArea, "South");
	controlPanel.add(commentPanel, "South");
		
	JPanel textPanel = new JPanel();
	textPanel.setLayout(new BorderLayout());
	textPanel.add(new JScrollPane(textArea), "Center");
	textPanel.setBorder(BorderFactory.createTitledBorder(
			BorderFactory.createEtchedBorder(), 
			"Preview", TitledBorder.CENTER,
			TitledBorder.TOP));

	// Install the text previewer as the JFileChooser accessory
	chooser.setAccessory(textPanel);
	this.getContentPane().add(controlPanel, "Center");
		
	this.pack();

	this.addWindowListener(new WindowAdapter() 
	{
	   public void windowClosing(WindowEvent evt) 
	   {
		// Dismiss the dialog
		FilePreviewDialog.this.setVisible(false);
	   }
	});

	// Register to receive file selection events from the chooser
	chooser.addActionListener(this);

	// Register to receive property changes from the chooser
	chooser.addPropertyChangeListener(this);
   }

   // Get the name of the selected file, or null if none selected
   public String getFileName() 
   {
	return fileName;
   }


   // Handle file selected event from the JFileChooser
   public void actionPerformed(ActionEvent evt) 
   {
	File selectedFile = chooser.getSelectedFile();
	if (selectedFile == null) {
	   return;
	}

	fileName = selectedFile.getPath();

	// Dispose the dialog
	setVisible(false);
   }

   // Handle property changes from the JFileChooser
   public void propertyChange(PropertyChangeEvent evt) 
   {
	if (evt.getPropertyName().equals(JFileChooser.SELECTED_FILE_CHANGED_PROPERTY)) 
	{
	   File selectedFile = (File)evt.getNewValue();
			
	   // Single click on something
	   if (selectedFile.isFile() && selectedFile.canRead()) 
	   {
		// It's a file: show the preview
		previewFile(selectedFile);
		commentArea.setText("Double-click to select this file.");
	   } 
	   else 
	   {
		// Clear text area if not a readable file
			textArea.setText("");
			if (selectedFile.isFile() == false) 
			{
		  	 	commentArea.setText("Not a file.");
			} 
			else 
			{
		   		commentArea.setText("File is not readable.");
			}
	   }	
	}
   }
		
   protected void previewFile(File f) 
   {
	textArea.setText("");
	try 
	{
	   BufferedReader br = new BufferedReader(new FileReader(f));
	   for (int i = 0; i < LINES; i++) 
	   {
		String s = br.readLine();
		if (s == null) 
		{
			break;
		}
		textArea.append(s);
		textArea.append("\n");
	   }
	   br.close();
	} 
	catch (Throwable t) 
	{
	   textArea.setText("");
	   commentArea.setText("Failed to read file contents.");
	}
   }

   @SuppressWarnings("deprecation")
public static void main(String[] args) 
   {
	String dir = null;
	if (args.length > 0) 
	{
	   dir = args[0];
	}

	JFrame f = new JFrame();
	FilePreviewDialog d = new FilePreviewDialog(f, "File Preview", dir);
	d.show();
	d.dispose();
	System.out.println("Selected file is " + d.getFileName());
	System.exit(0);
   }

   protected JFileChooser chooser;
   protected JTextArea textArea;
   protected JLabel commentArea;
   protected String fileName = null;
   protected static final int LINES = 20;
   protected static final int COLUMNS = 40;	
}
