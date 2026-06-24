package model;
import enums.GadgetType;
import enums.OperatingSystem;
public abstract class Gadget {
    private final String brand;
    private final String model;
    private final OperatingSystem system;
    private final int ramSize;
    private final int storageSize;
    private final GadgetType type;
    
    public Gadget(String brand, String model, OperatingSystem system, int ramSize, int storageSize, GadgetType type){
        this.brand = brand;
        this.model = model;
        this.system = system;
        this.ramSize = ramSize;
        this.storageSize = storageSize;
        this.type = type;
    }

    public String getPrintDetail(){
        
    }

}
