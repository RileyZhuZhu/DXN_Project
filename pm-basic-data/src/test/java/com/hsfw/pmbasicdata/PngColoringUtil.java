package com.hsfw.pmbasicdata;

import org.springframework.boot.test.context.SpringBootTest;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

@SpringBootTest
public class PngColoringUtil {
    public static  void getBaseImg(String fileStr,String targetImage,String color,String color1){
        File file = new File(fileStr);
        BufferedImage bi = null;
        BufferedImage bi1 = null;
        try{
            bi = ImageIO.read(file);
            int width = bi.getWidth();
            int height = bi.getHeight();
            int minx = bi.getMinX();
            int miny = bi.getMinY();
            int pixel1 = Integer.valueOf(color,16);
            int pixel2 = Integer.valueOf(color1,16);
            bi1 = new BufferedImage(width,height,6);
            for (int i = minx; i < width; i++) {
                for (int j = miny; j < height; j++) {
                    int pixel = bi.getRGB(i,j);
                    System.out.println(pixel);
                    if(pixel == -129){
                        bi.setRGB(i,j,pixel2-16777216);
                    }else{
                        bi.setRGB(i,j,pixel);
                    }
                }
            }

            File output = new File(targetImage);
            if(!output.getParentFile().exists()){
                if(!output.getParentFile().mkdirs()){

                }
            }
            ImageIO.write(bi1,"png",output);
        }catch (Exception e){
            e.printStackTrace();
        }
        bi.flush();;
        bi1.flush();
    }

    public static void main(String[] args) {
//        String image = "C:\\Users\\QW\\Desktop\\1.png";
//        String resultImage = "C:\\Users\\QW\\Desktop\\2.png";
//        getBaseImg(image,resultImage,"0033CC","CC0099");

        System.out.println(System.getProperty("os.name").startsWith("Windows"));

    }
}
