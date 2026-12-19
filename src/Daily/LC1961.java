package Daily;

public class LC1961 {

    public static void main(String[] args) {

    }

    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(String w:words){
            sb.append(w);
            if(sb.toString().equals(s)) return true;
        }
        return false;
    }

    public boolean isPrefixStringOp(String s, String[] words) {
        int i = 0;
        int n = s.length();
        for(String w:words){
        for(int j=0;j<w.length();j++){
            if(s.charAt(i)==w.charAt(j))i++;
            else return false;
        }
        if(i==n) return true;
    }
        return false;
}
}
