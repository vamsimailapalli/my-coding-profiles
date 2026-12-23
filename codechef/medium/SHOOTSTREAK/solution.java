import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		    int n=sc.nextInt();
		    String str=sc.next();
		    int s=0;
		    for(int i=0;i<n;i++){
		        if(str.charAt(i)=='1')
		        {
		            if(i>0 &&str.charAt(i-1)=='1')
		            s=s+2;
		        
		        else{
		            s=s+1;
		        }
		        }
		    }
		    System.out.println(s);
		}

	}
}
