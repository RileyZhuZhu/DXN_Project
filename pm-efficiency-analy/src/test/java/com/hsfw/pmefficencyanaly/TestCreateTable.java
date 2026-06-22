package com.hsfw.pmefficencyanaly;


import org.apache.commons.math.linear.Array2DRowRealMatrix;
import org.apache.commons.math.linear.RealMatrix;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import java.io.Serializable;

@SpringBootTest
public class TestCreateTable  implements Serializable {

    @Test
    public static void main(String[] args) throws Exception {


//        Menu menu = new Menu();
//        menu.setId("1");
//        menu.setName("测试");
//        menu.setPid("0");
//
//        Menu menu2 = (Menu) BeanUtils.cloneBean(menu);
//        String name = menu2.getName();
//        System.out.println("1>>>>>>>" + name);
//        Menu menu1 = kryo.copy(menu);
//        String name1 = menu1.getName();
//        System.out.println("2>>>>>>>" + name1);

        int factors = 3;//因素数量
        int levels = 2;//每个因素的水平值数量
        int runs = 4;//试验次数
        int[][] table = generaterOrthogonalTable(factors,levels,runs);
        System.out.println("L4(2^3)：");
        for (int i = 0; i < runs; i++) {
            System.out.println("Run" + (i+1) + ": " );
            for (int j = 0; j < factors; j++) {
                System.out.println(table[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static int [][] generaterOrthogonalTable(int factors,int levels,int runs){
        int[][] table = new int[runs][factors];
       //初始化表
        for (int i = 0; i < runs; i++) {
            for (int j = 0; j < factors; j++) {
                table[i][j] = (i % levels) + 1;
            }
        }
        //应用正交表生成规则
        for (int factor = 1; factor < factors; factor++) {
            for (int run = 0; run < runs; run++) {
                int index = (run /(int)Math.pow(levels,factor-1)) % levels;
                table[run][factor] = index + 1;
            }
        }
        //调整第一列，使其包含所有水平值
//        for (int run = levels; run < runs; run++) {
//            table[run][0] = run + 1;
//        }
        return table;
    }
}