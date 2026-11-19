package com.matin.calculator.backend;

public class CalculationInput 
{//یوآی پوجو رو میسازه و بعدش تصمیم گیری میشه چیکار باید بشه. اونم مربوط به OperationProcessor هستش

	private String Input;
	private String Num1;
	private String Num2;
	private char Operation;
	private String Output;
	//*********************************************************************************\\

	public CalculationInput()
	{
		this.Input="0";
		this.Num1="0";
		this.Num2="0";
		this.Output="0";
	}

	public CalculationInput(CalculationInput A)
	{
		this.Input=A.Input;
		this.Num1=A.Num1;
		this.Num2=A.Num2;
		this.Operation=A.Operation;
		this.Output=A.Output;
	}

	//*********************************************************************************\\

	public void SetInput(String Input)
	{
		this.Input=Input;
	}
	
	public void SetNum1(String Num1)
	{
		this.Num1=Num1;
	}

	public void SetNum2(String Num2)
	{
		this.Num2=Num2;
	}

	public void SetOperation(char Operation)
	{
		this.Operation=Operation;
	}

	public void SetOutput(String Output)
	{
		this.Output=Output;
	}
	
	//****************************************************************************\\

	public String GetInput()
	{
		return this.Input;
	}	
	
	public String GetNum1()
	{
		return this.Num1;
	}

	public String GetNum2()
	{
		return this.Num2;
	}

	public char GetOperation()
	{
		return this.Operation;
	}

	public String GetOutput()
	{
		return this.Output;
	}
}
