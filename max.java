import java.util.Arrays;
public class max
{
public static void main(String[] args)
{
int[] arr = {8,5,0,6,1};
Arrays.sort(arr);
for(int n:arr){
System.out.print(n+" ");}
System.out.println("\n"+"The largest num from array is");
System.out.println(arr[4]);
}
}