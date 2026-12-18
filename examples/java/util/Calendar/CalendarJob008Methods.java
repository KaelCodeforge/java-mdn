import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

public class CalendarJob008Methods {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("getActualMinimum-basic");
        Calendar minCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        minCal.clear();
        minCal.set(2024, Calendar.JUNE, 1);
        System.out.println("DAY_OF_MONTH 实际最小值 = " + minCal.getActualMinimum(Calendar.DAY_OF_MONTH));
        System.out.println("MONTH 实际最小值 = " + minCal.getActualMinimum(Calendar.MONTH));
        System.out.println("getMinimum(DAY_OF_MONTH) = " + minCal.getMinimum(Calendar.DAY_OF_MONTH));
        try {
            minCal.getActualMinimum(-1);
        } catch (RuntimeException e) {
            System.out.println("非法字段 -> " + e.getClass().getSimpleName());
        }

        section("getAvailableCalendarTypes-basic");
        Set<String> types = Calendar.getAvailableCalendarTypes();
        System.out.println("包含 gregory = " + types.contains("gregory"));
        System.out.println("包含别名 gregorian = " + types.contains("gregorian"));
        try {
            types.add("custom");
        } catch (UnsupportedOperationException e) {
            System.out.println("集合不可修改 -> " + e.getClass().getSimpleName());
        }

        section("getAvailableLocales-basic");
        Locale[] locales = Calendar.getAvailableLocales();
        System.out.println("数量大于 0 = " + (locales.length > 0));
        System.out.println("包含 Locale.US = " + Arrays.asList(locales).contains(Locale.US));
        Calendar usCalendar = Calendar.getInstance(Locale.US);
        System.out.println("Calendar.getInstance(Locale.US) 非空 = " + (usCalendar != null));

        section("getCalendarType-basic");
        Calendar calendarTypeCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        System.out.println("GregorianCalendar -> " + calendarTypeCal.getCalendarType());
        Calendar buddhistCal = Calendar.getInstance(Locale.forLanguageTag("th-TH-u-ca-buddhist"));
        System.out.println("佛历语境 -> " + buddhistCal.getCalendarType());

        section("getDisplayName-basic");
        Calendar nameCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        nameCal.clear();
        nameCal.set(2005, Calendar.JANUARY, 1);
        System.out.println("MONTH LONG_FORMAT = " + nameCal.getDisplayName(Calendar.MONTH, Calendar.LONG_FORMAT, Locale.US));
        System.out.println("MONTH SHORT_FORMAT = " + nameCal.getDisplayName(Calendar.MONTH, Calendar.SHORT_FORMAT, Locale.US));
        System.out.println("MONTH SHORT_STANDALONE = " + nameCal.getDisplayName(Calendar.MONTH, Calendar.SHORT_STANDALONE, Locale.US));
        System.out.println("MONTH NARROW_FORMAT = " + nameCal.getDisplayName(Calendar.MONTH, Calendar.NARROW_FORMAT, Locale.US));
        System.out.println("DAY_OF_WEEK LONG_FORMAT = " + nameCal.getDisplayName(Calendar.DAY_OF_WEEK, Calendar.LONG_FORMAT, Locale.US));
        System.out.println("DAY_OF_MONTH = " + nameCal.getDisplayName(Calendar.DAY_OF_MONTH, Calendar.LONG_FORMAT, Locale.US));
        try {
            nameCal.getDisplayName(Calendar.MONTH, 999, Locale.US);
        } catch (IllegalArgumentException e) {
            System.out.println("非法 style -> " + e.getClass().getSimpleName());
        }
        try {
            nameCal.getDisplayName(Calendar.MONTH, Calendar.LONG_FORMAT, null);
        } catch (NullPointerException e) {
            System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
        }

