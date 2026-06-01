import java.util.Arrays;
import java.util.Scanner;
class studentdata{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the no.of students:");
int a = sc.nextInt();
Integer[] mark = new Integer[a];
for(int i=0;i<mark.length;i++){
System.out.println("Enter marks:");
mark[i] = sc.nextInt();}

int max = mark[0];
int sum = 0;
int count = 0;

for(int n:mark){
sum+=n;

if(n>max){
max = n;}

if(n<50){
count++;}
}

System.out.println("The highest mark:"+max);
System.out.println("The average:"+(sum/mark.length));
System.out.println("No. of students failed:"+count);
}
}