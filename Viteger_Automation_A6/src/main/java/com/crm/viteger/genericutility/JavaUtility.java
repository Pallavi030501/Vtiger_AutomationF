package com.crm.viteger.genericutility;

import java.time.LocalDateTime;
import java.util.Random;

public class JavaUtility 
{
	/**
	 * This method will return current system date and time in string format
	 * @return
	 */
	public String getSystemDateAndTime()
	{
		return LocalDateTime.now().toString().replace(":", "-");
	}
	/**
	 * This method will return number within 1000
	 * @return
	 */
	public int getRandomNumber()
	{
		Random ran= new Random();
		return ran.nextInt(1000);
	}

}
