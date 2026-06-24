package model;
import enums.*;
import interfaces.CPUReplacable;
import interfaces.GPUReplacable;
import interfaces.Powerable;
import interfaces.RAMReplaceable;
import interfaces.StorageReplaceable;
import interfaces.Updateable;


public class Komputer extends Gadget implements CPUReplaceable, GPUReplaceable, RAMReplaceable, Powerable, StorageReplaceable, Updateable{
    public Komputer(String brand, String model, OperatingSystem system, int ramSize, int storageSize, String cpu, String gpu){
        super(brand, model, null, ramSize, storageSize, cpu, gpu);
    }
    @Override
    public void turnOn(){
        System.out.println();
    }
    public void turnOff(){
        System.out.println();
    }
    public void update(){
        System.out.println();
    }
    public String getPrintDetail(){
        return "printed";
    }
}
