import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;


public class WhacAMole {
    // La taille de la fenetre
    int boardWidth = 600;
    int boardHeight = 650; //50px for the text panel on top

    // JFrame c'est la fenetre
    JFrame frame = new JFrame("Mario: Whac A Mole");
    JLabel textLabel = new JLabel();
    JLabel highestScoreLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();

    JButton[] board = new JButton[9];
    ImageIcon moleIcon;
    ImageIcon plantIcon;

    JButton currMoleTile;
    JButton currPlantTile;

    Random random = new Random();
    Timer setMoleTimer;
    Timer setPlantTimer;
    int score = 0;
   

    int highestScore = 0;


    // Ca c'est un constructeur ou on va mettre les propriete de la fenetre
    WhacAMole(){
        //creation de la fenetre
        frame.setSize(boardWidth, boardHeight);
        //Ca met la fenetre au milieu de l'ecran,
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // definir le text pour score au milieu
        textLabel.setFont(new Font("Arial", Font.PLAIN, 50));
        textLabel.setHorizontalAlignment((JLabel.CENTER));
        textLabel.setText("Score: 0");
        // panel ajout du text score
        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);

        // add reset button to text panel on the right
        JButton resetBtn = new JButton("Reset");
        textPanel.add(resetBtn, BorderLayout.EAST);

        //add highest score text on the left
        highestScoreLabel.setFont(new Font("Arial", Font.PLAIN,20));
        highestScoreLabel.setHorizontalAlignment((JLabel.LEFT));
        highestScoreLabel.setText("Highest: " + highestScore);

        textPanel.add(highestScoreLabel, BorderLayout.WEST);



        frame.add(textPanel, BorderLayout.NORTH);
        
        boardPanel.setLayout(new GridLayout(3,3));
        frame.add(boardPanel);


        Image plantImg = new ImageIcon(getClass().getResource("./piranha.png")).getImage();
        plantIcon = new ImageIcon(plantImg.getScaledInstance(150, 150, java.awt.Image.SCALE_SMOOTH));
        Image moleImg = new ImageIcon(getClass().getResource("./monty.png")).getImage();
        moleIcon = new ImageIcon(moleImg.getScaledInstance(150, 150, java.awt.Image.SCALE_SMOOTH));
        

        for(int i = 0; i < 9; i++){
            JButton tile = new JButton();
            board[i] = tile;
            boardPanel.add(tile);
            tile.setFocusable(false);
            tile.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e){
                    JButton tile = (JButton) e.getSource();
                    if(tile == currMoleTile){
                        score +=10;
                        textLabel.setText("Score: " + Integer.toString(score));
                        // if(score >= hightScore){
                        //     hightScore = score;
                        // }
                    }else if (tile == currPlantTile) {
                        textLabel.setText("Game Over: " + Integer.toString(score));
                        setMoleTimer.stop();
                        setPlantTimer.stop();
                        if(score > highestScore) {
                            highestScore = score;
                            highestScoreLabel.setText("Highest: " + highestScore);
                        }
                        // desactiver toutes les cases!
                        for (int i = 0; i<9; i++){
                            board[i].setEnabled(false);
                        }
                    }
                }
            });
            
        }
        // 1000ms = 1s
        // Very second we're going to perfom an action
        setMoleTimer = new Timer(1000, new ActionListener(){
            public void actionPerformed(ActionEvent e){
                // there is already a jbutton assigned to the current mole tile
                if(currMoleTile != null){
                    //remove the image from the button, is not longer visible to the player
                    currMoleTile.setIcon(null);
                    currMoleTile = null;
                }
                int num = random.nextInt(9); //random number up to 9 --> 0-8
                JButton tile = board[num];

                //if tile is occupied by plant, skip tile for this turn
                if(currPlantTile == tile) return;

                currMoleTile = tile;
                currMoleTile.setIcon(moleIcon);
            }
        });
         setPlantTimer = new Timer(1500, new ActionListener(){
            public void actionPerformed(ActionEvent e){
                // there is already a jbutton assigned to the current mole tile
                if(currPlantTile != null){
                    //remove the image from the button, is not longer visible to the player
                    currPlantTile.setIcon(null);
                    currPlantTile = null;
                }
                int num = random.nextInt(9); //random number up to 9 --> 0-8
                JButton tile = board[num];

                 if(currMoleTile == tile) return;

                currPlantTile = tile;
                currPlantTile.setIcon(plantIcon);
            }
        });
        setMoleTimer.start();
        setPlantTimer.start();

        
        resetBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                score = 0;
                textLabel.setText("Score: " + Integer.toString(score));
                for (int i = 0; i<9; i++){
                    board[i].setEnabled(true);
                    board[i].setIcon(null); // enlève l’image
                }
                setMoleTimer.start();
                setPlantTimer.start();

                currMoleTile=null;
                currPlantTile=null;
            }
        });
        //On met a la fin pour etre sur que tous les composant sont charges d'abord
        frame.setVisible(true);


    }
}
