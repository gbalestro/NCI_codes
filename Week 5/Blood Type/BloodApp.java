import javax.swing.*;;
public class BloodApp {
    public static void main(String[] args) {
        //vars
        int age = -1;
        int bloodType;
        String resulString;

        //object
        Blood b = new Blood();

        //Options for JOptionpane
        String ageOption[] = {"UNDER 18", "OVER 18"};
        String bloodTypeOption[] = {"AB", "A", "B", "O"};
        //input
        age = JOptionPane.showOptionDialog(
            null,
            "Which one is your blood type:",
            "Blood type check",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            ageOption, 
            ageOption[0]);

        bloodType = JOptionPane.showOptionDialog(
            null,
            "What is your blood type:",
            "Blood type check",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            bloodTypeOption,
            bloodTypeOption[0]);

        //set
        b.setAge(age);
        b.setBloodType(bloodType);

        //compute
        b.computeAge();
        b.computeBloodType();
        b.computeResultString();

        //get
        resulString = b.getResultString();

        //output
        JOptionPane.showMessageDialog(null, resulString);
    } 
    
}
