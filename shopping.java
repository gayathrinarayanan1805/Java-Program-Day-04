import java.util.Arrays;
import java.util.Scanner;
class shopping{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the no.of items:");
int a = sc.nextInt();
Integer[] item = new Integer[a];
for(int i=0;i<item.length;i++){
System.out.println("Enter price:");
item[i] = sc.nextInt();}

int max = item[0];
int sum = 0;
int count = 0;

for(int n:item){
sum+=n;

if(n>max){
max = n;}

if(n	>1000){
count++;}
}

System.out.println("The total bill:"+sum);
System.out.println("The highest price:"+max);
System.out.println("No. of items above 1000:"+count);
}
}