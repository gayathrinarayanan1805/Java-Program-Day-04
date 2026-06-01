class squareletter
{
public static void main(String[] args)
{
int size = 5;
char ch = 'A';
for(int i=1;i<=size;i++)
{
for (int j=1;j<=size;j++)
{
if(i==1||i==size||j==1||j==size)
{
System.out.print(ch+" ");
ch++;
}
else{ 
System.out.print("  ");
}
}
System.out.println();
}
}
}