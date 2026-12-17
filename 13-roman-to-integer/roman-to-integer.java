class Solution {
    public int romanToInt(String s) {
        Map<Character, Integer> map = Map.of(
            'I', 1, 'V', 5, 'X', 10,
            'L', 50, 'C', 100, 'D', 500, 'M', 1000
        );

        int result = 0;

        for(int i=0 ; i<s.length(); i++){
            int curr = map.get(s.charAt(i));
            int next = (i+1 < s.length())?map.get(s.charAt(i+1)): 0;
            //yeh line check karrhi h ki curr ke baad next character exist karta hai ya nhi agar karta hai toh uski value nahi to zero kardo

            if(curr < next){
                result = result - curr;
            }
            else{
                result = result + curr;
            }
        }
        return result;
    }
}