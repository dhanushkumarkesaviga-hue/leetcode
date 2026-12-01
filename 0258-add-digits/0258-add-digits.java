class Solution {
    public int addDigits(int num) { int sum=0;
int c= 0;
        while(c!= 1){
            sum = 0;
            c=0;
            while(num!=0){
          int digit = num%10;
          sum +=digit;
         num= num/10;
            c++;}
           if(c==0){
            return sum;
           } 
           num=sum;
        }
    return sum;}
}