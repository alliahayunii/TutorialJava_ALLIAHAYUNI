
    import javax.swing.JButton;
    import javax.swing.JFrame;
    import javax.swing.JLabel;
    
    public class Tutorial2
    {
        public Tutorial2()
        {
            // CREATE THE MAIN WINDOW
            JFrame frame = new JFrame ("Swing Tutorial 2");
            
            //SET WINDOWS PROPERTIES
            frame.setSize(400,300);
            frame.setLayout(null);
            
            //CREATE LABEL
            JLabel label = new JLabel ("Welcome to Tutorial 2 !");
            label.setBounds(120,50,1500,30);
            
            //CREATE BUTTON
            JButton button = new JButton ("Click Me");
            button.setBounds(130,100,100,40);
            
            //ADD COMPONENT TO FRAME
            frame.add(label);
            frame.add(button);
            
            //MAKE THE WINDOW VISIBLE
            frame.setVisible(true);
            
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }
        
        public static void main (String[]args)
        {
            //RUN PROGRAM
            new Tutorial2();
        }
    }