        section("getDisplayNames-basic");
        Calendar namesCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        Map<String, Integer> shortMonths = namesCal.getDisplayNames(Calendar.MONTH, Calendar.SHORT_FORMAT, Locale.US);
        System.out.println("短月份数量 = " + shortMonths.size());
        System.out.println("Jan -> " + shortMonths.get("Jan") + ", Dec -> " + shortMonths.get("Dec"));
        Map<String, Integer> longMonths = namesCal.getDisplayNames(Calendar.MONTH, Calendar.LONG_FORMAT, Locale.US);
        System.out.println("January -> " + longMonths.get("January"));
        Map<String, Integer> allMonths = namesCal.getDisplayNames(Calendar.MONTH, Calendar.ALL_STYLES, Locale.US);
        System.out.println("ALL_STYLES 数量 = " + allMonths.size()
                + ", 含 Jan = " + allMonths.containsKey("Jan")
                + ", 含 January = " + allMonths.containsKey("January"));
        System.out.println("DAY_OF_MONTH = " + namesCal.getDisplayNames(Calendar.DAY_OF_MONTH, Calendar.ALL_STYLES, Locale.US));
        try {
            namesCal.getDisplayNames(Calendar.MONTH, 999, Locale.US);
        } catch (IllegalArgumentException e) {
            System.out.println("非法 style -> " + e.getClass().getSimpleName());
        }
        try {
            namesCal.getDisplayNames(Calendar.MONTH, Calendar.LONG_FORMAT, null);
        } catch (NullPointerException e) {
            System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
        }

        section("getFirstDayOfWeek-basic");
        Calendar weekCal = Calendar.getInstance(Locale.US);
        System.out.println("US 首日为 SUNDAY = " + (weekCal.getFirstDayOfWeek() == Calendar.SUNDAY));
        Calendar frCal = Calendar.getInstance(Locale.FRANCE);
        System.out.println("France 首日为 MONDAY = " + (frCal.getFirstDayOfWeek() == Calendar.MONDAY));
        weekCal.setFirstDayOfWeek(Calendar.MONDAY);
        System.out.println("setFirstDayOfWeek(MONDAY) 后 = " + (weekCal.getFirstDayOfWeek() == Calendar.MONDAY));

        section("getGreatestMinimum-basic");
        Calendar greatestMinCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        System.out.println("DAY_OF_MONTH greatestMinimum = " + greatestMinCal.getGreatestMinimum(Calendar.DAY_OF_MONTH));
        System.out.println("DAY_OF_YEAR greatestMinimum = " + greatestMinCal.getGreatestMinimum(Calendar.DAY_OF_YEAR));
        System.out.println("WEEK_OF_YEAR greatestMinimum = " + greatestMinCal.getGreatestMinimum(Calendar.WEEK_OF_YEAR));
        System.out.println("MONTH greatestMinimum = " + greatestMinCal.getGreatestMinimum(Calendar.MONTH));
        try {
            greatestMinCal.getGreatestMinimum(-1);
        } catch (RuntimeException e) {
            System.out.println("非法字段 -> " + e.getClass().getSimpleName());
        }

        section("getInstance-basic");
        TimeZone savedZone = TimeZone.getDefault();
        Locale savedLocale = Locale.getDefault(Locale.Category.FORMAT);
        try {
            TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
            Locale.setDefault(Locale.Category.FORMAT, Locale.US);
            Calendar defaultCal = Calendar.getInstance();
            System.out.println("无参重载类型 = " + defaultCal.getCalendarType());
            System.out.println("无参重载时区 = " + defaultCal.getTimeZone().getID());
            System.out.println("无参重载首日为 SUNDAY = " + (defaultCal.getFirstDayOfWeek() == Calendar.SUNDAY));
        } finally {
            TimeZone.setDefault(savedZone);
            Locale.setDefault(Locale.Category.FORMAT, savedLocale);
        }
        Calendar tokyo = Calendar.getInstance(TimeZone.getTimeZone("Asia/Tokyo"), Locale.FRANCE);
        System.out.println("指定时区与地区 = " + tokyo.getTimeZone().getID() + " / " + tokyo.getCalendarType());
        System.out.println("France 首日为 MONDAY = " + (tokyo.getFirstDayOfWeek() == Calendar.MONDAY));
        Calendar localeOnly = Calendar.getInstance(Locale.US);
        System.out.println("仅指定地区沿用默认时区 = " + localeOnly.getTimeZone().getID().equals(TimeZone.getDefault().getID()));
        Calendar zoneOnly = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        System.out.println("仅指定时区沿用默认地区首日 = "
                + (zoneOnly.getFirstDayOfWeek() == Calendar.getInstance(Locale.getDefault()).getFirstDayOfWeek()));

