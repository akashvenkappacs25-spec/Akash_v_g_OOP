
abstract class EnergySource {
    protected String sourceID;
    protected String sourceName;
    protected double energyGenerated; 

    public EnergySource(String sourceID, String sourceName, double energyGenerated) {
        this.sourceID = sourceID;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }


    public abstract double calculateEfficiency();


    public void displayDetails() {
        System.out.println("Source ID        : " + sourceID);
        System.out.println("Source Name      : " + sourceName);
        System.out.println("Energy Generated : " + energyGenerated + " kWh");
        System.out.printf("Efficiency       : %.2f%%\n", calculateEfficiency());
        System.out.println("------------------------------------");
    }
}


class SolarEnergy extends EnergySource {
    public SolarEnergy(String sourceID, String sourceName, double energyGenerated) {
        super(sourceID, sourceName, energyGenerated);
    }

    @Override
    public double calculateEfficiency() {
        return (energyGenerated / 5000.0) * 100.0;
    }
}


class WindEnergy extends EnergySource {
    public WindEnergy(String sourceID, String sourceName, double energyGenerated) {
        super(sourceID, sourceName, energyGenerated);
    }

    @Override
    public double calculateEfficiency() {
        return (energyGenerated / 8000.0) * 100.0;
    }
}


public class EnergyManagement {
    public static void main(String[] args) {
        System.out.println("--- Energy Source Efficiency Report ---\n");

       
        EnergySource sourceRef;

        
        sourceRef = new SolarEnergy("SOL-101", "Sahara Solar Farm", 3800);
        System.out.println("Displaying Solar Energy Details via Base Reference:");
        sourceRef.displayDetails(); 

        
        sourceRef = new WindEnergy("WND-202", "North Sea Wind Array", 5200);
        System.out.println("Displaying Wind Energy Details via Base Reference:");
        sourceRef.displayDetails(); 
    }
}
