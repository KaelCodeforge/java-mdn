import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class GregorianCalendarJob039 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static GregorianCalendar utc() {
        GregorianCalendar cal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        cal.clear();
        return cal;
    }

    static String ymd(GregorianCalendar cal) {
        return cal.get(Calendar.YEAR) + "-" + (cal.get(Calendar.MONTH) + 1) + "-" + cal.get(Calendar.DAY_OF_MONTH);
    }

    static class ExposedCalendar extends GregorianCalendar {
        ExposedCalendar() {
            super(TimeZone.getTimeZone("UTC"), Locale.US);
        }

        void computeFieldsNow() {
            computeFields();
        }

        void computeTimeNow() {
            computeTime();
        }
    }

    public static void main(String[] args) {
        section("class-overview");
        GregorianCalendar overview = utc();
        overview.set(2024, Calendar.FEBRUARY, 29, 12, 30, 0);
        System.out.println("字段 -> " + overview.get(Calendar.YEAR) + "-" + (overview.get(Calendar.MONTH) + 1) + "-"
                + overview.get(Calendar.DAY_OF_MONTH) + " " + overview.get(Calendar.HOUR_OF_DAY) + ":"
                + overview.get(Calendar.MINUTE));
        System.out.println("getCalendarType() -> " + overview.getCalendarType());
        System.out.println("getGregorianChange() 毫秒值 -> " + overview.getGregorianChange().getTime());

        section("AD-basic");
        GregorianCalendar adCal = utc();
        adCal.set(Calendar.ERA, GregorianCalendar.AD);
        adCal.set(Calendar.YEAR, 2024);
        System.out.println("GregorianCalendar.AD -> " + GregorianCalendar.AD + "；Calendar.ERA 字段编号 -> " + Calendar.ERA);
        System.out.println("ERA 设为 AD 后 get(Calendar.ERA) -> " + adCal.get(Calendar.ERA));

        section("BC-basic");
        GregorianCalendar bcCal = utc();
        bcCal.set(Calendar.ERA, GregorianCalendar.BC);
        bcCal.set(Calendar.YEAR, 44);
        System.out.println("GregorianCalendar.BC -> " + GregorianCalendar.BC + "；Calendar.ERA 字段编号 -> " + Calendar.ERA);
        System.out.println("ERA 设为 BC 后 get(Calendar.ERA) -> " + bcCal.get(Calendar.ERA) + "，YEAR -> " + bcCal.get(Calendar.YEAR));

        section("constructors-basic");
        GregorianCalendar fixedDate = new GregorianCalendar(2024, Calendar.FEBRUARY, 29);
        System.out.println("3 参构造 -> " + plain(fixedDate));
        GregorianCalendar fixedTime = new GregorianCalendar(2024, Calendar.MARCH, 1, 8, 15);
        System.out.println("5 参构造 -> " + plain(fixedTime));
        GregorianCalendar fixedSecond = new GregorianCalendar(2024, Calendar.MARCH, 1, 8, 15, 30);
        System.out.println("6 参构造 -> " + plain(fixedSecond));

        section("constructors-zone-locale");
        GregorianCalendar defaultCal = new GregorianCalendar();
        System.out.println("无参构造默认时区与 TimeZone.getDefault() 一致 -> "
                + defaultCal.getTimeZone().getID().equals(TimeZone.getDefault().getID()));
        GregorianCalendar zoned = new GregorianCalendar(TimeZone.getTimeZone("Asia/Tokyo"), Locale.JAPAN);
        System.out.println("(TimeZone, Locale) 构造的时区 -> " + zoned.getTimeZone().getID());

        section("add-basic");
        GregorianCalendar addCal = utc();
        addCal.set(2024, Calendar.JANUARY, 31);
        addCal.add(Calendar.DAY_OF_MONTH, 1);
        System.out.println("2024-01-31 加 1 天 -> " + ymd(addCal));
        addCal.clear();
        addCal.set(2024, Calendar.JANUARY, 31);
        addCal.add(Calendar.MONTH, 1);
        System.out.println("2024-01-31 加 1 个月 -> " + ymd(addCal));
        addCal.clear();
        addCal.set(2024, Calendar.FEBRUARY, 29);
        addCal.add(Calendar.YEAR, -1);
        System.out.println("2024-02-29 减 1 年 -> " + ymd(addCal));

        section("add-exception");
        try {
            utc().add(Calendar.ZONE_OFFSET, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("add(ZONE_OFFSET, 1) 抛 -> " + e.getClass().getName());
        }
        try {
            utc().add(Calendar.DST_OFFSET, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("add(DST_OFFSET, 1) 抛 -> " + e.getClass().getName());
        }

        section("clone-basic");
        GregorianCalendar original = utc();
        original.set(2024, Calendar.JUNE, 15, 10, 30, 0);
        GregorianCalendar copy = (GregorianCalendar) original.clone();
        System.out.println("clone 后 == 原对象 -> " + (copy == original) + "，equals -> " + copy.equals(original));
        copy.add(Calendar.DAY_OF_MONTH, 1);
        System.out.println("修改副本后 原对象 -> " + ymd(original) + "，副本 -> " + ymd(copy));

        section("computeFields-basic");
        ExposedCalendar fieldsCal = new ExposedCalendar();
        fieldsCal.setTimeInMillis(0L);
        fieldsCal.computeFieldsNow();
        System.out.println("从毫秒 0 计算字段 -> " + fieldsCal.get(Calendar.YEAR) + "-"
                + (fieldsCal.get(Calendar.MONTH) + 1) + "-" + fieldsCal.get(Calendar.DAY_OF_MONTH) + " "
                + fieldsCal.get(Calendar.HOUR_OF_DAY) + ":" + fieldsCal.get(Calendar.MINUTE));

        section("computeTime-basic");
        ExposedCalendar timeCal = new ExposedCalendar();
        timeCal.clear();
        timeCal.set(1970, Calendar.JANUARY, 1, 0, 0, 0);
        timeCal.computeTimeNow();
        System.out.println("1970-01-01 00:00:00 UTC 的毫秒值 -> " + timeCal.getTimeInMillis());

        section("computeTime-invalid");
        ExposedCalendar badTime = new ExposedCalendar();
        badTime.setLenient(false);
        badTime.clear();
        badTime.set(2024, Calendar.FEBRUARY, 30);
        try {
            badTime.computeTimeNow();
        } catch (IllegalArgumentException e) {
            System.out.println("非宽松模式非法字段 -> " + e.getClass().getName() + ": " + e.getMessage());
        }

        section("equals-basic");
        GregorianCalendar eqA = utc();
        eqA.set(2024, Calendar.MARCH, 1, 12, 0, 0);
        GregorianCalendar eqB = utc();
        eqB.set(2024, Calendar.MARCH, 1, 12, 0, 0);
        GregorianCalendar eqC = utc();
        eqC.set(2024, Calendar.MARCH, 2, 12, 0, 0);
        GregorianCalendar eqD = utc();
        eqD.set(2024, Calendar.MARCH, 1, 12, 0, 0);
        eqD.setGregorianChange(new Date(Long.MIN_VALUE));
        System.out.println("同一时刻、同一参数 -> " + eqA.equals(eqB));
        System.out.println("日期不同 -> " + eqA.equals(eqC));
        System.out.println("改历日期不同 -> " + eqA.equals(eqD));
        System.out.println("与非 GregorianCalendar 比较 -> " + eqA.equals("2024-03-01"));

        section("from-basic");
        ZonedDateTime zdt = ZonedDateTime.of(2024, 1, 31, 10, 30, 0, 0, ZoneId.of("Asia/Tokyo"));
        GregorianCalendar fromCal = GregorianCalendar.from(zdt);
        System.out.println("毫秒时刻一致 -> " + (fromCal.getTimeInMillis() == zdt.toInstant().toEpochMilli()));
        System.out.println("时区 -> " + fromCal.getTimeZone().getID());
        System.out.println("FirstDayOfWeek 为 MONDAY -> " + (fromCal.getFirstDayOfWeek() == Calendar.MONDAY)
                + "，MinimalDaysInFirstWeek -> " + fromCal.getMinimalDaysInFirstWeek());
        System.out.println("改历日期为 Long.MIN_VALUE（纯公历）-> "
                + (fromCal.getGregorianChange().getTime() == Long.MIN_VALUE));

        section("from-exception");
        try {
            GregorianCalendar.from(null);
        } catch (NullPointerException e) {
            System.out.println("传入 null -> " + e.getClass().getName());
        }
        try {
            GregorianCalendar.from(ZonedDateTime.of(999999999, 12, 31, 23, 59, 59, 0, ZoneId.of("UTC")));
        } catch (IllegalArgumentException e) {
            System.out.println("超出范围 -> " + e.getClass().getName());
        }

        section("getActualMaximum-basic");
        GregorianCalendar maxCal = utc();
        maxCal.set(2004, Calendar.FEBRUARY, 1);
        System.out.println("2004 年 2 月 DAY_OF_MONTH 实际上限 -> " + maxCal.getActualMaximum(Calendar.DAY_OF_MONTH));
        maxCal.clear();
        maxCal.set(2005, Calendar.FEBRUARY, 1);
        System.out.println("2005 年 2 月 DAY_OF_MONTH 实际上限 -> " + maxCal.getActualMaximum(Calendar.DAY_OF_MONTH));
        System.out.println("MONTH 实际上限 -> " + maxCal.getActualMaximum(Calendar.MONTH));

        section("getActualMinimum-basic");
        GregorianCalendar minRef = utc();
        minRef.set(1970, Calendar.JANUARY, 10, 0, 0, 0);
        Date cutover = minRef.getTime();
        GregorianCalendar minCal = utc();
        minCal.setGregorianChange(cutover);
        minCal.set(1970, Calendar.JANUARY, 20, 0, 0, 0);
        System.out.println("改历当月 DAY_OF_MONTH 实际最小值 -> " + minCal.getActualMinimum(Calendar.DAY_OF_MONTH));
        System.out.println("getMinimum(DAY_OF_MONTH) -> " + minCal.getMinimum(Calendar.DAY_OF_MONTH));

        section("getCalendarType-basic");
        GregorianCalendar typeCal = utc();
        System.out.println("getCalendarType() -> " + typeCal.getCalendarType());
        System.out.println("等于 \"gregory\" -> " + "gregory".equals(typeCal.getCalendarType()));

        section("getGreatestMinimum-basic");
        GregorianCalendar greatestCal = utc();
        System.out.println("DAY_OF_MONTH getGreatestMinimum -> " + greatestCal.getGreatestMinimum(Calendar.DAY_OF_MONTH)
                + "，getMinimum -> " + greatestCal.getMinimum(Calendar.DAY_OF_MONTH));
        System.out.println("MONTH getGreatestMinimum -> " + greatestCal.getGreatestMinimum(Calendar.MONTH)
                + "，getMinimum -> " + greatestCal.getMinimum(Calendar.MONTH));

        section("getGregorianChange-basic");
        GregorianCalendar changeCal = utc();
        System.out.println("默认改历日期毫秒值 -> " + changeCal.getGregorianChange().getTime());
        changeCal.setGregorianChange(new Date(Long.MIN_VALUE));
        System.out.println("设为 Long.MIN_VALUE 后 -> " + changeCal.getGregorianChange().getTime() + "（纯公历）");
        changeCal.setGregorianChange(new Date(Long.MAX_VALUE));
        System.out.println("设为 Long.MAX_VALUE 后 -> " + changeCal.getGregorianChange().getTime() + "（纯儒略历）");
        Date returned = changeCal.getGregorianChange();
        returned.setTime(0L);
        System.out.println("修改返回的 Date 后日历仍为 -> " + changeCal.getGregorianChange().getTime());

        section("getLeastMaximum-basic");
        GregorianCalendar leastCal = utc();
        leastCal.set(2024, Calendar.FEBRUARY, 1);
        System.out.println("DAY_OF_MONTH getLeastMaximum -> " + leastCal.getLeastMaximum(Calendar.DAY_OF_MONTH)
                + "，当前 getActualMaximum -> " + leastCal.getActualMaximum(Calendar.DAY_OF_MONTH));
        System.out.println("MONTH getLeastMaximum -> " + leastCal.getLeastMaximum(Calendar.MONTH));
        System.out.println("WEEK_OF_YEAR getLeastMaximum -> " + leastCal.getLeastMaximum(Calendar.WEEK_OF_YEAR));

        section("getMaximum-basic");
        GregorianCalendar maxBound = utc();
        System.out.println("DAY_OF_MONTH getMaximum -> " + maxBound.getMaximum(Calendar.DAY_OF_MONTH));
        System.out.println("DAY_OF_YEAR getMaximum -> " + maxBound.getMaximum(Calendar.DAY_OF_YEAR));
        System.out.println("MONTH getMaximum -> " + maxBound.getMaximum(Calendar.MONTH));
        System.out.println("DAY_OF_WEEK getMaximum -> " + maxBound.getMaximum(Calendar.DAY_OF_WEEK));

        section("getMinimum-basic");
        GregorianCalendar minBound = utc();
        System.out.println("DAY_OF_MONTH getMinimum -> " + minBound.getMinimum(Calendar.DAY_OF_MONTH));
        System.out.println("MONTH getMinimum -> " + minBound.getMinimum(Calendar.MONTH));
        System.out.println("YEAR getMinimum -> " + minBound.getMinimum(Calendar.YEAR));
        System.out.println("HOUR_OF_DAY getMinimum -> " + minBound.getMinimum(Calendar.HOUR_OF_DAY));

        section("getTimeZone-basic");
        GregorianCalendar zoneCal = new GregorianCalendar(TimeZone.getTimeZone("Asia/Tokyo"));
        System.out.println("getTimeZone().getID() -> " + zoneCal.getTimeZone().getID());
        zoneCal.setTimeZone(TimeZone.getTimeZone("UTC"));
        System.out.println("setTimeZone 之后 -> " + zoneCal.getTimeZone().getID());

        section("getWeekYear-basic");
        GregorianCalendar weekCal = utc();
        weekCal.setFirstDayOfWeek(Calendar.MONDAY);
        weekCal.setMinimalDaysInFirstWeek(4);
        weekCal.set(1997, Calendar.DECEMBER, 29);
        System.out.println("ISO 兼容设置，1997-12-29 -> YEAR=" + weekCal.get(Calendar.YEAR) + "，week year="
                + weekCal.getWeekYear());
        weekCal.setFirstDayOfWeek(Calendar.SUNDAY);
        weekCal.setMinimalDaysInFirstWeek(4);
        weekCal.clear();
        weekCal.set(1998, Calendar.JANUARY, 1);
        System.out.println("周日起始，1998-01-01 -> YEAR=" + weekCal.get(Calendar.YEAR) + "，week year="
                + weekCal.getWeekYear());

        section("getWeekYear-invalid");
        GregorianCalendar invalidWeek = utc();
        invalidWeek.setLenient(false);
        invalidWeek.set(2024, Calendar.FEBRUARY, 30);
        try {
            invalidWeek.getWeekYear();
        } catch (IllegalArgumentException e) {
            System.out.println("非宽松模式非法字段 -> " + e.getClass().getName() + ": " + e.getMessage());
        }

        section("getWeeksInWeekYear-basic");
        GregorianCalendar weeksCal = utc();
        weeksCal.setFirstDayOfWeek(Calendar.MONDAY);
        weeksCal.setMinimalDaysInFirstWeek(4);
        weeksCal.clear();
        weeksCal.set(2008, Calendar.DECEMBER, 31);
        System.out.println("2008-12-31 week year -> " + weeksCal.getWeekYear());
        System.out.println("getWeeksInWeekYear() -> " + weeksCal.getWeeksInWeekYear());
        System.out.println("getActualMaximum(WEEK_OF_YEAR) -> " + weeksCal.getActualMaximum(Calendar.WEEK_OF_YEAR));

        section("hashCode-basic");
        GregorianCalendar hashA = utc();
        hashA.set(2024, Calendar.MAY, 1, 10, 0, 0);
        GregorianCalendar hashB = utc();
        hashB.set(2024, Calendar.MAY, 1, 10, 0, 0);
        System.out.println("equals -> " + hashA.equals(hashB));
        System.out.println("hashCode 相同 -> " + (hashA.hashCode() == hashB.hashCode()));
        GregorianCalendar hashCopy = (GregorianCalendar) hashA.clone();
        System.out.println("clone 的 hashCode 相同 -> " + (hashCopy.hashCode() == hashA.hashCode()));

        section("isLeapYear-basic");
        GregorianCalendar leapCal = utc();
        System.out.println("2000 -> " + leapCal.isLeapYear(2000));
        System.out.println("1900 -> " + leapCal.isLeapYear(1900));
        System.out.println("2024 -> " + leapCal.isLeapYear(2024));
        System.out.println("2023 -> " + leapCal.isLeapYear(2023));
        System.out.println("1500（改历前按儒略历）-> " + leapCal.isLeapYear(1500));
    }

    static String plain(GregorianCalendar cal) {
        return cal.get(Calendar.YEAR) + "-" + (cal.get(Calendar.MONTH) + 1) + "-" + cal.get(Calendar.DAY_OF_MONTH) + " "
                + cal.get(Calendar.HOUR_OF_DAY) + ":" + cal.get(Calendar.MINUTE) + ":" + cal.get(Calendar.SECOND);
    }
}
