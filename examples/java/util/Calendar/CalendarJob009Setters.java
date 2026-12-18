import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class CalendarJob009Setters {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class MinimalCalendar extends Calendar {
        MinimalCalendar() {
            super(TimeZone.getTimeZone("UTC"), Locale.US);
        }

        @Override
        protected void computeTime() {
        }

        @Override
        protected void computeFields() {
        }

        @Override
        public void add(int field, int amount) {
        }

        @Override
        public void roll(int field, boolean up) {
        }

        @Override
        public int getMinimum(int field) {
            return 0;
        }

        @Override
        public int getMaximum(int field) {
            return 0;
        }

        @Override
        public int getGreatestMinimum(int field) {
            return 0;
        }

        @Override
        public int getLeastMaximum(int field) {
            return 0;
        }
    }

    static Calendar utc() {
        return new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
    }

    static String ymd(Calendar cal) {
        return cal.get(Calendar.YEAR) + "-" + (cal.get(Calendar.MONTH) + 1) + "-"
                + cal.get(Calendar.DAY_OF_MONTH);
    }

    public static void main(String[] args) {
        section("set-field");
        Calendar fieldCal = utc();
        fieldCal.clear();
        fieldCal.set(Calendar.YEAR, 2024);
        fieldCal.set(Calendar.MONTH, Calendar.MARCH);
        fieldCal.set(Calendar.DAY_OF_MONTH, 15);
        System.out.println("逐字段 set 后 -> " + ymd(fieldCal));
        System.out.println("isSet(DAY_OF_MONTH) -> " + fieldCal.isSet(Calendar.DAY_OF_MONTH));
        fieldCal.set(Calendar.DAY_OF_MONTH, 32);
        System.out.println("set(DAY_OF_MONTH, 32) 原样保存，读取时归一 -> " + ymd(fieldCal));

        section("set-field-invalid");
        try {
            fieldCal.set(-1, 1);
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("set(-1, 1) -> " + ex.getClass().getName());
        }

        section("set-ymd");
        Calendar ymdCal = utc();
        ymdCal.clear();
        ymdCal.set(2024, Calendar.MARCH, 15);
        System.out.println("set(2024, MARCH, 15) 后 isSet(HOUR_OF_DAY) -> " + ymdCal.isSet(Calendar.HOUR_OF_DAY));
        System.out.println("set(2024, MARCH, 15) -> " + ymd(ymdCal));
        ymdCal.set(Calendar.DAY_OF_MONTH, 20);
        ymdCal.set(Calendar.YEAR, 2025);
        System.out.println("再改 DAY_OF_MONTH 与 YEAR，MONTH 保留 -> " + ymd(ymdCal));

        section("set-ymdhm");
        Calendar hmCal = utc();
        hmCal.clear();
        hmCal.set(2024, Calendar.FEBRUARY, 29, 13, 45);
        System.out.println("set(2024, FEBRUARY, 29, 13, 45) -> " + ymd(hmCal) + " "
                + hmCal.get(Calendar.HOUR_OF_DAY) + ":" + hmCal.get(Calendar.MINUTE));
        System.out.println("SECOND 未设置，默认为 " + hmCal.get(Calendar.SECOND));

        section("set-ymdhms");
        Calendar fullCal = utc();
        fullCal.clear();
        fullCal.set(2024, Calendar.FEBRUARY, 29, 13, 45, 30);
        System.out.println("set(2024, FEBRUARY, 29, 13, 45, 30) -> " + ymd(fullCal) + " "
                + fullCal.get(Calendar.HOUR_OF_DAY) + ":" + fullCal.get(Calendar.MINUTE) + ":"
                + fullCal.get(Calendar.SECOND));
        System.out.println("MILLISECOND 未设置，为 " + fullCal.get(Calendar.MILLISECOND));

        section("set-retain-fields");
        Calendar chain = utc();
        chain.clear();
        chain.set(Calendar.YEAR, 2024);
        chain.set(Calendar.MONTH, Calendar.JUNE);
        chain.set(Calendar.DAY_OF_MONTH, 10);
        chain.set(Calendar.HOUR_OF_DAY, 9);
        chain.set(2024, Calendar.MARCH, 15);
        System.out.println("set(year, month, date) 只覆盖三个字段 -> " + ymd(chain));
        System.out.println("原先设的 HOUR_OF_DAY 保留 -> " + chain.get(Calendar.HOUR_OF_DAY));

        section("setFirstDayOfWeek-basic");
        Calendar week = utc();
        System.out.println("默认 firstDayOfWeek -> " + week.getFirstDayOfWeek()
                + "（" + (week.getFirstDayOfWeek() == Calendar.SUNDAY ? "SUNDAY" : "其他") + "）");
        week.setFirstDayOfWeek(Calendar.MONDAY);
        System.out.println("setFirstDayOfWeek(MONDAY) 后 -> " + week.getFirstDayOfWeek());
        System.out.println("与 Calendar.MONDAY 相等 -> " + (week.getFirstDayOfWeek() == Calendar.MONDAY));

        section("setLenient-basic");
        Calendar lenient = utc();
        lenient.clear();
        System.out.println("默认 isLenient() -> " + lenient.isLenient());
        lenient.set(2024, Calendar.DECEMBER, 1);
        lenient.set(Calendar.MONTH, 12);
        System.out.println("宽松模式 MONTH=12 归一为 " + ymd(lenient));
        lenient.setLenient(false);
        System.out.println("setLenient(false) 后 isLenient() -> " + lenient.isLenient());
        lenient.clear();
        lenient.set(2024, Calendar.DECEMBER, 1);
        lenient.set(Calendar.MONTH, 12);
        try {
            lenient.get(Calendar.YEAR);
        } catch (IllegalArgumentException ex) {
            System.out.println("非宽松模式读取越界 MONTH -> " + ex.getClass().getName());
        }

        section("setMinimalDaysInFirstWeek-basic");
        Calendar minDays = utc();
        System.out.println("默认 minimalDaysInFirstWeek -> " + minDays.getMinimalDaysInFirstWeek());
        minDays.setMinimalDaysInFirstWeek(4);
        System.out.println("setMinimalDaysInFirstWeek(4) 后 -> " + minDays.getMinimalDaysInFirstWeek());
        minDays.setMinimalDaysInFirstWeek(7);
        System.out.println("setMinimalDaysInFirstWeek(7) 后 -> " + minDays.getMinimalDaysInFirstWeek());

        section("setTime-basic");
        Calendar timeCal = utc();
        Date date = new Date(1704067200000L);
        timeCal.setTime(date);
        System.out.println("setTime(2024-01-01T00:00:00Z) -> " + ymd(timeCal) + " "
                + timeCal.get(Calendar.HOUR_OF_DAY) + " 点");
        System.out.println("getTimeInMillis() == date.getTime() -> "
                + (timeCal.getTimeInMillis() == date.getTime()));

        section("setTimeInMillis-basic");
        Calendar millisCal = utc();
        millisCal.setTimeInMillis(0L);
        System.out.println("setTimeInMillis(0) -> " + ymd(millisCal) + " "
                + millisCal.get(Calendar.HOUR_OF_DAY) + " 点");
        millisCal.setTimeInMillis(1704067200000L);
        System.out.println("setTimeInMillis(1704067200000) -> " + ymd(millisCal));
        System.out.println("getTime() 返回的 Date -> " + millisCal.getTime().getTime());

        section("setTimeZone-basic");
        Calendar zoneCal = utc();
        zoneCal.setTimeInMillis(0L);
        System.out.println("UTC 下 1970-01-01T00:00:00Z 的小时 -> " + zoneCal.get(Calendar.HOUR_OF_DAY));
        zoneCal.setTimeZone(TimeZone.getTimeZone("GMT+08:00"));
        System.out.println("setTimeZone(GMT+08:00) 后 zone ID -> " + zoneCal.getTimeZone().getID());
        System.out.println("同一时刻的小时 -> " + zoneCal.get(Calendar.HOUR_OF_DAY));
        System.out.println("getTimeInMillis() 不变 -> " + zoneCal.getTimeInMillis());

        section("setWeekDate-basic");
        Calendar weekCal = utc();
        System.out.println("isWeekDateSupported() -> " + weekCal.isWeekDateSupported());
        weekCal.setWeekDate(2024, 1, Calendar.MONDAY);
        System.out.println("setWeekDate(2024, 1, MONDAY) -> " + ymd(weekCal));
        System.out.println("getWeekYear() -> " + weekCal.getWeekYear());
        System.out.println("get(WEEK_OF_YEAR) -> " + weekCal.get(Calendar.WEEK_OF_YEAR));
        System.out.println("get(DAY_OF_WEEK) -> " + weekCal.get(Calendar.DAY_OF_WEEK));
        weekCal.setWeekDate(2024, 1, Calendar.SUNDAY);
        System.out.println("同一周的 SUNDAY -> " + ymd(weekCal));

        section("setWeekDate-unsupported");
        MinimalCalendar minimal = new MinimalCalendar();
        try {
            minimal.setWeekDate(2024, 1, Calendar.MONDAY);
        } catch (UnsupportedOperationException ex) {
            System.out.println("不支持周历的 Calendar -> " + ex.getClass().getName());
        }

        section("setWeekDate-nonlenient");
        Calendar strict = utc();
        strict.setLenient(false);
        try {
            strict.setWeekDate(2024, 60, Calendar.MONDAY);
        } catch (IllegalArgumentException ex) {
            System.out.println("非宽松模式 setWeekDate(2024, 60, MONDAY) -> " + ex.getClass().getName());
        }
    }
}
