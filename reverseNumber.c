#include<stdio.h>

int main(){
   int num,revNum;

   scanf("%d",&num);

   revNum = reverse_function(num);
   printf("\n%d", revNum);
   return 0;
}

int sum = 0, rem;
reverse_function(int num){
   if(num){
      rem = num%10;
      sum = sum*10+rem;
      reverse_function(num/10);
   }
   else
      return sum;
   return sum;
}