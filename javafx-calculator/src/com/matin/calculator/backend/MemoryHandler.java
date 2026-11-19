package com.matin.calculator.backend;

public class MemoryHandler 
{
	private static String memory="0";

    // پاک کردن حافظه
    public static void memoryClear() 
    {
        memory = "0";
    }

    // خواندن از حافظه
    public static String memoryRecall() 
    {
        return memory;
    }

    // ذخیره ‌سازی مقدار در حافظه
    public static void memoryStore(String value)
    {
        memory = value;
    }

    // افزودن مقدار به حافظه
    public static void memoryAdd(String value)
    {
    	BigInt MemoryOperation= new BigInt(memory, value);
    	memory= MemoryOperation.BigSum(true);
    	System.out.println("Memory= "+memory);
    }

    // کم کردن مقدار از حافظه
    public static void memorySubtract(String value) 
    {
    	BigInt MemoryOperation= new BigInt(memory, value);
    	memory= MemoryOperation.BigSum(false);
    }
    
    public static void memoryMultiply(String value) 
    {
    	BigInt MemoryOperation= new BigInt(memory, value);
    	memory= MemoryOperation.BigMultiple();
    }
    
    public static void memoryDivide(String value) 
    {
    	BigInt MemoryOperation= new BigInt(memory, value);
    	memory= MemoryOperation.BigDivide();
    }
}
