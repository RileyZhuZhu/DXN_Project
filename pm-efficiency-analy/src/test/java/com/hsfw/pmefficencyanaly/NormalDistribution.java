package com.hsfw.pmefficencyanaly;

import java.util.Random;

public class NormalDistribution {

    private static final Random rand = new Random();

    public static void main(String[] args) {
        //均值
        double mean = 20;
        //标准差
        double stdDev = 20;
        for (int i = 0; i < 8; i++) {
            double value = nextGaussian(mean,stdDev);
            System.out.println(value);
        }
    }

    public static double nextGaussian(double mean,double stdDev){
        // 产生两个独立的均匀分布随机数
        double u1 = 1.0 -rand.nextDouble();
        double u2 = 1.0 -rand.nextDouble();
        // 应用Box-Muller 变换
        double Z0 = Math.sqrt(-2.0 * Math.log(u1)) * Math.cos(2.0 * Math.PI * u2);
        return mean + Z0 * stdDev;
    }
}