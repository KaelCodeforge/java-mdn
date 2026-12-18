import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class CalendarJob005Builder {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static String ymd(Calendar cal) {
        return cal.get(Calendar.YEAR) + "-" + (cal.get(Calendar.MONTH) + 1) + "-" + cal.get(Calendar.DAY_OF_MONTH);
    }

    static String hms(Calendar cal) {
        return cal.get(Calendar.HOUR_OF_DAY) + ":" + cal.get(Calendar.MINUTE) + ":" + cal.get(Calendar.SECOND)
                + "." + cal.get(Calendar.MILLISECOND);
    }

    public static void main(String[] args) {
        section("builder-setdate");
        Calendar built = new Calendar.Builder()
                .setCalendarType("gregory")
                .setTimeZone(TimeZone.getTimeZone("UTC"))
                .setLocale(Locale.US)
                .setDate(2024, Calendar.JUNE, 15)
                .setTimeOfDay(10, 30, 45, 500)
                .build();
        System.out.println("日历类型 = " + built.getCalendarType());
        System.out.println("日期 = " + ymd(built));
        System.out.println("时间 = " + hms(built));

        section("builder-defaults");
        Calendar defaults = new Calendar.Builder()
                .setCalendarType("gregory")
                .setTimeZone(TimeZone.getTimeZone("UTC"))
                .setLocale(Locale.US)
                .setDate(2024, Calendar.MARCH, 1)
                .build();
        System.out.println("只设日期时的时间 = " + hms(defaults));
        Calendar noFields = new Calendar.Builder()
                .setCalendarType("gregory")
                .setTimeZone(TimeZone.getTimeZone("UTC"))
                .setLocale(Locale.US)
                .build();
        System.out.println("什么字段都不设时 = " + ymd(noFields) + " " + hms(noFields));

        section("builder-iso8601");
        Calendar iso = new Calendar.Builder()
                .setCalendarType("iso8601")
                .setWeekDate(2013, 1, Calendar.MONDAY)
                .build();
        System.out.println("iso8601 2013 年第 1 周的周一 = " + ymd(iso));
        System.out.println("一周第一天 = " + iso.getFirstDayOfWeek() + "（MONDAY = " + Calendar.MONDAY + "）");
        System.out.println("第一周最少天数 = " + iso.getMinimalDaysInFirstWeek());

        section("builder-instant");
        Calendar fromMillis = new Calendar.Builder()
                .setCalendarType("gregory")
                .setTimeZone(TimeZone.getTimeZone("UTC"))
                .setLocale(Locale.US)
                .setInstant(0L)
                .build();
        System.out.println("setInstant(0L) -> " + ymd(fromMillis) + " " + hms(fromMillis));
        Calendar fromDate = new Calendar.Builder()
                .setCalendarType("gregory")
                .setTimeZone(TimeZone.getTimeZone("UTC"))
                .setLocale(Locale.US)
                .setInstant(new Date(86400000L))
                .build();
        System.out.println("setInstant(new Date(86400000L)) -> " + ymd(fromDate));

        section("builder-conflict");
        try {
            new Calendar.Builder()
                    .setCalendarType("gregory")
                    .setDate(2024, Calendar.JUNE, 15)
                    .setInstant(0L);
        } catch (IllegalStateException ex) {
            System.out.println("先设字段再设 instant -> " + ex.getClass().getName());
        }
        try {
            new Calendar.Builder()
                    .setCalendarType("gregory")
                    .setInstant(0L)
                    .set(Calendar.YEAR, 2024);
        } catch (IllegalStateException ex) {
            System.out.println("先设 instant 再设字段 -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }

        section("builder-invalid");
        try {
            new Calendar.Builder().set(Calendar.FIELD_COUNT, 1);
        } catch (IllegalArgumentException ex) {
            System.out.println("set(FIELD_COUNT, 1) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            new Calendar.Builder().setFields(Calendar.YEAR, 2024, Calendar.MONTH);
        } catch (IllegalArgumentException ex) {
            System.out.println("setFields 参数个数为奇数 -> " + ex.getClass().getName());
        }
        try {
            new Calendar.Builder().setWeekDefinition(0, 4);
        } catch (IllegalArgumentException ex) {
            System.out.println("setWeekDefinition(0, 4) -> " + ex.getClass().getName());
        }
        try {
            new Calendar.Builder().setCalendarType("no-such-calendar");
        } catch (IllegalArgumentException ex) {
            System.out.println("未知日历类型 -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            new Calendar.Builder()
                    .setCalendarType("gregory")
                    .setTimeZone(TimeZone.getTimeZone("UTC"))
                    .setLenient(false)
                    .setDate(2024, Calendar.FEBRUARY, 30)
                    .build();
        } catch (IllegalArgumentException ex) {
            System.out.println("非宽松模式下 2024-02-30 -> " + ex.getClass().getName());
        }

        section("builder-weekdef");
        Calendar weekDef = new Calendar.Builder()
                .setCalendarType("gregory")
                .setTimeZone(TimeZone.getTimeZone("UTC"))
                .setLocale(Locale.US)
                .setWeekDefinition(Calendar.MONDAY, 4)
                .setDate(2024, Calendar.JUNE, 15)
                .build();
        System.out.println("一周第一天 = " + weekDef.getFirstDayOfWeek() + "（MONDAY = " + Calendar.MONDAY + "）");
        System.out.println("第一周最少天数 = " + weekDef.getMinimalDaysInFirstWeek());
    }
}
