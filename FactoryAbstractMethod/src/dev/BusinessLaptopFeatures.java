package dev;
import features.*;

public class BusinessLaptopFeatures implements LaptopFeatures {

    @Override
    public GPU creategpu(){
        return new WeakGPU();
    }

    @Override
    public Processor createprocessor(){
        return new PowerfulProcessor();
    }

}