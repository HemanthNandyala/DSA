package StringProblems;

import java.util.HashMap;

public class IsomorphicStrings {
    static void main() {
        String s = "badc";
        String t = "baba";
        boolean isIsometric = check(s,t);
        System.out.println(isIsometric);
    }
    public static boolean check(String s , String t)
    {
        HashMap<Character, Character> map1 = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();
       for(int i=0;i<s.length();i++)
       {
           char c1 = s.charAt(i);
           char c2 = t.charAt(i);
               map1.put(c1,c2);



           if(map2.containsKey(c2)){
                if(map2.get(c2) !=(c1)){
                    return false;
                }
           }
           map2.put(c2,c1);
       }
       return true;

    }
}
