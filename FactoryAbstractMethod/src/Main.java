import dev.BusinessLaptopFeatures;
import dev.GamingLaptopFeatures;
import dev.LaptopFeatures;
import dev.OfficeLaptopFeatures;
import features.GPU;
import features.Processor;

public class Main {

    public static void main(String[] args){
        String userChoice = "BusinessLaptop";

        LaptopFeatures baselaptop;

        if (userChoice.equals("OfficeLaptop"))
            baselaptop = new OfficeLaptopFeatures();
        else if (userChoice.equals("BusinessLaptop"))
            baselaptop = new BusinessLaptopFeatures();
        else
            baselaptop = new GamingLaptopFeatures();

        GPU gpu = baselaptop.creategpu();
        Processor processor = baselaptop.createprocessor();

        gpu.on();
        processor.on();
    }

}
