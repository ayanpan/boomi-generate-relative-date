import java.util.GregorianCalendar;
import java.util.Calendar;
import java.text.SimpleDateFormat;

SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");

int offset = offsetDays.trim().toInteger()

Calendar calendar = new GregorianCalendar();
calendar.setTime(sdf.parse(inputDate));
calendar.add(Calendar.DATE, offset);

outputDate = sdf.format(calendar.getTime());