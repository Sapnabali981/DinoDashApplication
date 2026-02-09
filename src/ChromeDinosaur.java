import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.Timer;

import java.util.ArrayList;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
public class ChromeDinosaur extends JPanel implements ActionListener,KeyListener{

//	 I want to draw images in Jpanel area.
	//here if we want to represent the graphical images in Jpanel then use Image class.
	
	Image dinosaurImg;
	Image dinosaurDeadImg;
	Image dinosaurJumpImg;
	Image cactusImg1;
	Image cactusImg2;
	Image cactusImg3;
	
	int boardWeight = 750;
	int boardHeight=250;
	class Block{
		
		int x;
		int y;
		int width;
		int height;
		Image img;
		public Block(int x, int y, int width, int height, Image img) {
			super();
			this.x = x;
			this.y = y;
			this.width = width;
			this.height = height;
			this.img = img;
		}
		
		//now let's mention the width and height as well x,y co-ordinates for dinosaur.
		
	
	}
	int dinosaurWeight=88;
	int dinosaurHeight=94;
	int dinosaurX=50;
	int dinosaurY=boardHeight-dinosaurHeight;
	//we want these images to get loaded inside JPanel once it's object is created that's why we are loading image inside the constructor itself
	
	//We need to set the width and height of JPanel object as well background color using constructor
	Block dinosaur;
	//Setting cactus attributes
	//well we have multiple cactus here with certain height and width x as well y position.
	int cactus1Width=34;
	int cactus2Width=69;
	int cactus3Width=102;
	
	int cactusHeight=70;
	int cactusX=700;
	int cactusY=boardHeight-cactusHeight;//this will place the cactus on to the ground 
	//well we have multiple cactus so here we will be making use of array in order to store them and access them more easily.
	ArrayList<Block> cactusArray;
	//well we know when the dinosaur is running at that point of time the cactus will get generated automatically right.
	//so we need to set the timer for the cactus.
	
	
	
	Timer gameloop;
	Timer placecactusTimer;
	int velocityX=-12;//cactus moving left speed.
	//setting game physics for vertical position where dinosaur can jump up and down
	int velocityY=0;//dinosaur jump speed. so here velocity is nothing but a change in position of dinosaur over time.
	//well know we want our character to jump when we press the space button so we need to enable the key inputs
	//so let's make use of another interface.key listener
	
