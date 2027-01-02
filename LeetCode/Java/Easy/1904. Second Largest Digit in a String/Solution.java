class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int secondlargest=-1;
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num=ch-'0';
                if(num>largest){
                    secondlargest=largest;
                    largest=num;
                }
                else if(secondlargest<num && num!=largest){
                     secondlargest=num;
                }
            }
        }
        return secondlargest;
    }
}