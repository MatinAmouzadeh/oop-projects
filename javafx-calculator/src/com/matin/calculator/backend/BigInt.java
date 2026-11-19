package com.matin.calculator.backend;

import java.util.Arrays;

public class BigInt 
{
	private int cA;//اندیس آرایه بدون در نظر گرفتن اندیس علامت
	private int cB;//B[1]=>cB=1
	private int cTempA;
	private int cC;

	//برای هر چهار این قوانین اجرا میشود

	private int A[];
	private int B[];
	private int C[];

	private int TempA[]; //D

	//************************************************************\\

	public BigInt(String Num1, String Num2) 
	{
		int cArray=Math.max(Num1.length(), Num2.length());
		A=CreatArray(Num1, cArray, 1);
		B=CreatArray(Num2, cArray, 2);
		for(int x=1; x<A.length; x++)
		{
			System.out.println("-------------------------");
			System.out.println("A["+x+"]= " + A[x]);
			System.out.println("B["+x+"]= " + B[x]);
			System.out.println("--------------------------");
		}
	}

	public BigInt() 
	{

	}

	//************************************************************\\

	public String BigSum(boolean flagT)
	{	
		if (flagT)
			B[0] = 0;
		else
			B[0] = 1;
		if(cA!=1)
			inverse(A, 1, cA);
		if(cB!=1)
		inverse(B, 1, cB);

		if (A[0] == 1) NegativeArrayCorrection(A, cA);
		if (B[0] == 1) NegativeArrayCorrection(B, cB);

		int Max = setZeroTwoArray(A, cA, B, cB);

		C = new int[Max + 3];

		int carry = 0;
		for (int x = 1; x <= Max; x++)
		{
			int sum = 0;
			sum = A[x] + B[x] + carry;
			C[x] = sum % 10;
			carry = sum / 10;
		}

		cC = Max;
		while (carry > 0)
		{
			cC++;
			C[cC] = carry%10;
			carry = carry/10;
		}

		boolean flag = true;
		for (int x = cC; x >= 1 && flag; x--)
		{
			if (C[x] < 0)
			{
				C[0] = 1;
				flag = false;
				for (int y = 1; y <= cC; y++)
				{
					if (C[y] > 0)
					{
						C[y] = C[y] - 10;
						C[y + 1]++;
					}
					if (C[y] < 0) C[y] *= -1;
				}
				break;
			}
			else if (C[x] > 0)
			{
				C[0] = 0;
				flag = false;
				for (int y = 1; y <= cC; y++)
				{
					if (C[y] < 0)
					{
						C[y] = C[y] + 10;
						C[y + 1]--;
					}
				}
				break;
			}
		}

		while (cC > 1 && C[cC] == 0) cC--;

		inverse(C, 1, cC);

		String output = ArrayToString(C, cC);
		return output;
	}


	public String BigMinus()
	{
		String output=BigSum(false);
		return output;
	}

	public String BigMultiple()
	{
		if (cB>cA) //برای بهینه بودن کد
		{
			Displacement(A, cA, B, cB);
			int temp=cA;
			cA=cB;
			cB=temp;
			// A*B=B*A
		}
		System.out.println("cA= "+ cA);
		if(cA!=1)
			inverse(A, 1, cA);
		if(cB!=1)
		inverse(B, 1, cB);

		// مقداردهی اولیه
		C = new int[cA+cB+5];
		sign(A, B, C); // علامت نتیجه

		for (int i=1; i<=cB; i++) 
		{
			int carry=0;
			for (int j=1; j<=cA; j++) 
			{
				int idx=i+j-1;
				int mul =A[j]*B[i]+C[idx]+carry;
				C[idx]=mul%10;
				carry=mul/10;
			}

			int pos=i+cA;
			while (carry>0) 
			{
				C[pos]+=carry%10;
				carry=carry/10;

				if (C[pos]>=10) 
				{
					C[pos+1]+=C[pos]/10;
					C[pos]=C[pos]%10;
				}
				pos++;
			}
		}

		// حذف صفرهای اضافه از انتها
		cC=cA+cB+2;
		while (cC>1 && C[cC]==0)
			cC--;

		inverse(C, 1, cC);
		String output=ArrayToString(C, cC);
		System.out.println("Output ضرب = " + output);
		return output;
	}

	public String BigPower()
	{
		int Number=Integer.parseInt(ArrayToString(B, cB));
		B=Arrays.copyOf(A, A.length);
		cB=cA;
		System.out.println("cA= " + cA);
		System.out.println("cB= "+ cB);
		for(int x=0; x<=cB; x++)
			System.out.println("B["+x+"]= " + B[x]+"**");

		String Return="";
		if(Number==1)
			return ArrayToString(A, cA);
		else if(Number==0)
			return "1";
		for(int x=1; x<Number; x++)
		{
			Return=BigMultiple();
			A = Arrays.copyOf(C, cC + 1);
			cA = cC;
		}
		for(int x=0; x<cC; x++)
			System.out.println("C["+x+"]= " + C[x]+"**");
		return Return;
	}

