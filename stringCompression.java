public class stringCompression {
// By string builder


    // public static String toCompress(String str){
    //     StringBuilder sb=new StringBuilder("");
    //     for(int i=0;i<str.length();i++){
    //         Integer count=1;//Integer type count bcoz baad me string me convert krna h
    //         while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
    //             count++;
    //             i++;
    //         }
    //         sb.append(str.charAt(i));
    //         if(count>1){
    //             sb.append(count.toString());
    //         }
    //     }
    //     return sb.toString();
    // }
    // public static void main(String[] args) {
    //     String str="aaabbbccc";
    //     System.out.println(toCompress(str));
        
    // }

    // by string 

    public static String toCompress(String str){
        String newstr=new String("");
        for(int i=0;i<str.length();i++){
            Integer count=1;
            while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
                count++;
                i++;
            }
            newstr+=str.charAt(i);
            if(count>1){
                newstr+=count.toString();
            }
        }
        return newstr.toString();

    }

    public static void main(String[] args) {
        String str="aabbc";
        System.out.println(toCompress(str));
        
    }
}
