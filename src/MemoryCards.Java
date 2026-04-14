import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class MemoryCards {

    class Card {
         String cardName;
         ImageIcon cardImageIcon;

        Card (String cName,ImageIcon cImage) {
            cardName = cName;
            cardImageIcon = cImage;
        }

        public String toString() {
            return cardName;
        }
    }

    String[] cardList = {   //track cardNames
        "1",
        "2",
        "3",
        "4",
        "5",
        "6",
        "7",
        "8",
        "9",
        "10",
        "11", // backcard
    };

    int rows =5;
    int columns =4;
    int cardWidth =90;
    int cardHeight =128;

    ArrayList <Card> cardSet; //create a deck of cards with cardNames and cardImageIcons
    ImageIcon cardBackImageIcon;

    void setupCards(){
        cardSet = new ArrayList<Card>();
        for (String cardName : cardList) { 
            //load each card Image
            Image cardImg = new ImageIcon(getClass().getResource("assests/img/"+cardName+".jpg")).getImage(); // load
            ImageIcon cardImageIcon = new ImageIcon (cardImg.getScaledInstance(cardWidth,cardHeight,java.awt.Image.SCALE_SMOOTH)); // scale
            
            //create card object and add to cardSet
            Card card = new Card(cardName,cardImageIcon);
            cardSet.add(card);
           
        }
        cardSet.addAll(cardSet);

        //load the back card Image
           Image cardBackImg = new ImageIcon(getClass().getResource("assests/img/back.jpg")).getImage();
           cardBackImageIcon = new ImageIcon (cardBackImg.getScaledInstance(cardWidth,cardHeight,java.awt.Image.SCALE_SMOOTH));
         
    }

    void shuffleCards(){
        System.out.println(cardSet);
        //shuffle
         for (int i=0 ; i< cardSet.size(); i++) {
            int j = (int) (Math.random()*cardSet.size()); //get random index
            //swap
            Card temp = cardSet.get(1);
            cardSet.set(i,cardSet.get(j));
            cardSet.set(j,temp);
        }
        System.out.println(cardSet);
    }

    int boardWidth = columns * cardWidth; //4*90 =360 px
    int boardHeight = rows * cardHeight; //5*128 =640 px
    
    JFrame frame = new JFrame("AAA MemoryCards");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();
    JPanel restartGamePanel = new JPanel();
    JButton restartButton = new JButton();


    int errorCount =0;
    ArrayList <JButton> board;



    MemoryCards() {
        System.out.println("Memory Cards Game");
        setupCards();
        shuffleCards();

       
        frame.setLayout(new BorderLayout());
        frame.setSize(boardWidth,boardHeight);
        frame.setLocationRelativeTo(null);  //place the window at the center of our screen
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textLabel.setFont(new Font("",Font.PLAIN,20));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Errors: "+Integer.toString(errorCount));

        textPanel.setPreferredSize(new Dimension(boardWidth,30));
        textPanel.add(textLabel);
        frame.add(textPanel,BorderLayout.NORTH);
       // card game board
        board =new ArrayList <JButton> ();  //to keeping track of all the buttons
        boardPanel.setLayout(new GridLayout(rows,columns));
        
        for(int i=0;i<cardSet.size();i++){
            JButton tile = new JButton();
            tile.setPreferredSize(new Dimension(cardWidth,cardHeight));
            tile.setOpaque(true);
            tile.setIcon(cardSet.get(i).cardImageIcon);
            tile.setFocusable(false);
            board.add(tile);
            boardPanel.add(tile);

        }
        frame.add(boardPanel);
        
        //restart game button
        restartButton.setFont(new Font("",Font.PLAIN,16));
        restartButton.setText("Replay");
        restartButton.setPreferredSize (new Dimension (boardWidth,30));
        restartButton.setFocusable(false);
        restartGamePanel.add(restartButton);
        frame.add(restartGamePanel,BorderLayout.SOUTH);


        frame.pack(); // recalculate the width and height of the window after add all the componenets
        frame.setVisible(true);
    }




}
