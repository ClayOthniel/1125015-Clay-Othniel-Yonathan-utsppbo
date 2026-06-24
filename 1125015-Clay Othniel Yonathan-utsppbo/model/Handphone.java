package model;
import enums.*;
import interfaces.Powerable;
import interfaces.RAMReplaceable;
import interfaces.StorageReplaceable;
import interfaces.Updateable;

public class Handphone extends Gadget implements RAMReplaceable, Powerable, StorageReplaceable, Updateable{
    public Handphone(String brand, String model, OperatingSystem system, int ramSize, int storageSize){
        super(brand, model, null, ramSize, storageSize, null);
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
