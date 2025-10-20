import java.util.Scanner;

public class ClickStoryApp {
    public static void main(String[] args) {
    //vars
    int door1 = -1;
    int door1Answer;
    int door2 = -1;
    int door2Answer;
    int door3 = -1;
    int door3Answer;
    String resultString;

    //object
    ClickStory c = new ClickStory();
    Scanner scan = new Scanner(System.in);

    //Story Telling Door1
    System.out.println("Welcome to Click Story\n"+
                       "Your nostalgic game.\n"+
                       "You are about to START!!!\n"+
                       "\n");
    System.out.println("        __________\n" + //
                "       |  __  __  |\n" + //
                "       | |  ||  | |\n" + //
                "       | |  ||  | |\n" + //
                "       | |__||__| |\n" + //
                "       |  __  __()|\n" + //
                "       | |  ||  | |\n" + //
                "       | |  ||  | |\n" + //
                "       | |  ||  | |\n" + //
                "       | |  ||  | |\n" + //
                "       | |__||__| |\n" + //
                "       |__________|");
     System.out.println("");           
    System.out.println("You are in front of a door.\n"+
                       "You can see something beside it.\n");
    System.out.println(" ________________\n" + //
                       "|  _____________  |\n" + //
                       "| |What is the  | |\n" + //
                       "| |Atomic Number| |\n" + //
                       "| |of Oxygen?   | |\n" + //
                       "| |_____________| |\n" + //
                       "|  ___ ___ ___    |\n" + //
                       "| | 7 | 8 | 9 |   |\n" + //
                       "| |___|___|___|   |\n" + //
                       "| | 4 | 5 | 6 |   |\n" + //
                       "| |___|___|___|   |\n" + //
                       "| | 1 | 2 | 3 |   |\n" + //
                       "| |___|___|___|   |\n" + //
                       "| |   | 0 |   |   |\n" + //
                       "| |___|___|___|   |\n" + //
                       "|_________________|");

    //input Door1
   System.out.print("What is your answer: ");
    while (!scan.hasNextInt()) { 
        System.out.println("Invalid input. Please enter a number only.");
        System.out.print("What is your answer: ");
        scan.next();
        }
    door1Answer = scan.nextInt();
        if (door1Answer == 8) {
            door1 = 1;   
        }else{
            door1 = 0;
        }

    //Story Telling Door2
    System.out.println("You made to the door 2.\n"+
                       "\n");
    System.out.println("        __________\n" + //
                "       |  __  __  |\n" + //
                "       | |  ||  | |\n" + //
                "       | |  ||  | |\n" + //
                "       | |__||__| |\n" + //
                "       |  __  __()|\n" + //
                "       | |  ||  | |\n" + //
                "       | |  ||  | |\n" + //
                "       | |  ||  | |\n" + //
                "       | |  ||  | |\n" + //
                "       | |__||__| |\n" + //
                "       |__________|");
     System.out.println("");           
    System.out.println("Let's see if you can get this one!\n");
    System.out.println(" ________________\n" + //
                       "|  _____________  |\n" + //
                       "| |What is the  | |\n" + //
                       "| |Atomic Number| |\n" + //
                       "| |of Bromine?  | |\n" + //
                       "| |_____________| |\n" + //
                       "|  ___ ___ ___    |\n" + //
                       "| | 7 | 8 | 9 |   |\n" + //
                       "| |___|___|___|   |\n" + //
                       "| | 4 | 5 | 6 |   |\n" + //
                       "| |___|___|___|   |\n" + //
                       "| | 1 | 2 | 3 |   |\n" + //
                       "| |___|___|___|   |\n" + //
                       "| |   | 0 |   |   |\n" + //
                       "| |___|___|___|   |\n" + //
                       "|_________________|");

    //input Door2
   System.out.print("What is your answer: ");
    while (!scan.hasNextInt()) { 
        System.out.println("Invalid input. Please enter a number only.");
        System.out.print("What is your answer: ");
        scan.next();
        }
    door2Answer = scan.nextInt();
        if(door2Answer == 35){
            door2 = 1;
        }else{
            door2 = 0;
        }

        //Story Telling Door3
    System.out.println("You made to the door 3.\n"+
                       "\n");
    System.out.println("        __________\n" + //
                "       |  __  __  |\n" + //
                "       | |  ||  | |\n" + //
                "       | |  ||  | |\n" + //
                "       | |__||__| |\n" + //
                "       |  __  __()|\n" + //
                "       | |  ||  | |\n" + //
                "       | |  ||  | |\n" + //
                "       | |  ||  | |\n" + //
                "       | |  ||  | |\n" + //
                "       | |__||__| |\n" + //
                "       |__________|");
     System.out.println("");           
    System.out.println("Let's see if you can get this one!\n");
    System.out.println(" ________________\n" + //
                       "|  _____________  |\n" + //
                       "| |What is the  | |\n" + //
                       "| |Atomic Number| |\n" + //
                       "| |of Silver ?  | |\n" + //
                       "| |_____________| |\n" + //
                       "|  ___ ___ ___    |\n" + //
                       "| | 7 | 8 | 9 |   |\n" + //
                       "| |___|___|___|   |\n" + //
                       "| | 4 | 5 | 6 |   |\n" + //
                       "| |___|___|___|   |\n" + //
                       "| | 1 | 2 | 3 |   |\n" + //
                       "| |___|___|___|   |\n" + //
                       "| |   | 0 |   |   |\n" + //
                       "| |___|___|___|   |\n" + //
                       "|_________________|");

    //input Door3
   System.out.print("What is your answer: ");
    while (!scan.hasNextInt()) { 
        System.out.println("Invalid input. Please enter a number only.");
        System.out.print("What is your answer: ");
        scan.next();
        }
    door3Answer = scan.nextInt();
        if(door3Answer == 47){
            door3 = 1;
        }else{
            door3 = 0;
        }
    scan.close();
    //set
    c.setDoor1(door1);
    c.setDoor2(door2);
    c.setDoor3(door3);

    //compute
    c.computeResultDoors();
    c.computeResultString();

    //get
    resultString = c.getResulString();
    
    //output
    System.out.println("As soon as you type the last one...\n");
        if(door1+door2+door3 == 3){
            System.out.println(resultString+"\n");
            System.out.println("*******************************************************************************\n" + //
                                "          |                   |                  |                     |\n" + //
                                " _________|________________.=\"\"_;=.______________|_____________________|_______\n" + //
                                "|                   |  ,-\"_,=\"\"     `\"=.|                  |\n" + //
                                "|___________________|__\"=._o`\"-._        `\"=.______________|___________________\n" + //
                                "          |                `\"=._o`\"=._      _`\"=._                     |\n" + //
                                " _________|_____________________:=._o \"=._.\"_.-=\"'\"=.__________________|_______\n" + //
                                "|                   |    __.--\" , ; `\"=._o.\" ,-\"\"\"-._ \".   |\n" + //
                                "|___________________|_._\"  ,. .` ` `` ,  `\"-._\"-._   \". '__|___________________\n" + //
                                "          |           |o`\"=._` , \"` `; .\". ,  \"-._\"-._; ;              |\n" + //
                                " _________|___________| ;`-.o`\"=._; .\" ` '`.\"\\` . \"-._ /_______________|_______\n" + //
                                "|                   | |o;    `\"-.o`\"=._``  '` \" ,__.--o;   |\n" + //
                                "|___________________|_| ;     (#) `-.o `\"=.`_.--\"_o.-; ;___|___________________\n" + //
                                "____/______/______/___|o;._    \"      `\".o|o_.--\"    ;o;____/______/______/____\n" + //
                                "/______/______/______/_\"=._o--._        ; | ;        ; ;/______/______/______/_\n" + //
                                "____/______/______/______/__\"=._o--._   ;o|o;     _._;o;____/______/______/____\n" + //
                                "/______/______/______/______/____\"=._o._; | ;_.--\"o.--\"_/______/______/______/_\n" + //
                                "____/______/______/______/______/_____\"=.o|o_.--\"\"___/______/______/______/____\n" + //
                                "********************************************************************************");
                                System.out.println(resultString+"\n");
        }else{
            System.out.println(resultString+"\n");
            System.out.println("********************************************************************************");
            System.out.println("               ...\n" + //
                                "             ;::::;\n" + //
                                "           ;::::; :;\n" + //
                                "         ;:::::'   :;\n" + //
                                "        ;:::::;     ;.\n" + //
                                "       ,:::::'       ;           OOO\\\n" + //
                                "       ::::::;       ;          OOOOO\\\n" + //
                                "       ;:::::;       ;         OOOOOOOO\n" + //
                                "      ,;::::::;     ;'         / OOOOOOO\n" + //
                                "    ;:::::::::`. ,,,;.        /  / DOOOOOO\n" + //
                                "  .';:::::::::::::::::;,     /  /     DOOOO\n" + //
                                " ,::::::;::::::;;;;::::;,   /  /        DOOO\n" + //
                                ";`::::::`'::::::;;;::::: ,#/  /          DOOO\n" + //
                                ":`:::::::`;::::::;;::: ;::#  /            DOOO\n" + //
                                "::`:::::::`;:::::::: ;::::# /              DOO\n" + //
                                "`:`:::::::`;:::::: ;::::::#/               DOO\n" + //
                                " :::`:::::::`;; ;:::::::::##                OO\n" + //
                                " ::::`:::::::`;::::::::;:::#                OO\n" + //
                                " `:::::`::::::::::::;'`:;::#                O\n" + //
                                "  `:::::`::::::::;' /  / `:#\n" + //
                                "   ::::::`:::::;'  /  /   `#");
            System.out.println("********************************************************************************");                    
            System.out.println(resultString+"\n");                    
        }
    }
}
