public class CompareEfficiency {
    public void calculateEfficiency(double lumens1,double wattage1,double lumens2, double wattage2) {
        //Efficiency for each bulb

        double efficiency1 =  lumens1/wattage1;

        double efficiency2 =  lumens2/wattage2;

        if (efficiency1 < efficiency2) {
            System.out.println("Lightbulb 1 is more efficient (" + Math.round(efficiency1) + " lumens/watt) compared to lightbulb2 (" + Math.round(efficiency2) +" lumens/watt)");
        } else if (efficiency1 > efficiency2) {
            System.out.println("Lightbulb 2 is more efficient (" + Math.round(efficiency2) + " lumens/watt) compared to lightbulb1 (" + Math.round(efficiency1) + " lumens/watt)");
        } else {
            System.out.println("Both lightbulbs have the same efficiency.");
        }





    }
}
