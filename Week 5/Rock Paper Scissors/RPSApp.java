import java.util.Random;

import javax.swing.JOptionPane;

public class RPSApp {
    public static void main(String[] args) {
        //vars
        int user;
        int computer;
        String result;
        int playAgain = 0;

        //object
        Random rn = new Random();
        RPS rps = new RPS();
        String userOption[] = {"Rock", "Paper", "Scissor"};

        while (playAgain == 0) {
            //input
            user = JOptionPane.showOptionDialog(null, 
            "Pick yours", 
            "Users pick", 
            JOptionPane.DEFAULT_OPTION, 
            JOptionPane.INFORMATION_MESSAGE, 
            null, 
            userOption, 
            userOption[0]);

            computer = rn.nextInt(4);

            //set
            rps.setUser(user);
            rps.setComputer(computer);

            //compute
            rps.computeResult();

            //get
            result = rps.getResult();

            //output
            String playAgainOption[] = {"YES", "NO"};
            playAgain = JOptionPane.showOptionDialog(null, 
            result + "\n" +"Do you want to play again?", 
            "Result", 
            JOptionPane.DEFAULT_OPTION, 
            JOptionPane.INFORMATION_MESSAGE, 
            null, 
            playAgainOption, 
            playAgainOption[0]);
        }
        }
            
}
