public class DisplayAllAlphabets {
    public static void main(String[] args)
    {
        for(int i=97;i<=122;i++)
        {
            char s = (char)i;
            System.out.print(s+" ");
        }
        System.out.println();
        for(int j=65; j<=90; j++)
        {
            char c =(char)j;
            System.out.print(c+" ");
        }
    }
}
