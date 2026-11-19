	package com.matin.calculator.backend;

// این کلاس عبارت رو به دو عدد و یک عملگر تقسیم می‌کنه
public class ExpressionParser 
{	
	public String toShred(String input) 
	{
	    boolean flag=true;
	    int p1=-1;
	    int p2=-1;
	    char op=' ';

	    for (int x=0; x<input.length() && flag==true; x++)
	    {
	        if(input.charAt(x)=='^')
	        {
	            op='^';
	            int ascii;

	            // عدد اول (سمت چپ)
	            for (int y=x-1; y>=0; y--) 
	            {
	                ascii=input.charAt(y);
	                if (ascii<48 || ascii>57) 
	                {
	                    p1=y+1;
	                    break;
	                }
	                if (y==0) 
	                	p1=0;
	            }

	            // عدد دوم (سمت راست)
	            for (int y=x+1; y<input.length(); y++) 
	            {
	                ascii = input.charAt(y);
	                if (ascii<48 || ascii>57) 
	                {
	                    p2=y-1;
	                    break;
	                }
	                if (y==input.length()-1)
	                    p2=input.length()-1;
	            }
	            flag=false;
	        }

	        if (input.charAt(x)=='*' || input.charAt(x)=='/') 
	        {
	            op=input.charAt(x);
	            int ascii;

	            // عدد اول (سمت چپ)
	            for (int y=x-1; y>=0; y--) 
	            {
	                ascii=input.charAt(y);
	                if (ascii<48 || ascii>57) 
	                {
	                    p1=y+1;
	                    break;
	                }
	                if (y==0) 
	                	p1=0;
	            }

	            // عدد دوم (سمت راست)
	            for (int y=x+1; y<input.length(); y++) 
	            {
	                ascii=input.charAt(y);
	                if (ascii<48 || ascii>57) 
	                {
	                    p2=y-1;
	                    break;
	                }
	                if (y==input.length()-1)
	                    p2=input.length()-1;
	            }
	            flag=false;
	        }

	        if (input.charAt(x)=='!')
	        {
	            op='!';
	            int ascii;

	            // فقط عدد سمت چپ مهمه
	            for (int y=x-1; y>=0; y--)
	            {
	                ascii = input.charAt(y);
	                if (ascii<48 || ascii>57)
	                {
	                    p1=y+1;
	                    break;
	                }
	                if (y==0) 
	                	p1=0;
	            }
	            p2=x; // تا خود علامت فاکتوریل
	            flag=false;
	        }
	    }

	    if (flag) 
	    {
	        for (int x=0; x<input.length() && flag; x++) 
	        {
	            if (input.charAt(x)=='+' || input.charAt(x)=='-') 
	            {
	                op=input.charAt(x);
	                int ascii;

	                // عدد اول (سمت چپ)
	                for (int y=x-1; y>=0; y--) 
	                {
	                    ascii = input.charAt(y);
	                    if (ascii<48 || ascii>57) 
	                    {
	                        p1=y+1;
	                        break;
	                    }
	                    if (y==0) 
	                    	p1=0;
	                }

	                // عدد دوم (سمت راست)
	                for (int y=x+1; y<input.length(); y++) 
	                {
	                    ascii=input.charAt(y);
	                    if (ascii<48 || ascii>57) 
	                    {
	                        p2=y-1;
	                        break;
	                    }
	                    if (y==input.length()-1) 
	                        p2=input.length()-1;
	                }
	                flag=false;
	            }
	        }
	    }

	    String result;
	    if (!flag && p1!=-1 && p2!=-1) 
	    {
	        result=input.substring(p1, p2+1); // عدد و عملگر
	    } 
	    else 
	    {
	        result="ERROR";
	    }

	    return result;
	}

}
