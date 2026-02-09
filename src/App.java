import javax.swing.JFrame;

public class App {

	public static void main(String[] args) {
		
		int boardWeight = 750;
		int boardHeight=250;
		
		//Creating Window using Jframe
		
		JFrame frame=new JFrame("Dino Dash");
		//frame.setVisible(true);
		frame.setSize(boardWeight, boardHeight);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		//Creating a drawing area using JPanel inside the jframe window where we can place component 
		
		ChromeDinosaur chromeDinosaur=new ChromeDinosaur();
		frame.add(chromeDinosaur);//here I'm adding Jpanel object into jframe Window.
		frame.pack();//packing JframeWindow
		chromeDinosaur.requestFocus();
		frame.setVisible(true);//setting visiblity
	}
}
