package dev;
import features.*;

public class OfficeLaptopFeatures implements LaptopFeatures {

    @Override
    public GPU creategpu(){
        return new WeakGPU();
    }

    @Override
    public Processor createprocessor(){
        return new WeakProcessor();
    }

}