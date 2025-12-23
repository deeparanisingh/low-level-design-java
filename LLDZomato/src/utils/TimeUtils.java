package utils;

import java.util.Calendar;

public class TimeUtils {
    public static String getCurrentTime(){
        Calendar cal = Calendar.getInstance();
        return cal.getTime().toString();
    }
}
