import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

/**
 *
 * @author maxim
 */
public class Game extends JFrame{
    private static Game game_game;
    private static long last_frame_time;
    private static Image field;
    private static Image lightning;
    private static Image success;
    private static float drop_left = 200;
    private static float drop_top = -100;
    private static float drop_v = 200;
    private static int score = 0;
    
    public static void main(String[] args) throws IOException{
        // TODO code application logic here
        field = ImageIO.read(Game.class.getResource("/game/field.png"));
        lightning = ImageIO.read(Game.class.getResource("/game/lightning.png"));
        success = ImageIO.read(Game.class.getResource("/game/success.png"));
        
        game_game = new Game();
        game_game.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        game_game.setLocation(200, 50);
        game_game.setSize(900, 600);
        game_game.setResizable(false);
        last_frame_time = System.nanoTime();
        GameField game_field = new GameField();
        game_field.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                float drop_right = drop_left + 200;
                float drop_bottom = drop_top + 200;
                boolean is_drop = x>= drop_left && x <= drop_right && y >= drop_top && y <= drop_bottom;
                
                if (is_drop){
                    drop_top = -100;
                    drop_left = (int) (Math.random() * (game_field.getWidth() - 200));
                    drop_v = drop_v + 10;
                    score++;
                    game_game.setTitle("Score: " + score);
                }
            }
        });
        game_game.add(game_field);
        game_game.setVisible(true);
    }
    public static void onRepaint(Graphics g){
        long current_time = System.nanoTime();
        float delt_time = (current_time - last_frame_time) * 0.000000001f;
        last_frame_time = current_time;
        drop_top = drop_top + drop_v * delt_time;
        g.drawImage(field, 0, 0, 900, 600, null);
        g.drawImage(lightning, (int) drop_left, (int) drop_top, 150, 200, null);
        if (drop_top > game_game.getHeight()) g.drawImage(success, 300, 300, 200, 100, null);
    }
    public static class GameField extends JPanel{
        @Override
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            onRepaint(g);
            repaint();
        }
    }
}
