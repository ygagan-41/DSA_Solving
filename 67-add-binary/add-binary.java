class Solution {
    public String addBinary(String a, String b) {
        StringBuilder result = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while(i >= 0 || j >= 0){
            int sum = carry;
            if( j >= 0){
                sum = sum + b.charAt(j--) - '0';
            }
            if(i >= 0){
                sum = sum + a.charAt(i--) - '0';
            }
            result.append(sum % 2);
            carry = sum/2;
        }
        if(carry != 0){
            result.append(carry);
        }
        return result.reverse().toString();
    }
}

/* Concept	Use
charAt()	String se individual digit lena
while loop	Jab tak digits ya carry bacha hai, processing
Character.getNumericValue()	Character ko integer mein convert karna
% 2	Binary result digit find karna
/ 2	Carry calculate karna *//* 
StringBuilder	Result construct karna */