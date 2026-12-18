import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class CalendarJob005Class {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static String ymd(Calendar cal) {
        return cal.get(Calendar.YEAR) + "-" + (cal.get(Calendar.MONTH) + 1) + "-" + cal.get(Calendar.DAY_OF_MONTH);
    }

    public static void main(String[] args) {
        section("Calendar-lenient");
        Calendar lenient = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        lenient.clear();
        lenient.set(Calendar.YEAR, 2024);
        lenient.set(Calendar.MONTH, Calendar.JANUARY);
        lenient.set(Calendar.DAY_OF_MONTH, 32);
        System.out.println("宽松模式：2024 年 1 月 32 日 -> " + ymd(lenient));

        Calendar strict = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        strict.clear();
        strict.setLenient(false);
        strict.set(Calendar.YEAR, 2024);
        strict.set(Calendar.MONTH, Calendar.JANUARY);
        strict.set(Calendar.DAY_OF_MONTH, 32);
        try {
            strict.getTimeInMillis();
        } catch (IllegalArgumentException ex) {
            System.out.println("非宽松模式：1 月 32 日 -> " + ex.getClass().getName());
        }

        section("Calendar-add-roll");
        Calendar cal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        cal.clear();
        cal.set(1999, Calendar.AUGUST, 31);
        cal.add(Calendar.MONTH, 13);
        System.out.println("1999-08-31 add(MONTH, 13) -> " + ymd(cal));

        cal.clear();
        cal.set(1999, Calendar.JANUARY, 31);
        cal.roll(Calendar.MONTH, true);
        System.out.println("1999-01-31 roll(MONTH, true) -> " + ymd(cal));

        cal.clear();
        cal.set(1999, Calendar.JANUARY, 31);
        cal.add(Calendar.MONTH, 1);
        System.out.println("1999-01-31 add(MONTH, 1) -> " + ymd(cal));

        cal.clear();
        cal.set(1999, Calendar.DECEMBER, 31);
        cal.roll(Calendar.MONTH, true);
        System.out.println("1999-12-31 roll(MONTH, true) -> " + ymd(cal));

        cal.clear();
        cal.set(1999, Calendar.DECEMBER, 31);
        cal.add(Calendar.MONTH, 1);
        System.out.println("1999-12-31 add(MONTH, 1) -> " + ymd(cal));

        section("Calendar-set-deferred");
        Calendar deferred = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        deferred.clear();
        deferred.set(1999, Calendar.AUGUST, 31);
        deferred.set(Calendar.MONTH, Calendar.SEPTEMBER);
        System.out.println("set(MONTH, SEPTEMBER) 后再读取，9 月 31 日解析为 " + ymd(deferred));
        Calendar patched = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        patched.clear();
        patched.set(1999, Calendar.AUGUST, 31);
        patched.set(Calendar.MONTH, Calendar.SEPTEMBER);
        patched.set(Calendar.DAY_OF_MONTH, 30);
        System.out.println("随后 set(DAY_OF_MONTH, 30) 再解析 -> " + ymd(patched));
    }
}
