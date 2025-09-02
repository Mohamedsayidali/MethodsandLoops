//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // Method to loop through array and print values larger than target
    public static void getTemperatures(int[] temperature, int target) {
        System.out.println("Temperatures greater than " + target + ":");
        for (int temp : temperature) { // enhanced for loop
            if (temp > target) {
                System.out.println(temp);
            }
        }
        System.out.println(); // line break for clarity
    }

    public static void main(String[] args) {
        // First array
        int[] washingtonWeather = {78, 80, 83, 85};
        // Second array
        int[] californiaWeather = {90, 95, 100, 102, 85};

        // Invoke the method twice with different arrays
        getTemperatures(washingtonWeather, 80);
        getTemperatures(californiaWeather, 95);
    }
}
