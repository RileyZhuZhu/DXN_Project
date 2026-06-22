package com.hsfw.pmbasicdata;

public class Test {

    public static void main(String[] args) {
        String s1 = "abcdefghjkl";
        String s2 = "abcdefghjklesa";

        System.out.println(levenshteinOptimized(s1,s2));
        System.out.println(levenshtein(s2,s1));
    }

    public static float levenshteinOptimized(String str1, String str2) {
        int len1 = str1.length();
        int len2 = str2.length();

        // 确保len1 <= len2，以优化空间使用
        if (len1 > len2) {
            String temp = str1;
            str1 = str2;
            str2 = temp;
            len1 = str2.length();
            len2 = str1.length();
        }

        int[] prev = new int[len2 + 1];
        int[] current = new int[len2 + 1];

        // 初始化前一行的数据
        for (int a = 0; a <= len2; a++) {
            prev[a] = a;
        }

        for (int i = 1; i <= len1; i++) {
            current[0] = i;
            for (int j = 1; j <= len2; j++) {
                int temp = (str1.charAt(i - 1) == str2.charAt(j - 1)) ? 0 : 1;
                current[j] = Math.min(Math.min(prev[j - 1] + temp, prev[j] + 1), current[j - 1] + 1);
            }
            // 更新prev为current，进行下一行的计算
            int[] tempArray = prev;
            prev = current;
            current = tempArray;
            // 清空current数组，准备下一次循环
            for (int j = 0; j <= len2; j++) {
                current[j] = 0;
            }
        }

        float similarity = 1 - (float) prev[len2] / Math.max(str1.length(), str2.length());
        return similarity;
    }

    public static float levenshtein(String str1, String str2) {
        //计算两个字符串的长度。
        int len1 = str1.length();
        int len2 = str2.length();
        //建立上面说的数组，比字符长度大一个空间
        int[][] dif = new int[len1 + 1][len2 + 1];
        //赋初值，步骤B。
        for (int a = 0; a <= len1; a++) {
            dif[a][0] = a;
        }
        for (int a = 0; a <= len2; a++) {
            dif[0][a] = a;
        }
        //计算两个字符是否一样，计算左上的值
        int temp;
        for (int i = 1; i <= len1; i++) {
            for (int j = 1; j <= len2; j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    temp = 0;
                } else {
                    temp = 1;
                }
                //取三个值中最小的
                dif[i][j] = min(dif[i - 1][j - 1] + temp, dif[i][j - 1] + 1,
                        dif[i - 1][j] + 1);
            }
        }
//            System.out.println("字符串\""+str1+"\"与\""+str2+"\"的比较");
        //取数组右下角的值，同样不同位置代表不同字符串的比较
//            System.out.println("差异步骤："+dif[len1][len2]);
        //计算相似度
        float similarity =1 - (float) dif[len1][len2] / Math.max(str1.length(), str2.length());
//            System.out.println("相似度："+similarity);
        return similarity;
    }

    //得到最小值
    private static int min(int... is) {
        int min = Integer.MAX_VALUE;
        for (int i : is) {
            if (min > i) {
                min = i;
            }
        }
        return min;
    }

}
