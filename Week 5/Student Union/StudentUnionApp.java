import javax.swing.*;

public class StudentUnionApp {
    public static void main(String[] args) {
        //vars
        int year;
        int program;
        String resulString;

        //object
        StudentUnion s = new StudentUnion();

        //Options for JOptionpane
        String yearOption[] = {"1", "2"};
        String programOption[] = {"HDAIML", "HDBC"};
        //input
        year = JOptionPane.showOptionDialog(
            null,
            "Which year are you in:",
            "Year check",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            yearOption, 
            yearOption[0]);

        program = JOptionPane.showOptionDialog(
            null,
            "Which program are you in:",
            "Program check",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            programOption,
            programOption[0]);

        //set
        s.setYear(year);
        s.setProgram(program);

        //compute
        s.computeResultString();

        //get
        resulString = s.getResultString();

        //output
        JOptionPane.showMessageDialog(null, resulString);
    }
    
}
