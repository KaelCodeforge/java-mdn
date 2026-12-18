import java.time.Instant;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class CalendarJob009Queries {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class FieldProbe extends GregorianCalendar {
        FieldProbe() {
            super(TimeZone.getTimeZone("UTC"), Locale.US);
        }

        boolean isTimeSetField() {
            return isTimeSet;
        }

        long timeField() {
            return time;
        }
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
        section("isSet-basic");
        Calendar cal = utc();
        cal.clear();
        System.out.println("clear() 后 isSet(YEAR) -> " + cal.isSet(Calendar.YEAR));
        cal.set(Calendar.YEAR, 2024);
        System.out.println("set(YEAR, 2024) 后 isSet(YEAR) -> " + cal.isSet(Calendar.YEAR));
        System.out.println("此时 isSet(MONTH) -> " + cal.isSet(Calendar.MONTH));
        cal.set(2024, Calendar.MARCH, 15);
        cal.get(Calendar.DAY_OF_WEEK);
        System.out.println("get(DAY_OF_WEEK) 触发计算后 isSet(DAY_OF_WEEK) -> " + cal.isSet(Calendar.DAY_OF_WEEK));

        section("isSet-invalid");
        try {
            cal.isSet(-1);
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("isSet(-1) -> " + ex.getClass().getName());
        }

        section("isTimeSet-protected");
        FieldProbe probe = new FieldProbe();
        probe.clear();
        System.out.println("clear() 后 isTimeSet -> " + probe.isTimeSetField());
        probe.set(2024, Calendar.JANUARY, 1);
        System.out.println("只 set 字段后 isTimeSet -> " + probe.isTimeSetField());
        probe.getTimeInMillis();
        System.out.println("getTimeInMillis() 计算过时间后 isTimeSet -> " + probe.isTimeSetField());
        probe.setTimeInMillis(0L);
        System.out.println("setTimeInMillis(0) 后 isTimeSet -> " + probe.isTimeSetField());

        section("time-protected");
        FieldProbe probe2 = new FieldProbe();
        probe2.setTimeInMillis(1704067200000L);
        System.out.println("setTimeInMillis(1704067200000L) 后 time -> " + probe2.timeField());
        probe2.set(Calendar.YEAR, 2025);
        System.out.println("再 set(YEAR, 2025) 后 time 不变 -> " + probe2.timeField());
        System.out.println("此时 isTimeSet -> " + probe2.isTimeSetField());

        section("isWeekDateSupported-basic");
        Calendar gregorian = utc();
        System.out.println("GregorianCalendar.isWeekDateSupported() -> " + gregorian.isWeekDateSupported());
        MinimalCalendar minimal = new MinimalCalendar();
        System.out.println("未覆写该方法的 Calendar 子类 -> " + minimal.isWeekDateSupported());

        section("roll-basic");
        Calendar rollCal = utc();
        rollCal.set(2024, Calendar.JANUARY, 15);
        rollCal.roll(Calendar.DAY_OF_MONTH, 1);
        System.out.println("2024-01-15 roll(DAY_OF_MONTH, 1) -> " + ymd(rollCal));
        rollCal.set(2024, Calendar.JANUARY, 31);
        rollCal.roll(Calendar.DAY_OF_MONTH, 1);
        System.out.println("2024-01-31 roll(DAY_OF_MONTH, 1) 在月内回绕 -> " + ymd(rollCal));
        rollCal.set(2024, Calendar.JANUARY, 31);
        rollCal.roll(Calendar.MONTH, 1);
        System.out.println("2024-01-31 roll(MONTH, 1) 年份不变、日期随月调整 -> " + ymd(rollCal));

        section("roll-boolean");
        Calendar up = utc();
        up.set(2024, Calendar.JANUARY, 31);
        up.roll(Calendar.DAY_OF_MONTH, true);
        System.out.println("2024-01-31 roll(DAY_OF_MONTH, true) -> " + ymd(up));
        Calendar down = utc();
        down.set(2024, Calendar.MARCH, 1);
        down.roll(Calendar.DAY_OF_MONTH, false);
        System.out.println("2024-03-01 roll(DAY_OF_MONTH, false) -> " + ymd(down));
        Calendar hour = utc();
        hour.set(2024, Calendar.JANUARY, 1, 23, 0);
        hour.roll(Calendar.HOUR_OF_DAY, true);
        System.out.println("23 点 roll(HOUR_OF_DAY, true) -> " + hour.get(Calendar.HOUR_OF_DAY) + " 点");

        section("roll-amount-negative");
        Calendar neg = utc();
        neg.set(2024, Calendar.JANUARY, 31);
        neg.roll(Calendar.DAY_OF_MONTH, -1);
        System.out.println("2024-01-31 roll(DAY_OF_MONTH, -1) -> " + ymd(neg));
        Calendar crossed = utc();
        crossed.set(2024, Calendar.JANUARY, 15);
        crossed.roll(Calendar.DAY_OF_MONTH, 20);
        System.out.println("2024-01-15 roll(DAY_OF_MONTH, 20) 月份不变 -> " + ymd(crossed));

        section("toInstant-basic");
        Calendar instCal = utc();
        instCal.setTimeInMillis(0L);
        Instant epoch = instCal.toInstant();
        System.out.println("setTimeInMillis(0) 的 toInstant() -> " + epoch);
        instCal.set(2024, Calendar.MARCH, 15, 1, 2, 3);
        Instant later = instCal.toInstant();
        System.out.println("2024-03-15 01:02:03 UTC -> " + later);
        System.out.println("与 getTimeInMillis() 表示同一时刻 -> "
                + (later.toEpochMilli() == instCal.getTimeInMillis()));

        section("toString-basic");
        Calendar strCal = utc();
        strCal.clear();
        strCal.set(2024, Calendar.MARCH, 15);
        String text = strCal.toString();
        System.out.println("toString() 非 null -> " + (text != null));
        System.out.println("以类名和 [ 开头 -> " + text.startsWith("java.util.GregorianCalendar["));
        System.out.println("包含 YEAR=2024 -> " + text.contains("YEAR=2024"));
        System.out.println("包含 MONTH=2 -> " + text.contains("MONTH=2"));
        System.out.println("以 ] 结尾 -> " + text.endsWith("]"));
        System.out.println("未计算时间时显示 time=? -> " + text.contains("time=?"));
    }
}
