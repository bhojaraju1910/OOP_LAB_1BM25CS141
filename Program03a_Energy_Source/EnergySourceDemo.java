abstract class EnergySource {
    String sourceId;
    String sourceName;
    double energyGenerated;

    EnergySource(String sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("Source ID        : " + sourceId);
        System.out.println("Source Name      : " + sourceName);
        System.out.println("Energy Generated : " + energyGenerated + " kWh");
        System.out.println("Efficiency       : " + calculateEfficiency() + " %\n");
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(String id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(String id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class EnergySourceDemo {
    public static void main(String[] args) {
        EnergySource source;

        source = new SolarEnergy("S301", "Rooftop Solar Park", 3500);
        source.display();

        source = new WindEnergy("W401", "Coastal Wind Farm", 7200);
        source.display();
    }
}
