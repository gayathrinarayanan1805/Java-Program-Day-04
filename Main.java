import java.util.Scanner;
public class Main{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int[] arr = {10,20,30,40,50};
System.out.println("Enter the value:");
int target = sc.nextInt();
boolean found = false;
for(int n:arr){
if(n==target){
found = true;
break;
}
}
if(found){
System.out.println("Found");
}
else{
System.out.println("Not Found");
}
}
}