import java.util.Comparator;
import java.util.List;

public class StringManipulation {
    static String greet(String name){
        if(name.endsWith("а") || name.endsWith("я") || name.endsWith("и"))
            return "Приветик!";
        else
            return "Здарова!";
    }

    static String join (String a, String b){
        return a + b;
    }

    static String findLongest(List<String> strList){
        //return "";
//        return strList.getFirst();
//        if(strList.isEmpty())
//            return null;
//        else{
//            String maxS="";
//            int maxLen=0;
//            for (String s: strList){
//                if(s.length() > maxLen){
//                    maxS = s;
//                    maxLen = s.length();
//                }
//            }
//            return maxS;
//        }
        return strList.stream().max(Comparator.comparingInt(String::length)).orElse(null);

    }
}
