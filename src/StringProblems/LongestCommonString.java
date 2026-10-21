package StringProblems;

public class LongestCommonString {
    static void main() {
        String[] strs = {"interspecies", "interstellar", "interstate"};
        String ans = prefixCheck(strs);
        System.out.println(ans);

    }
    public static String prefixCheck(String[] strs)
    {
        if(strs.length == 0 || strs == null)
        {
            return "";
        }
        for(int i=0;i<strs[0].length();i++)
        {
            char c = strs[0].charAt(i);
            for(int j =1; j<strs.length;j++)
            {
                if(i >= strs[j].length() || strs[j].charAt(i) != c){
                    return strs[0].substring(0,i);
                }
            }

        }
        return strs[0];
    }
}