        section("getLeastMaximum-basic");
        Calendar leastMaxCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        System.out.println("DAY_OF_MONTH leastMaximum = " + leastMaxCal.getLeastMaximum(Calendar.DAY_OF_MONTH));
        System.out.println("DAY_OF_YEAR leastMaximum = " + leastMaxCal.getLeastMaximum(Calendar.DAY_OF_YEAR));
        System.out.println("WEEK_OF_YEAR leastMaximum = " + leastMaxCal.getLeastMaximum(Calendar.WEEK_OF_YEAR));
        System.out.println("MONTH leastMaximum = " + leastMaxCal.getLeastMaximum(Calendar.MONTH));
        leastMaxCal.clear();
        leastMaxCal.set(2024, Calendar.FEBRUARY, 1);
        System.out.println("2024-02 的 DAY_OF_MONTH 实际最大值 = " + leastMaxCal.getActualMaximum(Calendar.DAY_OF_MONTH));

        section("getMaximum-basic");
        Calendar maxCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        System.out.println("DAY_OF_MONTH maximum = " + maxCal.getMaximum(Calendar.DAY_OF_MONTH));
        System.out.println("DAY_OF_YEAR maximum = " + maxCal.getMaximum(Calendar.DAY_OF_YEAR));
        System.out.println("WEEK_OF_YEAR maximum = " + maxCal.getMaximum(Calendar.WEEK_OF_YEAR));
        System.out.println("MONTH maximum = " + maxCal.getMaximum(Calendar.MONTH));
        System.out.println("HOUR_OF_DAY maximum = " + maxCal.getMaximum(Calendar.HOUR_OF_DAY));
        try {
            maxCal.getMaximum(-1);
        } catch (RuntimeException e) {
            System.out.println("非法字段 -> " + e.getClass().getSimpleName());
        }

        section("getMinimalDaysInFirstWeek-basic");
        Calendar minimalCal = Calendar.getInstance(Locale.US);
        System.out.println("US 首周最少天数 = " + minimalCal.getMinimalDaysInFirstWeek());
        Calendar isoCal = Calendar.getInstance(Locale.FRANCE);
        System.out.println("France 首周最少天数 = " + isoCal.getMinimalDaysInFirstWeek());
        minimalCal.setMinimalDaysInFirstWeek(4);
        System.out.println("setMinimalDaysInFirstWeek(4) 后 = " + minimalCal.getMinimalDaysInFirstWeek());

        section("getMinimum-basic");
        Calendar minBoundCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        System.out.println("DAY_OF_MONTH minimum = " + minBoundCal.getMinimum(Calendar.DAY_OF_MONTH));
        System.out.println("DAY_OF_YEAR minimum = " + minBoundCal.getMinimum(Calendar.DAY_OF_YEAR));
        System.out.println("WEEK_OF_YEAR minimum = " + minBoundCal.getMinimum(Calendar.WEEK_OF_YEAR));
        System.out.println("MONTH minimum = " + minBoundCal.getMinimum(Calendar.MONTH));
        System.out.println("HOUR_OF_DAY minimum = " + minBoundCal.getMinimum(Calendar.HOUR_OF_DAY));
        try {
            minBoundCal.getMinimum(-1);
        } catch (RuntimeException e) {
            System.out.println("非法字段 -> " + e.getClass().getSimpleName());
        }

        section("getTime-basic");
        Calendar timeCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        timeCal.clear();
        timeCal.set(2024, Calendar.JUNE, 15, 10, 30, 0);
        Date date = timeCal.getTime();
        System.out.println("getTime() 毫秒值 = " + date.getTime());
        System.out.println("与 getTimeInMillis 一致 = " + (date.getTime() == timeCal.getTimeInMillis()));
        System.out.println("每次返回新对象 = " + (timeCal.getTime() != timeCal.getTime()));
        Date copy = timeCal.getTime();
        copy.setTime(0L);
        System.out.println("修改返回的 Date 不影响 Calendar = " + timeCal.getTimeInMillis());

