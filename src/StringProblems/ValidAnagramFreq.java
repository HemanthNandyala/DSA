package StringProblems;

public class ValidAnagramFreq {
    static void main() {
        String s1 = "racecar";
        String s2 = "carrace";
        boolean check = checkAnagram(s1,s2);
        System.out.println(check);

    }
    public static boolean checkAnagram(String s1, String s2)
    {
        if(s1.length()!=s2.length())
        {
            return false;
        }

        int[] freq = new int[256];
        for(int i=0;i<s1.length();i++)
        {
            freq[s1.charAt(i)]++;
            freq[s2.charAt(i)]--;
        }
        for(int i:freq)
        {
            if(i!=0)
            {
                return false;
            }
        }
        return true;
    }
}