	int gravity=1;//by setting gravity value the dinosaur will come downwards.
	boolean gameOver=false;
	int score=0;
	//this constructor of Jpanel will get invoked once we create the object of chromDinosaur class.
	public ChromeDinosaur() {
		setPreferredSize(new Dimension(boardWeight,boardHeight));
	    setBackground(Color.LIGHT_GRAY);
	    setFocusable(true);//this will make sure jpanel will listen to keyevents features.
	    //let's add the key listener
	    addKeyListener(this);//this refers to chrome dinosaur class.
	    
	    
	    //we are providing the location of all the images which are residing in img folder to java
	    //so that it load the image once jpanel object is created.
	    
	    dinosaurImg=new ImageIcon(getClass().getResource("./img/dino-run.gif")).getImage();
	    dinosaurDeadImg=new ImageIcon(getClass().getResource("./img/dino-dead.png")).getImage();
	    dinosaurJumpImg=new ImageIcon(getClass().getResource("./img/dino-jump.png")).getImage();
	    cactusImg1=new ImageIcon(getClass().getResource("./img/cactus1.png")).getImage();
	    cactusImg2=new ImageIcon(getClass().getResource("./img/cactus2.png")).getImage();
	    cactusImg3=new ImageIcon(getClass().getResource("./img/cactus3.png")).getImage();
	    
	    //dinosaur	
	    dinosaur=new Block(dinosaurX,dinosaurY,dinosaurWeight,dinosaurHeight,dinosaurImg);
	    //cactus
	    cactusArray=new ArrayList<Block>();
	    
	    
	    //so whenever we are creating the object for chromedinosaur means jpanel at that point of time dinosaur will also get created and placed at certain location.
	    gameloop=new Timer(1000/60,this);
	    gameloop.start();
	  //delay time, action listener would be two parameters which this constructor will accept.
		//and 1 every second the game loop should start so that's why we need to set action listener as well accordingly.
//this is referring to current chrome dinosaur class object.
//this class is just a jpanel so we need to make it appear this again again for that purpose let's add an interface. which ActionListener
//this means chrome dinosaur class will have ActionListener property.
	  //let's create timer for cactus
      //so I want to generate the new cactus after every 15millisecond
	    placecactusTimer=new Timer(1500,new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				placeCactus();
				
			}
	    	
	    });
	    placecactusTimer.start();
	}
	public void placeCactus() {
		
		if(gameOver) {
			return;
		}
		double placeCactusChance=Math.random();
		if(placeCactusChance>.90) {
			Block cactus=new Block(cactusX,cactusY,cactus3Width,cactusHeight,cactusImg1);
			cactusArray.add(cactus);
		}
		else if(placeCactusChance>.70) {
			Block cactus=new Block(cactusX,cactusY,cactus3Width,cactusHeight,cactusImg2);
			cactusArray.add(cactus);
		}
		else if(placeCactusChance>.50) {
			Block cactus=new Block(cactusX,cactusY,cactus3Width,cactusHeight,cactusImg1);
			cactusArray.add(cactus);
		}
		if(cactusArray.size()>10) {
			cactusArray.remove(0);
		}
	}
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		draw(g);
	}
	
	public void draw(Graphics g) {
		//here we can do all the drawing in the jpanel using this method.
		//since we want to draw dinosaur image in jpanel using the object dinosaur. this dinosaur object is having all the details about dinosaur such as width height x,y co-odinates.
		g.drawImage(dinosaur.img,dinosaur.x,dinosaur.y,dinosaur.width,dinosaur.height,null);
		
		//drawing cactus
		for(int i=0;i<cactusArray.size();i++) {
			Block cactus=cactusArray.get(i);
			g.drawImage(cactus.img,cactus.x,cactus.y,cactus.width,cactus.height,null);
		}
		//drawing score in screen
		g.setColor(Color.black);
		g.setFont(new Font("Courier",Font.PLAIN,32));
		if(gameOver) {
			g.drawString("Game Over : "+String.valueOf(score),10,35);
		}
		else {
			g.drawString(String.valueOf(score),10,35);
		}
	}
	
	boolean collision(Block a,Block b) {
		return  a.x < b.x+ b.width &&
				a.x + a.width > b.x &&
				a.y < b.y + b.height &&
				a.y + a.height > b.y;
		
	}
	public void move() {
		velocityY+=gravity;
		dinosaur.y=dinosaur.y+velocityY;
		if(dinosaur.y>dinosaurY) {
			dinosaur.y=dinosaurY;
			velocityY=0;
			dinosaur.img=dinosaurImg;
		}
		
		//cactus
		for(int i=0;i<cactusArray.size();i++) {
			Block cactus=cactusArray.get(i);
			cactus.x+=velocityX;
			
			//collision is happening between cactus and dinosaur then only game gets over.
			if(collision(dinosaur,cactus)) {
				gameOver=true;
				dinosaur.img=dinosaurDeadImg;
			}
		}
		
		//score value updating for every frame.
		score++;
		
	}
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
        move();
		repaint();
		//this method is getting called for 60 times per second by gameloop timer.
		//means we are just refreshing screen 60 times so we need to draw the screen again and again.
		//so there is a inbuilt function inside the jpanel called repaint function
		//this repaint function will call paintComponent function
		//and this paintComponent function will call draw function using which we will draw the screen for 60 times per second using game loop.
		//so know let's start the timer. in order to start the game loop.
		//basically now screen is updating 60 times per second.
		
		if(gameOver) {
			placecactusTimer.stop();
			gameloop.stop();
		}
	
	}
	
	//creating a new function which will handle all the object's moments

	@Override
	public void keyPressed(KeyEvent e) {
		
		//when ever we press the key this method is triggerred means when an user press the space bar key then dinosaur will jump
		//so let's process the keyevent
		if(e.getKeyCode()==KeyEvent.VK_SPACE) {
			//System.out.println("dinosaur is jumping...");
			//we need to register these keywevents so that jpanel can listen and enable the keyevents features .
			if(dinosaur.y==dinosaurY)
				//we can only jump if the dinosaur is touching the ground.
				{
				velocityY=-17;
				dinosaur.img=dinosaurJumpImg;
				
				}//we have updated the velocity value to -17 means dinosaur will jump accordingly to velocity Y value
			
			if(gameOver) {
				//if the game is over then I want to reset the game again by clicking on space button again
				
				dinosaur.y=dinosaurY;
				dinosaur.img=dinosaurImg;
				velocityY=0;
				cactusArray.clear();
				score=0;
				gameOver=false;
				gameloop.start();
				placecactusTimer.start();
				
			}
				}
		
		
		}
		
	


	@Override
	public void keyTyped(KeyEvent e) {
		
		//we are not going to use this method. in our project
	}

	
	@Override
	public void keyReleased(KeyEvent e) {
		
		//when ever we release the key this method is triggerred so we won't be making use of this method in our project.
	}
	
	//know let's create the another module of dino dash which is game loop.
	//means game is looped in repeating cycle that keeps updating the game by redrawing the screen again and again.
//so here we will be drawing 60 frames of games in 1 second. that's how we will be creating the game loop.
	
}