	public String BigFactorial(String Num)
	{
		A=CreatArray("1", 1, 1);
		cA=1;

		long n=Long.parseLong(Num);

		for (long i=2; i<=n; i++) 
		{
			String current=String.valueOf(i);
			B=CreatArray(current, current.length(), 2);
			cB=current.length();

			String result=BigMultiple();

			A=CreatArray(result, result.length(), 1);
			cA=result.length();
		}

		return ArrayToString(A, cA);
	}


	public String BigDivide() 
	{ 
		C = new int[cA + cB];
		cC=BigDiv(A, cA, B, cB, C);
		String Div=ArrayToString(C, cC);
		System.out.println("Div= "+ Div);
		
		return "";
	}


	public int BigDiv(int A[], int cA, int B[], int cB, int C[])
	{
		// بیت علامت رو برای آرایه ی سوم حساب میکنه
		sign(A, B, C);
		//مقدار طول مفیدشو صفر میده تا فلن نشون بده آرایه ی سوم خالیه
		int cC=0;
		//استثنا هارو حساب کرده و دور از عملیات اصلی نتیجه رو برمیگرداند
		if (BigCompare(A, cA, B, cB)==-1)
			cC=1;
		else if(BigCompare(A, cA, B, cB)==0)
		{
			C[1]=1;
			cC=1;
		}

		else if(B[1]==0 && cB==1)
			System.out.println("Can't divide by zero");
		//اینجا تازه مشخص میشه کلا شرایط تقسیم با عملیات اصلی رو داره
		else // شرایط تقسیم رو داره
		{
			//بیت علامت آرایه ی اول و دوم رو اصلاح میکنه تا در متد های کمکی به مشکل نخوریم
			if(A[0]==1)
				A[0]=0;
			else if(B[0]==1)
				B[0]=0;
			//دو آرایه کمکی در نظر میگیره تا در عملیات کمک کنن
			int D[]=new int [1000]; //جواب هر بار تفریق=> %
			int cD=0;
			int E[]=new int [1000]; //برای پاس کاری موقع تفریق
			int cE=0;
			
			boolean flag=true;
			int cADiv=cB;
			if (BigCompare(A, cADiv, B, cB)==-1 && cADiv<cA)
				cADiv++;
			while(cADiv<=cA)
			{
				int q=0;
				if(flag==true)
				{
					for(int x=1; x<=cADiv; x++)
					{
						D[x]=A[x];
					}
					cD=cADiv;
					flag=false;
				}
				while(BigCompare(D, cD, B, cB)!=-1)
				{
					cE=BigMinus(D, cD, B, cB, E);
					q++;
					inverse(B, 1, cB);
					if (B[0]==1)
						B[0]=0;
					for(int x=1; x<=cB; x++)
					{
						if(B[x]<0)
							B[x]*=(-1);
					}
					for(int x=1; x<=cD; x++)
					{
						D[x]=E[x];
					}
					cD=cE;
				}

				C[cC+1]=q;
				cC++;
				if(cADiv!=cA)
				{
					if (cD==1 && D[1]==0)
						D[cD]=A[++cADiv];
					else
						D[++cD]=A[++cADiv];
				}
				else
					cADiv++;
			}

		}

		return cC;
	}

	private String BigMod()
	{
		int cC=0;
		if(BigCompare(A, cA, B, cB)==-1)
		{
			Displacement(A, cA, C, cC);
			int temp=cA;
			cA=cC;
			cC=temp;
		}
		else if (BigCompare(A, cA, B, cB)==0)
			cC=1;
		else
		{
			if(A[0]==1)
				A[0]=0;
			else if(B[0]==1)
				B[0]=0;
			int D[]=new int [1000]; //جواب هر بار تفریق=> %
			int cD=0;
			int E[]=new int [1000];
			int cE;

			boolean flag=true;
			int cADiv=cB;
			if (BigCompare(A, cADiv, B, cB)==-1 && cADiv<cA)
				cADiv++;

			while(cADiv<=cA)
			{
				int q=0;
				if(flag==true)
				{
					for(int x=1; x<=cADiv; x++)
					{
						C[x]=A[x];
					}
					cC=cADiv;
					flag=false;
				}
				while(BigCompare(C, cC, B, cB)!=-1)
				{
					cE=BigMinus(C, cC, B, cB, E);
					q++;
					inverse(B, 1, cB);
					if (B[0]==1)
						B[0]=0;
					for(int x=1; x<=cB; x++)
					{
						if(B[x]<0)
							B[x]*=(-1);
					}

					for (int x=0; x<=cC; x++)
					{
						C[x]=E[x];
					}
					cC=cE;

				}

				D[cD+1]=q;
				cD++;

				if(cADiv!=cA)
				{
					if (cC==1 && C[1]==0)
						C[cC]=A[++cADiv];
					else
						C[++cC]=A[++cADiv];
				}
				else
					cADiv++;
			}
		}
		String output = ArrayToString(C, cC);
		return output;
	}

