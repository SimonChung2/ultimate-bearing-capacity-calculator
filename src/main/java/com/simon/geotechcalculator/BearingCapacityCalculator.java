package com.simon.geotechcalculator;

public class BearingCapacityCalculator {
    
    public static double calculateBearingCapacity(
        double cohesion,
        double Nc,
        double unitWeight,
        double depth,
        double Nq,
        double footingWidth,
        double Ny
    ){
        double ultimateBearingCapacity = cohesion*Nc + unitWeight*depth*Nq + 0.5*unitWeight*footingWidth*Ny;

        return ultimateBearingCapacity;
    }


    public static void main(String[] args) {
        double result = calculateBearingCapacity(25, 30, 18, 1.5, 18, 2, 22);

        System.out.println("Bearing Capacity: " + result + " kPa");
    }
}