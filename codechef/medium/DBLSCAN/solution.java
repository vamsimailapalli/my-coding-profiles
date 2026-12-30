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
		    int k=sc.nextInt();
		    int a[]=new int[n];
		    for(int i=0;i<n;i++){
		        a[i]=sc.nextInt();
		    }
		    int s=0;
		    for(int i=0;i<n;i++){
		        s=s+a[i];
		    }
		    int x=k-s;
		    int count=0;
		    boolean found =false;
		    for(int i=0;i<n;i++){
		        if(a[i]==x){
		            count++;
		        }
		    }
		    if(count==1){
		        System.out.println("YES");
		    }
		    else{
		        System.out.println("NO");
		    }
		}

	}
}
