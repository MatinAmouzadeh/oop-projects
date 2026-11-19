package com.matin.calculator.backend;

public class ExpressionEvaluator //این کلاس علامت و تیکه ها رو هماهنگ کرده و تصمیم میگیره دقیقا باید چی بشه و نتیجه رو روی پوجو ست میکنه
{	
	public ExpressionEvaluator(CalculationInput A)
	{
		ExpressionParser expressionParser= new ExpressionParser();
		String input=expressionParser.toShred(A.GetInput());

		SetPOJO(input, A);
	}

	//********************************************************\\

	private void SetPOJO(String Input, CalculationInput A)
	{
		int Ascii;
		String Num1 = "";
		String Num2 = "";
		boolean flagNum1 = true; // یعنی هنوز در عدد اولیم

		for (int x = 0; x < Input.length(); x++)
		{
			Ascii = Input.charAt(x);

			// اگر کاراکتر عدد یا نقطه بود:
			if ((Ascii >= 48 && Ascii <= 57) || Input.charAt(x) == '.')
			{
				if (flagNum1)
					Num1 += Input.charAt(x);
				else
					Num2 += Input.charAt(x);
			}
			// اگر کاراکتر عملگر بود:
			else if (Input.charAt(x)=='+' || Input.charAt(x)=='-' || 
					Input.charAt(x)=='*' || Input.charAt(x)=='/' || Input.charAt(x)=='÷' || Input.charAt(x)=='^' || Input.charAt(x)=='!')
			{
				A.SetOperation(Input.charAt(x));
				flagNum1 = false; // از اینجا به بعد عدد دومه
			}
		}

		// حالا مقدارها رو توی POJO قرار بده
		A.SetNum1(Num1);
		A.SetNum2(Num2);

		System.out.println("Num1 ExpressionEvaluator = " + A.GetNum1());
		System.out.println("Num2 ExpressionEvaluator = " + A.GetNum2());
		System.out.println("Operation ExpressionEvaluator = " + A.GetOperation());

		CallOperation(A);

		if(!A.GetInput().equals(Input))
		{
			A.SetInput(A.GetInput().replace(Input, A.GetOutput()));
			ExpressionEvaluator SendInput= new ExpressionEvaluator(A);
		}
	}


	private void CallOperation(CalculationInput A)
	{
		if(A.GetOperation()=='!' )
		{
			BigInt OperationBigInt =new BigInt();
			if(A.GetOperation()=='!')
				A.SetOutput(OperationBigInt.BigFactorial(A.GetNum1()));
			
		}
		else
		{
			BigInt OperationBigInt =new BigInt(A.GetNum1(), A.GetNum2());
			if(A.GetOperation()=='+')
				A.SetOutput(OperationBigInt.BigSum(true));
			else if (A.GetOperation()=='-')
				A.SetOutput(OperationBigInt.BigMinus());
			else if (A.GetOperation()=='*')
				A.SetOutput(OperationBigInt.BigMultiple());
			else if (A.GetOperation()=='^')
				A.SetOutput(OperationBigInt.BigPower());
			else if (A.GetOperation()=='/')
				A.SetOutput(OperationBigInt.BigDivide());
		}


	}

}