	private int BigCompare(int A[], int cA, int B[], int cB) // بزرگی دو آرایه رو مقایسه میکنه
	{
		if (A[0]>B[0])//A<B
		{
			return -1;
		}
		else if(A[0]==B[0]) //هم علامت
		{
			int p=1;
			if(A[0]==1)
				p=-p;
			if (cA>cB)
				return 1;
			else if (cA<cB)
				return -1;
			else
			{
				int x;
				for (x=1; x<=cA; x++)
				{
					if (A[x]<B[x])
					{
						return (-1)*p;
					}
					else if(A[x]>B[x])
					{
						return (1)*p;
					}
				}
				if (x>cA)
					return 0;
			}
		}
		return 1;
	}

	private int[] CreatArray(String Num, int cArray, int ArrayNum)
	{
		if (Num==null) 
			Num="";
		Num=Num.trim();

		int A[]=new int[cArray+1];
		int x=0;

		if (Num.length()==0) 
		{
			A[0]=0;
			A[1]=0;
			x=1;
		} 
		else 
		{
			if (Num.charAt(0)=='-')
			{
				A[0]=1;
				Num=Num.substring(1);
			} 
			else 
			{
				A[0]=0;
				if (Num.charAt(0)=='+') 
				{ 
					Num=Num.substring(1);
				}
			}
			for (x=1; x<=Num.length() && x<A.length; x++) 
			{
				A[x]=Num.charAt(x-1)-'0';
			}
			x=Math.max(1, Num.length());
		}

		if (ArrayNum==1)
			this.cA=x;
		else if (ArrayNum==2)
			this.cB=x;

		return A;
	}

	private void inverse(int A[], int a, int b) // برعکس میکنه آرایه رو
	{
		if(a!=b)

		{
			int x=a;
			int y=b;

			while (x<y) // جابجا کردن عناصر
			{

				int temp=A[x];
				A[x]=A[y];
				A[y]=temp;

				x++;
				y--;
			}
		}
	}

	private int setZeroTwoArray(int[] A, int cA, int[] B, int cB) 
	{
		int Max;
		if (cA>cB) 
		{
			for (int x=cB+1; x<=cA; x++) 
			{
				if (x<B.length)
					B[x]=0;
			}
			Max=cA;
		} 
		else if (cA<cB) 
		{
			for (int x=cA+1; x<=cB; x++) 
			{
				if (x<A.length)
					A[x]=0;
			}
			Max=cB;
		} 
		else 
		{
			Max=cA;
		}
		return Max;
	}



	private void NegativeArrayCorrection (int A[], int cA) //Set Negative A[x] x++
	{
		for (int x=1; x<=cA; x++)
		{
			A[x]*=(-1);
		}
	}

	private String ArrayToString (int A[], int cA)
	{
		String Return="";
		if(A[0]==1)
			Return+="-";
		for(int x=1; x<=cA; x++)
			Return+= (char)(A[x]+48);
		return Return;
	}

	private void Displacement(int A[], int cA, int C[], int cC) // آرایه ها رو جابه جا میکنه
	{
		int temp;
		for (int x=0; x<A.length; x++) 
		{
			temp=A[x];
			A[x]=C[x];
			C[x]=temp;
		}
	}

	private void sign (int A[], int B[], int C[])
	{
		if (A[0]==B[0])
			C[0]=0;
		else
			C[0]=1;

	}

	private int BigMinus(int A[], int cA, int B[], int cB, int C[])
	{
		if (B[0]==1) // A-B= A+(-B)
			B[0]=0;
		else
			B[0]=1;

		int cC=BigSum(A, cA, B, cB, C);
		return cC;
	}

	private int BigSum(int A[], int cA, int B[], int cB, int C[])
	{

		inverse(A, 1, cA);
		inverse(B, 1, cB);

		if (A[0]==1)
			NegativeArrayCorrection (A, cA);
		if (B[0]==1)
			NegativeArrayCorrection (B, cB);

		int Max = setZeroTwoArray(A, cA, B, cB);

		C = new int[Max + 3];

		int carry = 0;
		for (int x = 1; x <= Max; x++)
		{
			int sum = 0;
			sum = A[x] + B[x] + carry;
			C[x] = sum % 10;
			carry = sum / 10;
		}

		cC = Max;
		while (carry > 0)
		{
			cC++;
			C[cC] = carry%10;
			carry = carry/10;
		}

		boolean flag = true;
		for (int x = cC; x >= 1 && flag; x--)
		{
			if (C[x] < 0)
			{
				C[0] = 1;
				flag = false;
				for (int y = 1; y <= cC; y++)
				{
					if (C[y] > 0)
					{
						C[y] = C[y] - 10;
						C[y + 1]++;
					}
					if (C[y] < 0) C[y] *= -1;
				}
				break;
			}
			else if (C[x] > 0)
			{
				C[0] = 0;
				flag = false;
				for (int y = 1; y <= cC; y++)
				{
					if (C[y] < 0)
					{
						C[y] = C[y] + 10;
						C[y + 1]--;
					}
				}
				break;
			}
		}

		while (cC > 1 && C[cC] == 0) cC--;

		inverse(C, 1, cC);
		return cC;
	}

}