        section("getTimeInMillis-basic");
        Calendar millisCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        millisCal.clear();
        System.out.println("clear() 后 = " + millisCal.getTimeInMillis());
        millisCal.set(2024, Calendar.JUNE, 15, 10, 30, 0);
        System.out.println("固定时间 = " + millisCal.getTimeInMillis());
        millisCal.setTimeInMillis(0L);
        System.out.println("setTimeInMillis(0) 后 YEAR = " + millisCal.get(Calendar.YEAR)
                + ", DAY_OF_MONTH = " + millisCal.get(Calendar.DAY_OF_MONTH));

        section("getTimeZone-basic");
        TimeZone shanghai = TimeZone.getTimeZone("Asia/Shanghai");
        Calendar zoneCal = Calendar.getInstance(shanghai, Locale.US);
        System.out.println("初始时区 = " + zoneCal.getTimeZone().getID());
        System.out.println("返回构造时传入的实例 = " + (zoneCal.getTimeZone() == shanghai));
        TimeZone utc = TimeZone.getTimeZone("UTC");
        zoneCal.setTimeZone(utc);
        System.out.println("setTimeZone 后 = " + zoneCal.getTimeZone().getID());
        System.out.println("与传入对象相同 = " + (zoneCal.getTimeZone() == utc));

        section("getWeekYear-basic");
        Calendar weekYearCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        weekYearCal.clear();
        weekYearCal.set(2021, Calendar.JANUARY, 1);
        weekYearCal.setFirstDayOfWeek(Calendar.SUNDAY);
        weekYearCal.setMinimalDaysInFirstWeek(1);
        System.out.println("US 规则 2021-01-01: weekYear = " + weekYearCal.getWeekYear()
                + ", WEEK_OF_YEAR = " + weekYearCal.get(Calendar.WEEK_OF_YEAR));
        weekYearCal.setFirstDayOfWeek(Calendar.MONDAY);
        weekYearCal.setMinimalDaysInFirstWeek(4);
        System.out.println("ISO 规则 2021-01-01: weekYear = " + weekYearCal.getWeekYear()
                + ", WEEK_OF_YEAR = " + weekYearCal.get(Calendar.WEEK_OF_YEAR));
        class PlainCalendar extends Calendar {
            protected void computeTime() {}
            protected void computeFields() {}
            public void add(int field, int amount) {}
            public void roll(int field, boolean up) {}
            public int getMinimum(int field) { return 0; }
            public int getMaximum(int field) { return 0; }
            public int getGreatestMinimum(int field) { return 0; }
            public int getLeastMaximum(int field) { return 0; }
        }
        Calendar plain = new PlainCalendar();
        System.out.println("默认 isWeekDateSupported = " + plain.isWeekDateSupported());
        try {
            plain.getWeekYear();
        } catch (UnsupportedOperationException e) {
            System.out.println("不支持周纪年 -> " + e.getClass().getSimpleName());
        }

        section("getWeeksInWeekYear-basic");
        Calendar weeksCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        weeksCal.clear();
        weeksCal.set(2020, Calendar.JUNE, 15);
        weeksCal.setFirstDayOfWeek(Calendar.MONDAY);
        weeksCal.setMinimalDaysInFirstWeek(4);
        System.out.println("ISO 2020 年的周数 = " + weeksCal.getWeeksInWeekYear());
        weeksCal.clear();
        weeksCal.set(2021, Calendar.JUNE, 15);
        System.out.println("ISO 2021 年的周数 = " + weeksCal.getWeeksInWeekYear());
        class PlainCalendar2 extends Calendar {
            protected void computeTime() {}
            protected void computeFields() {}
            public void add(int field, int amount) {}
            public void roll(int field, boolean up) {}
            public int getMinimum(int field) { return 0; }
            public int getMaximum(int field) { return 0; }
            public int getGreatestMinimum(int field) { return 0; }
            public int getLeastMaximum(int field) { return 0; }
        }
        Calendar plain2 = new PlainCalendar2();
        try {
            plain2.getWeeksInWeekYear();
        } catch (UnsupportedOperationException e) {
            System.out.println("不支持周纪年 -> " + e.getClass().getSimpleName());
        }

