//package spl_training;

import java.util.Scanner;

public class string_methods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s="Java";
        int n = s.length();
        //System.out.println(n);
        //System.out.println(s.charAt(0));
        //System.out.println(s.replace('a','E'));
        //System.out.println(s);
        String st="";
        for(int i=0;i<n;i++){
            if(i%2==0)
                st+='E';
            else
                st+=s.charAt(i);
        }
        System.out.println(st);
        //for(int i=0;i<n;i++){
        //    if(i%2==0)
        //        s.replace(s.charAt(i),'E');
        //    else
        //        s.replace(s.charAt(i),s.charAt(i));
        //}
        //System.out.println(s);
        //this will not work cuz replace works by replacing the entire matches with the new element rather than one at a time
    }
}
