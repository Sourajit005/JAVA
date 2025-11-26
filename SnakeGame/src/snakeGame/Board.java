package snakeGame;

// 1. Corrected and cleaned up imports
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.Timer;
import javax.swing.JOptionPane;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Board extends JPanel implements ActionListener {
	private Image apple;
	private Image dot;
	private Image head;
	
	private final int ALL_DOTS = 900;
	private final int DOT_SIZE = 10;
	private final int RANDOM_POSITION = 29;
	
	private int apple_x;
	private int apple_y;
	
	private final int x[] = new int[ALL_DOTS];
	private final int y[] = new int[ALL_DOTS];
	
	private boolean leftDirection = false;
	private boolean rightDirection = true;
	private boolean upDirection = false;
	private boolean downDirection = false;
	
	private boolean inGame = true;
	private boolean scoreSaved = false;
	
	private int dots;
	private Timer timer;
	
	Board(){
		addKeyListener(new TAdapter());
		setBackground(Color.BLACK);
		setPreferredSize(new Dimension(300, 300));
		setFocusable(true);
		
		loadImages();
		initGame();
	}

	public void loadImages() {
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("snakegame/icons/apple.png"));
		apple = i1.getImage();
		ImageIcon i2 = new ImageIcon(ClassLoader.getSystemResource("snakegame/icons/dot.png"));
		dot = i2.getImage();
		ImageIcon i3 = new ImageIcon(ClassLoader.getSystemResource("snakegame/icons/head.png"));
		head = i3.getImage();
	}

	public void initGame() {
		dots = 3;
		scoreSaved = false;

		// Reset snake's position and direction
		for(int i=0; i < dots; i++) {
			y[i] = 50;
			x[i] = 50 - i*DOT_SIZE;
		}
        rightDirection = true;
        leftDirection = false;
        upDirection = false;
        downDirection = false;

		locateApple();
		
        // If timer doesn't exist, create it. Then, start it.
        if (timer == null) {
	        timer = new Timer(140, this);
        }
		timer.start();
	}

	public void locateApple() {
		int r = (int)(Math.random() * RANDOM_POSITION);
		apple_x = r * DOT_SIZE;
		r = (int)(Math.random() * RANDOM_POSITION);
		apple_y = r * DOT_SIZE;
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		draw(g);
	}

	public void draw(Graphics g) {
		if(inGame) {
			g.drawImage(apple, apple_x, apple_y, this);
			for(int i=0; i<dots; i++) {
				if(i==0) {
					g.drawImage(head, x[i], y[i], this);
				}else {
					g.drawImage(dot, x[i], y[i], this);
				}
			}
			Toolkit.getDefaultToolkit().sync();
		}else {
			gameOver(g);
		}
	}
    
	public void gameOver(Graphics g) {
	    // Display Game Over & Final Score
	    String msg = "Game Over";
	    Font largeFont = new Font("SAN_SERIF", Font.BOLD, 20);
	    FontMetrics largeMetrics = getFontMetrics(largeFont);
	    g.setColor(Color.WHITE);
	    g.setFont(largeFont);
	    g.drawString(msg, (300 - largeMetrics.stringWidth(msg)) / 2, 60);

	    String scoreMsg = "Your Score: " + (dots - 3);
	    Font smallFont = new Font("SAN_SERIF", Font.BOLD, 14);
	    FontMetrics smallMetrics = getFontMetrics(smallFont);
	    g.setFont(smallFont);
	    g.drawString(scoreMsg, (300 - smallMetrics.stringWidth(scoreMsg)) / 2, 90);

	    // Display High Scores
	    g.drawString("High Scores", (300 - smallMetrics.stringWidth("High Scores")) / 2, 120);
	    List<Score> highScores = loadHighScores();
	    int yPos = 140;
	    for (int i = 0; i < highScores.size() && i < 5; i++) {
	        Score score = highScores.get(i);
	        String scoreEntry = (i + 1) + ". " + score.getName() + " - " + score.getScore();
	        g.drawString(scoreEntry, (300 - smallMetrics.stringWidth(scoreEntry)) / 2, yPos);
	        yPos += 20;
	    }

	    // Display Restart Prompt
	    String restartMsg = "Press Enter to Restart";
	    g.drawString(restartMsg, (300 - smallMetrics.stringWidth(restartMsg)) / 2, 250);
	}
	
	private void showSaveScoreDialog() {
	    if (!scoreSaved) {
	        String name = JOptionPane.showInputDialog(this, "Enter your name to save score:", "Game Over", JOptionPane.PLAIN_MESSAGE);
	        if (name != null && !name.trim().isEmpty()) {
	            saveScore(name);
	        }
	        scoreSaved = true;
	    }
	}
	
    private void saveScore(String name) {
        int score = dots - 3;
        try (FileWriter fw = new FileWriter("highscores.txt", true);
             PrintWriter pw = new PrintWriter(fw)) {
            pw.println(name + "," + score);
        } catch (IOException e) {
            System.out.println("Error saving score: " + e.getMessage());
        }
    }

	public void move() {
		for(int i=dots; i>0; i--) {
			x[i] = x[i-1];
			y[i] = y[i-1];
		}
		
		if(leftDirection) { x[0] -= DOT_SIZE; }
		if(rightDirection) { x[0] += DOT_SIZE; }
		if(upDirection) { y[0] -= DOT_SIZE; }
		if(downDirection) { y[0] += DOT_SIZE; }
	}

	public void checkApple() {
		if((x[0] == apple_x) && (y[0] == apple_y)) {
			dots++;
			locateApple();
		}
	}
	
	private List<Score> loadHighScores() {
	    List<Score> scores = new ArrayList<>();
	    File file = new File("highscores.txt");

	    if (!file.exists()) {
	        return scores;
	    }

	    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
	        String line;
	        while ((line = reader.readLine()) != null) {
	            String[] parts = line.split(",");
	            if (parts.length == 2) {
	                try {
	                    String name = parts[0];
	                    int score = Integer.parseInt(parts[1].trim());
	                    scores.add(new Score(name, score));
	                } catch (NumberFormatException e) {
	                    System.err.println("Skipping malformed score line: " + line);
	                }
	            }
	        }
	    } catch (IOException e) {
	        System.err.println("Error loading high scores: " + e.getMessage());
	    }

	    Collections.sort(scores);
	    return scores;
	}
	
	public void checkCollision() {
	    for(int i = dots; i > 0; i--) {
	        if((i > 4) && (x[0] == x[i]) && (y[0] == y[i])) {
	            inGame = false;
	        }
	    }
	    if(y[0] >= 300 || y[0] < 0 || x[0] >= 300 || x[0] < 0) {
            inGame = false;
        }
	    
	    if(!inGame) {
	        timer.stop();
	        showSaveScoreDialog();
	    }
	}
	
	@Override
	public void actionPerformed(ActionEvent ae) {
		if(inGame) {
			checkApple();
			checkCollision();
			move();
		}
		repaint();
	}

	private class TAdapter extends KeyAdapter{
		@Override
		public void keyPressed(KeyEvent e) {
			int key = e.getKeyCode();
			
            if (inGame) {
                if(key == KeyEvent.VK_LEFT && !rightDirection) {
                    leftDirection = true;
                    upDirection = false;
                    downDirection = false;
                }
                if(key == KeyEvent.VK_RIGHT && !leftDirection) {
                    rightDirection = true;
                    upDirection = false;
                    downDirection = false;
                }
                if(key == KeyEvent.VK_UP && !downDirection) {
                    upDirection = true;
                    leftDirection = false;
                    rightDirection = false;
                }
                if(key == KeyEvent.VK_DOWN && !upDirection) {
                    downDirection = true;
                    leftDirection = false;
                    rightDirection = false;
                }
            } else {
                if (key == KeyEvent.VK_ENTER) {
                    inGame = true;
                    initGame();
                }
            }
		}
	}

	private static class Score implements Comparable<Score> {
	    private final String name;
	    private final int score;

	    public Score(String name, int score) {
	        this.name = name;
	        this.score = score;
	    }
	    public String getName() { return name; }
	    public int getScore() { return score; }

	    @Override
	    public int compareTo(Score other) {
	        return Integer.compare(other.score, this.score);
	    }
	}
}