        section("hashCode-basic");
        Calendar hashA = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        hashA.clear();
        hashA.set(2024, Calendar.JUNE, 15, 10, 30, 0);
        Calendar hashB = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        hashB.clear();
        hashB.set(2024, Calendar.JUNE, 15, 10, 30, 0);
        System.out.println("相同设置 equals = " + hashA.equals(hashB));
        System.out.println("相同设置 hashCode 相等 = " + (hashA.hashCode() == hashB.hashCode()));
        hashB.set(Calendar.YEAR, 2025);
        System.out.println("年份不同后 hashCode 相等 = " + (hashA.hashCode() == hashB.hashCode()));
        Calendar hashC = new GregorianCalendar(TimeZone.getTimeZone("Asia/Tokyo"), Locale.US);
        hashC.setTimeInMillis(hashA.getTimeInMillis());
        System.out.println("仅时区不同 equals = " + hashA.equals(hashC)
                + ", hashCode 相等 = " + (hashA.hashCode() == hashC.hashCode()));

        section("internalGet-basic");
        class RawCalendar extends GregorianCalendar {
            RawCalendar() {
                super(TimeZone.getTimeZone("UTC"), Locale.US);
            }
            int raw(int field) {
                return internalGet(field);
            }
        }
        RawCalendar rawCal = new RawCalendar();
        rawCal.clear();
        rawCal.set(2024, Calendar.FEBRUARY, 31);
        System.out.println("set 后 internalGet(DAY_OF_MONTH) = " + rawCal.raw(Calendar.DAY_OF_MONTH));
        System.out.println("此时 get(DAY_OF_MONTH) 归一化后 = " + rawCal.get(Calendar.DAY_OF_MONTH));
        System.out.println("get 之后 internalGet(MONTH) = " + rawCal.raw(Calendar.MONTH));
        try {
            rawCal.raw(-1);
        } catch (RuntimeException e) {
            System.out.println("非法字段 -> " + e.getClass().getSimpleName());
        }

        section("isLenient-basic");
        Calendar lenientCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        System.out.println("默认 isLenient = " + lenientCal.isLenient());
        lenientCal.setLenient(false);
        System.out.println("setLenient(false) 后 = " + lenientCal.isLenient());
        lenientCal.clear();
        lenientCal.set(2024, Calendar.FEBRUARY, 31);
        try {
            lenientCal.get(Calendar.DAY_OF_MONTH);
        } catch (IllegalArgumentException e) {
            System.out.println("非宽松模式 2024-02-31 -> " + e.getClass().getSimpleName());
        }
        lenientCal.setLenient(true);
        lenientCal.clear();
        lenientCal.set(2024, Calendar.FEBRUARY, 31);
        System.out.println("宽松模式 2024-02-31 -> " + lenientCal.get(Calendar.YEAR) + "-"
                + (lenientCal.get(Calendar.MONTH) + 1) + "-" + lenientCal.get(Calendar.DAY_OF_MONTH));

        section("isSet-basic");
        class FlagCalendar extends GregorianCalendar {
            FlagCalendar() {
                super(TimeZone.getTimeZone("UTC"), Locale.US);
            }
            boolean[] flags() {
                return isSet;
            }
        }
        FlagCalendar flagCal = new FlagCalendar();
        boolean[] flags = flagCal.flags();
        System.out.println("数组长度 = " + flags.length + ", FIELD_COUNT = " + Calendar.FIELD_COUNT);
        flagCal.clear();
        System.out.println("clear() 后 isSet[YEAR] = " + flags[Calendar.YEAR]);
        flagCal.set(Calendar.YEAR, 2024);
        System.out.println("set(YEAR) 后 isSet[YEAR] = " + flags[Calendar.YEAR]
                + ", isSet[MONTH] = " + flags[Calendar.MONTH]);
        flagCal.get(Calendar.YEAR);
        System.out.println("get(YEAR) 计算后 isSet[MONTH] = " + flags[Calendar.MONTH]);
        System.out.println("与 isSet(int) 一致 = " + (flags[Calendar.MONTH] == flagCal.isSet(Calendar.MONTH)));
    }
}
