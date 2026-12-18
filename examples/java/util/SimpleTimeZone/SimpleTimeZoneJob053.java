import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

public class SimpleTimeZoneJob053 {

    static final int HOUR = 3600000;

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static Date utc(int year, int month, int day, int hour) {
        Calendar c = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        c.clear();
        c.set(year, month, day, hour, 0, 0);
        return c.getTime();
    }

    static class OtherZone extends TimeZone {
        public int getOffset(int era, int year, int month, int day, int dayOfWeek, int milliseconds) {
            return 0;
        }

        public void setRawOffset(int offsetMillis) {
        }

        public int getRawOffset() {
            return 0;
        }

        public boolean useDaylightTime() {
            return false;
        }

        public boolean inDaylightTime(Date date) {
            return false;
        }
    }

    public static void main(String[] args) {

        section("STANDARD_TIME-mode");
        System.out.println("STANDARD_TIME = " + SimpleTimeZone.STANDARD_TIME);
        SimpleTimeZone standard = new SimpleTimeZone(3600000, "Test/Standard",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR, SimpleTimeZone.STANDARD_TIME,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, SimpleTimeZone.STANDARD_TIME,
            HOUR);
        System.out.println("六月偏移 = " + standard.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
        System.out.println("一月偏移 = " + standard.getOffset(utc(2023, Calendar.JANUARY, 15, 12).getTime()));

        section("constructors-basic");
        SimpleTimeZone noDst = new SimpleTimeZone(-28800000, "Test/NoDst");
        System.out.println("2 参: id=" + noDst.getID() + ", useDaylightTime=" + noDst.useDaylightTime()
            + ", getDSTSavings=" + noDst.getDSTSavings());
        SimpleTimeZone ten = new SimpleTimeZone(-28800000, "Test/Ten",
            Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR);
        System.out.println("10 参: dstSavings=" + ten.getDSTSavings()
            + ", 六月偏移=" + ten.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
        SimpleTimeZone eleven = new SimpleTimeZone(-28800000, "Test/Eleven",
            Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, 1800000);
        System.out.println("11 参: dstSavings=" + eleven.getDSTSavings()
            + ", 六月偏移=" + eleven.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
        SimpleTimeZone thirteen = new SimpleTimeZone(3600000, "Test/Paris",
            Calendar.MARCH, -1, Calendar.SUNDAY, 3600000, SimpleTimeZone.UTC_TIME,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 3600000, SimpleTimeZone.UTC_TIME, HOUR);
        System.out.println("13 参: id=" + thirteen.getID() + ", 六月偏移="
            + thirteen.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));

        section("constructors-invalid");
        try {
            new SimpleTimeZone(0, "BadMonth", 12, 1, 0, 0, 0, 1, 0, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("起始月越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            new SimpleTimeZone(0, "BadSavings",
                Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR, SimpleTimeZone.WALL_TIME,
                Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, SimpleTimeZone.WALL_TIME, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("daylightSavings 为 0: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("UTC_TIME-mode");
        System.out.println("UTC_TIME = " + SimpleTimeZone.UTC_TIME);
        SimpleTimeZone paris = new SimpleTimeZone(3600000, "Europe/Paris",
            Calendar.MARCH, -1, Calendar.SUNDAY, 3600000, SimpleTimeZone.UTC_TIME,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 3600000, SimpleTimeZone.UTC_TIME, HOUR);
        System.out.println("六月偏移 = " + paris.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
        System.out.println("一月偏移 = " + paris.getOffset(utc(2023, Calendar.JANUARY, 15, 12).getTime()));

        section("WALL_TIME-mode");
        System.out.println("WALL_TIME = " + SimpleTimeZone.WALL_TIME);
        SimpleTimeZone la = new SimpleTimeZone(-8 * HOUR, "America/Los_Angeles",
            Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        System.out.println("六月偏移 = " + la.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
        System.out.println("一月偏移 = " + la.getOffset(utc(2023, Calendar.JANUARY, 15, 12).getTime()));

        section("clone-copy");
        SimpleTimeZone original = new SimpleTimeZone(3600000, "Test/Clone",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        SimpleTimeZone copy = (SimpleTimeZone) original.clone();
        System.out.println("equals 相等 = " + copy.equals(original));
        System.out.println("不是同一对象 = " + (copy != original));
        copy.setRawOffset(original.getRawOffset() + HOUR);
        System.out.println("改副本后 原对象 rawOffset=" + original.getRawOffset()
            + ", 副本 rawOffset=" + copy.getRawOffset());

        section("equals-compare");
        SimpleTimeZone base = new SimpleTimeZone(HOUR, "Test/Equals",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        SimpleTimeZone same = new SimpleTimeZone(HOUR, "Test/Equals",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        SimpleTimeZone otherId = new SimpleTimeZone(HOUR, "Test/Other",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        SimpleTimeZone otherRules = new SimpleTimeZone(HOUR, "Test/Equals",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, 1800000);
        System.out.println("ID 与规则都相同 = " + base.equals(same));
        System.out.println("ID 不同 = " + base.equals(otherId) + ", hasSameRules = " + base.hasSameRules(otherId));
        System.out.println("DST 时长不同 = " + base.equals(otherRules));
        System.out.println("非 SimpleTimeZone = " + base.equals(new OtherZone()));

        section("getDSTSavings-values");
        SimpleTimeZone noDstZone = new SimpleTimeZone(0, "Test/NoDst");
        SimpleTimeZone halfHour = new SimpleTimeZone(0, "Test/HalfHour",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, 1800000);
        System.out.println("无夏令时 = " + noDstZone.getDSTSavings());
        System.out.println("夏令时 1800000 = " + halfHour.getDSTSavings());

        section("getOffset-long");
        SimpleTimeZone fixed = new SimpleTimeZone(8 * HOUR, "Test/Fixed");
        System.out.println("固定偏移 = " + fixed.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
        SimpleTimeZone laZone = new SimpleTimeZone(-8 * HOUR, "America/Los_Angeles",
            Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        System.out.println("夏令时期间 = " + laZone.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
        System.out.println("标准时期间 = " + laZone.getOffset(utc(2023, Calendar.JANUARY, 15, 12).getTime()));

        section("getOffset-calendar");
        SimpleTimeZone calZone = new SimpleTimeZone(-8 * HOUR, "America/Los_Angeles",
            Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        System.out.println("AD 夏季 = " + calZone.getOffset(GregorianCalendar.AD, 2023, Calendar.JUNE, 15,
            Calendar.THURSDAY, 12 * HOUR));
        System.out.println("AD 冬季 = " + calZone.getOffset(GregorianCalendar.AD, 2023, Calendar.JANUARY, 15,
            Calendar.SUNDAY, 12 * HOUR));
        System.out.println("BC 纪元 = " + calZone.getOffset(GregorianCalendar.BC, 2023, Calendar.JUNE, 15,
            Calendar.THURSDAY, 12 * HOUR));

        section("getOffset-invalid");
        SimpleTimeZone badZone = new SimpleTimeZone(0, "Test/Invalid",
            Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        try {
            badZone.getOffset(99, 2023, Calendar.JUNE, 15, Calendar.THURSDAY, 12 * HOUR);
        } catch (IllegalArgumentException e) {
            System.out.println("era 非法: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            badZone.getOffset(GregorianCalendar.AD, 2023, 12, 15, Calendar.THURSDAY, 12 * HOUR);
        } catch (IllegalArgumentException e) {
            System.out.println("month 越界: " + e.getClass().getSimpleName());
        }
        try {
            badZone.getOffset(GregorianCalendar.AD, 2023, Calendar.JUNE, 15, 0, 12 * HOUR);
        } catch (IllegalArgumentException e) {
            System.out.println("dayOfWeek 越界: " + e.getClass().getSimpleName());
        }
        try {
            badZone.getOffset(GregorianCalendar.AD, 2023, Calendar.JUNE, 31, Calendar.THURSDAY, 12 * HOUR);
        } catch (IllegalArgumentException e) {
            System.out.println("day 越界: " + e.getClass().getSimpleName());
        }
        try {
            badZone.getOffset(GregorianCalendar.AD, 2023, Calendar.JUNE, 15, Calendar.THURSDAY, 24 * HOUR);
        } catch (IllegalArgumentException e) {
            System.out.println("milliseconds 越界: " + e.getClass().getSimpleName());
        }

        section("getRawOffset-value");
        SimpleTimeZone rawZone = new SimpleTimeZone(8 * HOUR, "Test/Raw");
        System.out.println("初始 rawOffset = " + rawZone.getRawOffset());
        rawZone.setRawOffset(-5 * HOUR);
        System.out.println("修改后 rawOffset = " + rawZone.getRawOffset());

        section("hasSameRules-compare");
        SimpleTimeZone first = new SimpleTimeZone(HOUR, "Test/A",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        SimpleTimeZone second = new SimpleTimeZone(HOUR, "Test/B",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        SimpleTimeZone diffOffset = new SimpleTimeZone(2 * HOUR, "Test/A",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        SimpleTimeZone diffRule = new SimpleTimeZone(HOUR, "Test/A",
            Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        System.out.println("自身 = " + first.hasSameRules(first));
        System.out.println("ID 不同规则相同 = " + first.hasSameRules(second));
        System.out.println("rawOffset 不同 = " + first.hasSameRules(diffOffset));
        System.out.println("起始月不同 = " + first.hasSameRules(diffRule));
        System.out.println("非 SimpleTimeZone = " + first.hasSameRules(new OtherZone()));
        SimpleTimeZone plainA = new SimpleTimeZone(0, "Plain/A");
        SimpleTimeZone plainB = new SimpleTimeZone(0, "Plain/B");
        System.out.println("都不使用夏令时 = " + plainA.hasSameRules(plainB));

        section("hashCode-equal");
        SimpleTimeZone h1 = new SimpleTimeZone(HOUR, "Test/Hash",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        SimpleTimeZone h2 = new SimpleTimeZone(HOUR, "Test/Hash",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        System.out.println("equals=" + h1.equals(h2) + ", hashCode 相等=" + (h1.hashCode() == h2.hashCode()));

        section("inDaylightTime-check");
        SimpleTimeZone dstZone = new SimpleTimeZone(-8 * HOUR, "America/Los_Angeles",
            Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        System.out.println("六月在夏令时 = " + dstZone.inDaylightTime(utc(2023, Calendar.JUNE, 15, 12)));
        System.out.println("一月在夏令时 = " + dstZone.inDaylightTime(utc(2023, Calendar.JANUARY, 15, 12)));
        SimpleTimeZone noDst2 = new SimpleTimeZone(-8 * HOUR, "Test/NoDst");
        System.out.println("无夏令时规则 = " + noDst2.inDaylightTime(utc(2023, Calendar.JUNE, 15, 12)));

        section("observesDaylightTime-check");
        SimpleTimeZone obsDst = new SimpleTimeZone(0, "Test/Dst",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        SimpleTimeZone obsNoDst = new SimpleTimeZone(0, "Test/NoDst");
        System.out.println("有规则 = " + obsDst.observesDaylightTime() + ", 与 useDaylightTime 一致 = "
            + (obsDst.observesDaylightTime() == obsDst.useDaylightTime()));
        System.out.println("无规则 = " + obsNoDst.observesDaylightTime());

        section("setDSTSavings-change");
        SimpleTimeZone setDst = new SimpleTimeZone(0, "Test/SetDST",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        setDst.setDSTSavings(1800000);
        System.out.println("getDSTSavings = " + setDst.getDSTSavings());
        System.out.println("六月偏移 = " + setDst.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
        try {
            setDst.setDSTSavings(0);
        } catch (IllegalArgumentException e) {
            System.out.println("0: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            setDst.setDSTSavings(-1000);
        } catch (IllegalArgumentException e) {
            System.out.println("-1000: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("setEndRule-variants");
        SimpleTimeZone endZone = new SimpleTimeZone(0, "Test/EndRule",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        endZone.setEndRule(Calendar.NOVEMBER, 5, 2 * HOUR);
        System.out.println("固定 11/5: 11/4=" + endZone.inDaylightTime(utc(2023, Calendar.NOVEMBER, 4, 12))
            + ", 11/6=" + endZone.inDaylightTime(utc(2023, Calendar.NOVEMBER, 6, 12)));
        endZone.setEndRule(Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR);
        System.out.println("最后周日: 10/28=" + endZone.inDaylightTime(utc(2023, Calendar.OCTOBER, 28, 12))
            + ", 10/30=" + endZone.inDaylightTime(utc(2023, Calendar.OCTOBER, 30, 12)));
        endZone.setEndRule(Calendar.OCTOBER, 15, Calendar.SUNDAY, 2 * HOUR, true);
        System.out.println("15 日或之后: 10/14=" + endZone.inDaylightTime(utc(2023, Calendar.OCTOBER, 14, 12))
            + ", 10/16=" + endZone.inDaylightTime(utc(2023, Calendar.OCTOBER, 16, 12)));
        endZone.setEndRule(Calendar.OCTOBER, 14, Calendar.SUNDAY, 2 * HOUR, false);
        System.out.println("14 日或之前: 10/7=" + endZone.inDaylightTime(utc(2023, Calendar.OCTOBER, 7, 12))
            + ", 10/9=" + endZone.inDaylightTime(utc(2023, Calendar.OCTOBER, 9, 12)));

        section("setEndRule-invalid");
        SimpleTimeZone badEnd = new SimpleTimeZone(0, "Test/BadEnd",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        try {
            badEnd.setEndRule(12, 1, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("月份越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            badEnd.setEndRule(Calendar.OCTOBER, 1, 25 * HOUR);
        } catch (IllegalArgumentException e) {
            System.out.println("时间越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            badEnd.setEndRule(Calendar.OCTOBER, 32, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("日期越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("setRawOffset-change");
        SimpleTimeZone raw = new SimpleTimeZone(0, "Test/SetRaw");
        System.out.println("修改前 rawOffset=" + raw.getRawOffset()
            + ", getOffset=" + raw.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
        raw.setRawOffset(8 * HOUR);
        System.out.println("修改后 rawOffset=" + raw.getRawOffset()
            + ", getOffset=" + raw.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));

        section("setStartRule-variants");
        SimpleTimeZone startZone = new SimpleTimeZone(0, "Test/StartRule",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        startZone.setStartRule(Calendar.MARCH, 15, 2 * HOUR);
        System.out.println("固定 3/15: 3/14=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 14, 12))
            + ", 3/16=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 16, 12)));
        startZone.setStartRule(Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR);
        System.out.println("1 日或之后: 3/4=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 4, 12))
            + ", 3/6=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 6, 12)));
        startZone.setStartRule(Calendar.MARCH, 15, Calendar.SUNDAY, 2 * HOUR, true);
        System.out.println("15 日或之后: 3/18=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 18, 12))
            + ", 3/20=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 20, 12)));
        startZone.setStartRule(Calendar.MARCH, 15, Calendar.SUNDAY, 2 * HOUR, false);
        System.out.println("15 日或之前: 3/11=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 11, 12))
            + ", 3/13=" + startZone.inDaylightTime(utc(2023, Calendar.MARCH, 13, 12)));

        section("setStartRule-invalid");
        SimpleTimeZone badStart = new SimpleTimeZone(0, "Test/BadStart",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        try {
            badStart.setStartRule(12, 1, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("月份越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            badStart.setStartRule(Calendar.MARCH, 1, -Calendar.SUNDAY, -1);
        } catch (IllegalArgumentException e) {
            System.out.println("时间越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            badStart.setStartRule(Calendar.MARCH, 32, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("日期越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            badStart.setStartRule(Calendar.MARCH, 1, 8, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("星期越界: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("setStartYear-effect");
        SimpleTimeZone yearZone = new SimpleTimeZone(0, "Test/StartYear",
            Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        System.out.println("默认: 2022 六月=" + yearZone.getOffset(utc(2022, Calendar.JUNE, 15, 12).getTime())
            + ", 2023 六月=" + yearZone.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
        yearZone.setStartYear(2023);
        System.out.println("设置 2023: 2022 六月=" + yearZone.getOffset(utc(2022, Calendar.JUNE, 15, 12).getTime())
            + ", 2023 六月=" + yearZone.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));

        section("toString-format");
        SimpleTimeZone stringZone = new SimpleTimeZone(-8 * HOUR, "Test/ToString",
            Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        System.out.println(stringZone.toString());

        section("useDaylightTime-check");
        SimpleTimeZone useZone = new SimpleTimeZone(0, "Test/UseDst");
        System.out.println("初始 = " + useZone.useDaylightTime());
        useZone.setStartRule(Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR);
        System.out.println("仅设起始规则 = " + useZone.useDaylightTime());
        useZone.setEndRule(Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR);
        System.out.println("再设结束规则 = " + useZone.useDaylightTime());

        section("SimpleTimeZone-class-basic");
        SimpleTimeZone pacific = new SimpleTimeZone(-8 * HOUR, "America/Los_Angeles",
            Calendar.APRIL, 1, -Calendar.SUNDAY, 2 * HOUR,
            Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
        System.out.println("rawOffset = " + pacific.getRawOffset());
        System.out.println("六月是否夏令时 = " + pacific.inDaylightTime(utc(2023, Calendar.JUNE, 15, 12)));
        System.out.println("一月是否夏令时 = " + pacific.inDaylightTime(utc(2023, Calendar.JANUARY, 15, 12)));
    }
}
