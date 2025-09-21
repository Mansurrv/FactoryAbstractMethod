package dev;
import features.*;

public class GamingLaptopFeatures implements LaptopFeatures {

    @Override
    public GPU creategpu(){
        return new PowerfulGPU();
    }

    @Override
    public Processor createprocessor(){
        return new PowerfulProcessor();
    }

}