import java.util.Arrays;
import java.util.Collections;
public class decreasesort
{
public static void main(String[] args)
{
Integer[] arr = {8,5,0,6,1};
Arrays.sort(arr,Collections.reverseOrder());
System.out.println("Descending order:");
for(int n:arr){
System.out.print(n+" ");
}
}
}