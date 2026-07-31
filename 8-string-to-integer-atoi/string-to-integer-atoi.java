class Solution {
    public int myAtoi(String s) {
        int n = s.length();
        if(s==null || n==0) return 0;
        int i=0; 
        while(i<n && s.charAt(i)==' '){
            i++; //skipping all leading blanks
        }
        if(i==n) return 0; //string contained only blank spaces

        int sign=1;
        if(s.charAt(i)=='+' || s.charAt(i) == '-'){
            sign = (s.charAt(i)=='-')?-1:1;
            i++;
        }

        int result=0;
        while(i<n && Character.isDigit(s.charAt(i))){
            int digit = s.charAt(i)-'0';
            // checking for overflow possibility before multiplying
            if (result > (Integer.MAX_VALUE - digit) / 10) {
                return (sign == 1) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            result = result * 10 + digit;
            i++;
        }
        return sign*result;
    }
}
        


        // StringBuilder s1 = new StringBuilder();
        // int l = s.length();
        // int number_count = 0, zero_count =0;
        // for(int i=0;i<l;i++){
        //     char ch = s.charAt(i);
        //     if(ch==' ') continue;
        //     else if (ch=='-'){
        //         if (zero_count==0) s1.append("-");
        //         else if(zero_count!=0)  return 0;
        //     }
        //     else if(s.charAt(i)=='.'){
        //          if (zero_count!=0 || number_count!=0) s1.append(".");
        //          else if(number_count==0 && zero_count!=0) s1.append("0.");
        //     }
        //     else if(s.charAt(i)=='0'){
        //         if (number_count==0) zero_count++;
        //         else if(number_count!=0) s1.append("0");
        //     }  
        //     else if(Character.isLetter(s.charAt(i)) && number_count==0) return 0;
        //     else if(Character.isLetter(s.charAt(i)) && number_count!=0) return Integer.parseInt(s1.toString());
        //     else if (Character.isDigit(s.charAt(i))) {
        //         s1.append(s.charAt(i));
        //         number_count++;
        //     }
        // }
        // return Integer.parseInt(s1.toString());
