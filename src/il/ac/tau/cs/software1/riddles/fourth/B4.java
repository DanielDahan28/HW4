package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;

public class B4 implements Iterator<String> {
	
    private String[] strings;
    private int k, cur, len;
    public B4(String[] strings, int k){
        this.cur = 0;
        this.strings = new String[strings.length * k];
        for(int i= 0; i < k; i++)
        {
            for(int j=0; j<strings.length; j++)
            {
                this.strings[j + strings.length*i] = strings[j];
            }
        }
        this.k = k;
        this.len = this.strings.length;
    }
    
    public boolean hasNext()
    {
        if(cur<len)
            return true;
        return false;
    }

    public String next()
    {
        if(hasNext())
            {
                cur += 1;
                return strings[cur-1];
            }
        return null;
    }
}
