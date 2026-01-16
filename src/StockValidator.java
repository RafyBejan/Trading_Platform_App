import java.util.Calendar;


public class StockValidator extends TradeValidator {
    
    @Override
    protected boolean validateTradingHours() {
        Calendar cal = Calendar.getInstance();
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        
       
        boolean isWeekday = (dayOfWeek >= Calendar.MONDAY && dayOfWeek <= Calendar.FRIDAY);
        boolean isTradingHour = (hour >= 9 && hour < 18);
        
        return isWeekday && isTradingHour;
    }
}
