package org.example;

//methodes doivent etre publiques sinon inutilisable hors package (donc inutilisables pour les tests)
public class FoodFastUtils {
    public static String deliveryPlanner (int n){
//        String result = "";
        if (n%3 == 0 && n%5==0){
            return "FizzBuzz";
        }
        if (n%3 == 0){
            return "Fizz";
        }
        if (n%5 == 0){
            return "Buzz";
        }
        else {
            return "none";
        }
    }

    public static boolean isLeapYear(int year){
        if (year % 400 == 0){
            return true;
        }
        if (year % 4 == 0 && year %100 != 0){
            return true;
        }
        return false;
    }

    public static int sumUpTo (int n) {
        int res = 0;
        for (int i = 0; i<=n; i++){
            res += i;
        }
        return res;
    }

    public static String anonimyze (String text){
        String new_text= "";
        System.out.println("texte initial" + text);
        for (int i=text.length()-1; i>=0; i--){
            new_text = new_text + text.charAt(i);
        }
        System.out.println(new_text);
        return new_text;
    }
}

