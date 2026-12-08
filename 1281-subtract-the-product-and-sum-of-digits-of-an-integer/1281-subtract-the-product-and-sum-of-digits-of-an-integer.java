class Solution {
    public int subtractProductAndSum(int n) {
      int rem = 0;
      int sum = 0;
      int product = 1;
      while(n!=0){
        rem=n%10;
        product=product*rem;
        n=n/10;
        sum=sum+rem;
      }  
      return product-sum;
    }
}