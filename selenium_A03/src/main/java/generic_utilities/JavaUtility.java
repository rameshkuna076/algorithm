package generic_utilities;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;


public class JavaUtility {
	


		public int randomNumber()
		{
			Random random=new Random();
			int randomInt=random.nextInt(1000);
			return randomInt;
			
		}
		
		public int randomphonedNumber()
		{
			Random random=new Random();
			int randomphn=random.nextInt(1000000000);
			return randomphn;
			
		}
	
		
		public String getSystemDate()
		{
			Date date=new Date();
			SimpleDateFormat sm=new SimpleDateFormat("dd-MM-yyyy");
			return sm.format(date);
		}
		
		public String getParticularDate(int reqNextNumOfDays) {
			Date date=new Date();
			SimpleDateFormat sm=new SimpleDateFormat("dd-MM-yyyy");
			Calendar cal=sm.getCalendar();
			cal.add(Calendar.DAY_OF_MONTH, reqNextNumOfDays);
			String reqDate=sm.format(cal.getTime());
			return reqDate;
			
		}
	}


