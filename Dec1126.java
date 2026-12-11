import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Dec1126 {

    public static void main(String[] args) {
    String s="xyxxyzbzbbisl";
    Dec1126 dec=new Dec1126();
    System.out.println("partition-->"+dec.partitionLabels(s));
    }

    public List<Integer> partitionLabels(String s) {
        Map<Character,Integer> mp=new HashMap<>();
        int i=0;
        for(Character c:s.toCharArray())
        {
            mp.put(c,i);
            i++;
        }
        List<Integer> res=new ArrayList<>();
        int size=0,end=0;
        for(int j=0;j<s.length();j++)
        {
            size++;
            end=Math.max(end,mp.get(s.charAt(j)));
            if(j==end)
            {
                res.add(size);
                size=0;
            }
        }
    return  res;
    }
}
