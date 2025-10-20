import javax.swing.*;

public class CinemaNestApp {
    public static void main(String[] args) {

        //vars
        int age;
        int numberTickets = 0;
        int isWeekday;
        double totalPrice;
        String input;

        //object
        CinemaNest cn = new CinemaNest();
        String optionAge[] = {"Under 18", "Over 18"};
        String optionWeekday[] = {"Weekday", "Weekend"};
        String asciiArt = "<html>"+"Cinema App"+"<pre>" +
                        "by NCI Students      \n" + //
                        "                          ___________I____________\n" + //
                        "                         ()_____________________ ()\n"+ //
                        "                       _.-||                    ||\n" + //
                        "                   _.-'   ||        THE         ||\n" + //
                        "  ______       _.-'       ||                    ||\n" + //
                        " |      |_ _.-'           ||    BEST OPTION     ||\n" + //
                        " |      |_|_              ||                    ||\n" + //
                        " |______|   `-._          ||        FOR         ||\n" + //
                        "    /\\          `-._      ||                    ||\n" + //
                        "   /  \\             `-._  || YOUR ENTERTEINMENT ||\n" + //
                        "  /    \\                `-||____________________||\n" + //
                        " /      \\                 ------------------------\n"+ //
                        "/________\\___________________/________________\\______" +
                        "</pre></html>";
        //input
        JOptionPane.showMessageDialog(null,
            asciiArt,
            "Titulo",
            JOptionPane.PLAIN_MESSAGE);

        age = JOptionPane.showOptionDialog(null,
            "Are you UNDER or OVER 18?",
            "No title",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null, optionAge, optionAge[0]);

        isWeekday = JOptionPane.showOptionDialog(null,
            "Do you prefer Weekday or Weekend?",
            null,
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            optionWeekday, optionWeekday[0]);

    while (numberTickets == 0) {
            input = JOptionPane.showInputDialog(null,
            "How many tickets do you want?");
            if (input == null){
                input = JOptionPane.showInputDialog(null,
            "How many tickets do you want?");
            }else if(input.matches("\\d+")){
                numberTickets = Integer.parseInt(input);
            }else{
                JOptionPane.showMessageDialog(null,
            "Please enter a number!");
            }
        }
        
        //set
        cn.setAge(age);
        cn.setIsWeekday(isWeekday);
        cn.setNumberTickets(numberTickets);

        //compute
        cn.calculateTotalPrice();

        //get
        totalPrice = cn.getTotalPrice();

        //output
        JOptionPane.showMessageDialog(null, "Your total is: " + totalPrice);

    }
    
}
