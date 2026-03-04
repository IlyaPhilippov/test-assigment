package com.test.task2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Solution {

    public Character findDuplicate(String str){

        if (str == null || str.isEmpty()){
            return null;
        }

        List<Character> list = new ArrayList<>();

        for (char c : str.toCharArray()){
            if (list.contains(c)){
                return c;
            }
            list.add(c);
        }

        return null;
    }

     public static void main(String[] args) {
         String word = "Hello";

         System.out.println(new Solution().findDuplicate(word));
     }
}
