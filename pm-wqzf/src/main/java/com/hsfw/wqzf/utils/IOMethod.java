package com.hsfw.wqzf.utils;


import java.io.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class IOMethod {

    public void writeMethod(List<String> list,String name){
        try{
            FileWriter fwType = new FileWriter("src\\main\\resources\\"+name,true);
//            FileWriter fwType = new FileWriter(IOMethod.class.getClassLoader().getResource("test.txt").getPath().replace("test.txt", "")+name,true);
            BufferedWriter bwType = new BufferedWriter(fwType);



            for (String s:list){
                bwType.write(s);
                bwType.newLine();
            }


            bwType.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }catch (IOException e) {
            e.printStackTrace();
        }

    }

    public List<String> readMethod(String name){
        List<String> result = new ArrayList<>();
        String str = "";
        try{
            InputStream fr = IOMethod.class.getClassLoader().getResourceAsStream(name);
            BufferedReader br = new BufferedReader(new InputStreamReader(fr,"utf-8"));

            while ((str=br.readLine())!=null){
//                System.out.println(str);
                result.add(str);
            }


            br.close();


        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }
    public List<String> readCNKIMethod(String name){
        List<String> result = new ArrayList<>();
        String str = "";
        int num =0;
        try{
//            FileInputStream fr = new FileInputStream(java.net.URLDecoder.decode(IOMethod.class.getClassLoader().getResource("test.txt").getPath().replace("test.txt", "")+name,"utf-8"));
//            FileInputStream fr = new FileInputStream("E:\\之-CNKI_DATA\\"+name);
            FileInputStream fr = new FileInputStream("C:\\Users\\李卓阳\\Desktop\\resources\\T\\"+name);
            BufferedReader br = new BufferedReader(new InputStreamReader(fr,"utf-8"));

            while ((str=br.readLine())!=null){
                num++;
//                System.out.println(str);
                result.add(str);
                if (num>=100000)
                    break;
            }


            br.close();


        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }

    public void repeat(){
        Set<String> set = new HashSet<>();
        String str = "";
        try{
            FileInputStream fr = new FileInputStream("src\\main\\resources\\wikiCategory.txt");
            BufferedReader br = new BufferedReader(new InputStreamReader(fr,"utf-8"));
            FileWriter fwType = new FileWriter("src\\main\\resources\\wikiCategory0.txt",true);
            BufferedWriter bwType = new BufferedWriter(fwType);

            while ((str=br.readLine())!=null){
                set.add(str);
            }


            for (String s:set){
                bwType.write(s);
                bwType.newLine();
            }
            br.close();
            bwType.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }catch (IOException e) {
            e.printStackTrace();
        }

    }



    class MapKeyComparator implements Comparator<String>{

        @Override
        public int compare(String str1, String str2) {

            return str1.compareTo(str2);
        }
    }
    public  static List<Map.Entry<String,Double>> sortByValueFloatDescByVaule(Map<String, Double> nowPartTwoData){
        //这里将map.entrySet()转换成list
        List<Map.Entry<String,Double>> list = new ArrayList<Map.Entry<String,Double>>(nowPartTwoData.entrySet());
        //然后通过比较器来实现排序
        Collections.sort(list,new Comparator<Map.Entry<String,Double>>() {
            //降序排序
            @Override
            public int compare(Map.Entry<String, Double> o1,
                               Map.Entry<String, Double> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });

        return list;
    }

    public  Integer containsNum(String M,String st) {
        int count = (st.length()-st.replace(M, "").length())/M.length();
       return count;
    }


    public  boolean isContainChinese(String str) {

        Pattern p = Pattern.compile("[\u4E00-\u9FA5|\\！|\\，|\\。|\\（|\\）|\\《|\\》|\\“|\\”|\\？|\\：|\\；|\\【|\\】]");
        Matcher m = p.matcher(str);
        if (m.find()) {
            return true;
        }
        return false;
    }


//    public static void main(String[] args){

//    System.out.println(containsNum("network"+" ".toLowerCase(),"Network trap.".toLowerCase()));
//   }
}
