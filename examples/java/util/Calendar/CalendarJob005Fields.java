import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

public class CalendarJob005Fields {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("all_styles-basic");
        Calendar calAll = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calAll.clear();
        calAll.set(2024, Calendar.JANUARY, 15);
        System.out.println("ALL_STYLES = " + Calendar.ALL_STYLES);
        System.out.println("SHORT = " + Calendar.SHORT + "，LONG = " + Calendar.LONG);
        Map<String, Integer> allStyles = calAll.getDisplayNames(Calendar.MONTH, Calendar.ALL_STYLES, Locale.US);
        System.out.println("ALL_STYLES 包含 January -> " + allStyles.containsKey("January"));
        System.out.println("ALL_STYLES 包含 Jan -> " + allStyles.containsKey("Jan"));
        Map<String, Integer> longOnly = calAll.getDisplayNames(Calendar.MONTH, Calendar.LONG, Locale.US);
        System.out.println("LONG 包含 January -> " + longOnly.containsKey("January") + "，包含 Jan -> " + longOnly.containsKey("Jan"));

        section("am-basic");
        Calendar calAm = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calAm.clear();
        calAm.set(2024, Calendar.JUNE, 15, 22, 4, 15);
        System.out.println("AM = " + Calendar.AM + "，PM = " + Calendar.PM);
        System.out.println("22:04:15 的 AM_PM = " + calAm.get(Calendar.AM_PM) + "，是 PM -> " + (calAm.get(Calendar.AM_PM) == Calendar.PM));
        calAm.set(2024, Calendar.JUNE, 15, 0, 0, 1);
        System.out.println("00:00:01 的 AM_PM = " + calAm.get(Calendar.AM_PM) + "，是 AM -> " + (calAm.get(Calendar.AM_PM) == Calendar.AM));
        calAm.set(2024, Calendar.JUNE, 15, 12, 0, 0);
        System.out.println("正午 12:00:00 的 AM_PM = " + calAm.get(Calendar.AM_PM) + "（PM = " + Calendar.PM + "）");

        section("am_pm-basic");
        Calendar calAmPm = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calAmPm.clear();
        calAmPm.set(2024, Calendar.JUNE, 15, 22, 4, 15);
        System.out.println("AM_PM = " + Calendar.AM_PM);
        System.out.println("22:04:15 的 AM_PM = " + calAmPm.get(Calendar.AM_PM) + "（PM = " + Calendar.PM + "）");
        calAmPm.set(Calendar.AM_PM, Calendar.AM);
        calAmPm.set(Calendar.HOUR, 10);
        System.out.println("设为 AM + HOUR 10 后 HOUR_OF_DAY = " + calAmPm.get(Calendar.HOUR_OF_DAY));
        System.out.println("AM_PM 与 HOUR 的字段编号相邻 -> " + (Calendar.HOUR - Calendar.AM_PM == 1));

        section("april-basic");
        Calendar calApr = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calApr.clear();
        calApr.set(2024, Calendar.APRIL, 15);
        System.out.println("APRIL = " + Calendar.APRIL + "，MARCH = " + Calendar.MARCH);
        System.out.println("2024-04-15 的 MONTH = " + calApr.get(Calendar.MONTH) + "，是四月 -> " + (calApr.get(Calendar.MONTH) == Calendar.APRIL));
        System.out.println("显示名 = " + calApr.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
        System.out.println("APRIL == MARCH + 1 -> " + (Calendar.APRIL == Calendar.MARCH + 1));

        section("august-basic");
        Calendar calAug = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calAug.clear();
        calAug.set(2024, Calendar.AUGUST, 15);
        System.out.println("AUGUST = " + Calendar.AUGUST);
        System.out.println("2024-08-15 的 MONTH = " + calAug.get(Calendar.MONTH) + "，是八月 -> " + (calAug.get(Calendar.MONTH) == Calendar.AUGUST));
        System.out.println("显示名 = " + calAug.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
        System.out.println("AUGUST == JULY + 1 -> " + (Calendar.AUGUST == Calendar.JULY + 1));

        section("date-basic");
        Calendar calDate = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calDate.clear();
        calDate.set(2024, Calendar.JUNE, 15);
        System.out.println("DATE = " + Calendar.DATE + "，DAY_OF_MONTH = " + Calendar.DAY_OF_MONTH);
        System.out.println("DATE == DAY_OF_MONTH -> " + (Calendar.DATE == Calendar.DAY_OF_MONTH));
        System.out.println("2024-06-15 的 DATE = " + calDate.get(Calendar.DATE));
        calDate.set(Calendar.DATE, 20);
        System.out.println("set(DATE, 20) 后 DATE = " + calDate.get(Calendar.DATE) + "，DAY_OF_MONTH = " + calDate.get(Calendar.DAY_OF_MONTH));

        section("day_of_month-basic");
        Calendar calDom = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calDom.clear();
        calDom.set(2024, Calendar.JUNE, 15);
        System.out.println("DAY_OF_MONTH = " + Calendar.DAY_OF_MONTH);
        System.out.println("2024-06-15 的 DAY_OF_MONTH = " + calDom.get(Calendar.DAY_OF_MONTH));
        System.out.println("2024 年 6 月最大 DAY_OF_MONTH = " + calDom.getActualMaximum(Calendar.DAY_OF_MONTH));
        calDom.set(2024, Calendar.APRIL, 31);
        System.out.println("宽松模式下 4 月 31 日解析为 " + calDom.get(Calendar.YEAR) + "-" + (calDom.get(Calendar.MONTH) + 1) + "-" + calDom.get(Calendar.DAY_OF_MONTH));

        section("day_of_week-basic");
        Calendar calDow = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calDow.clear();
        calDow.set(2024, Calendar.JUNE, 20);
        System.out.println("DAY_OF_WEEK = " + Calendar.DAY_OF_WEEK);
        System.out.println("2024-06-20 的 DAY_OF_WEEK = " + calDow.get(Calendar.DAY_OF_WEEK) + "（THURSDAY = " + Calendar.THURSDAY + "）");
        System.out.println("取值从 SUNDAY = " + Calendar.SUNDAY + " 到 SATURDAY = " + Calendar.SATURDAY);
        System.out.println("是周四 -> " + (calDow.get(Calendar.DAY_OF_WEEK) == Calendar.THURSDAY));

        section("day_of_week_in_month-basic");
        Calendar calDowim = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calDowim.clear();
        calDowim.set(2024, Calendar.JUNE, 20);
        System.out.println("DAY_OF_WEEK_IN_MONTH = " + Calendar.DAY_OF_WEEK_IN_MONTH);
        System.out.println("2024-06-20 的 DAY_OF_WEEK_IN_MONTH = " + calDowim.get(Calendar.DAY_OF_WEEK_IN_MONTH) + "（当月第 3 个周四）");
        calDowim.set(Calendar.DAY_OF_WEEK_IN_MONTH, -1);
        System.out.println("设为 -1（当月最后一个周四）后 -> " + calDowim.get(Calendar.YEAR) + "-" + (calDowim.get(Calendar.MONTH) + 1) + "-" + calDowim.get(Calendar.DAY_OF_MONTH));
        calDowim.set(Calendar.DAY_OF_WEEK_IN_MONTH, 0);
        System.out.println("设为 0（第 1 周之前的那一周）后 -> " + calDowim.get(Calendar.YEAR) + "-" + (calDowim.get(Calendar.MONTH) + 1) + "-" + calDowim.get(Calendar.DAY_OF_MONTH));

        section("day_of_year-basic");
        Calendar calDoy = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calDoy.clear();
        calDoy.set(2024, Calendar.MARCH, 1);
        System.out.println("DAY_OF_YEAR = " + Calendar.DAY_OF_YEAR);
        System.out.println("2024-03-01（闰年）的 DAY_OF_YEAR = " + calDoy.get(Calendar.DAY_OF_YEAR));
        System.out.println("2024 年最大 DAY_OF_YEAR = " + calDoy.getActualMaximum(Calendar.DAY_OF_YEAR));
        calDoy.set(Calendar.DAY_OF_YEAR, 1);
        System.out.println("设为 1 后 -> " + calDoy.get(Calendar.YEAR) + "-" + (calDoy.get(Calendar.MONTH) + 1) + "-" + calDoy.get(Calendar.DAY_OF_MONTH));

        section("december-basic");
        Calendar calDec = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calDec.clear();
        calDec.set(2024, Calendar.DECEMBER, 31);
        System.out.println("DECEMBER = " + Calendar.DECEMBER);
        System.out.println("2024-12-31 的 MONTH = " + calDec.get(Calendar.MONTH) + "，是十二月 -> " + (calDec.get(Calendar.MONTH) == Calendar.DECEMBER));
        System.out.println("显示名 = " + calDec.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
        System.out.println("DECEMBER == NOVEMBER + 1 -> " + (Calendar.DECEMBER == Calendar.NOVEMBER + 1));

        section("dst_offset-basic");
        Calendar calDst = new GregorianCalendar(TimeZone.getTimeZone("America/New_York"), Locale.US);
        calDst.clear();
        calDst.set(2024, Calendar.JULY, 15, 12, 0, 0);
        System.out.println("DST_OFFSET = " + Calendar.DST_OFFSET);
        System.out.println("纽约 2024-07-15 的 DST_OFFSET = " + calDst.get(Calendar.DST_OFFSET) + " 毫秒");
        System.out.println("同一时刻的 ZONE_OFFSET = " + calDst.get(Calendar.ZONE_OFFSET) + " 毫秒");
        calDst.set(2024, Calendar.JANUARY, 15, 12, 0, 0);
        System.out.println("纽约 2024-01-15 的 DST_OFFSET = " + calDst.get(Calendar.DST_OFFSET) + " 毫秒");

        section("era-basic");
        Calendar calEra = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calEra.clear();
        calEra.set(2024, Calendar.JUNE, 15);
        System.out.println("ERA = " + Calendar.ERA);
        System.out.println("2024 年的 ERA = " + calEra.get(Calendar.ERA) + "（AD = " + GregorianCalendar.AD + "）");
        calEra.set(Calendar.ERA, GregorianCalendar.BC);
        calEra.set(Calendar.YEAR, 44);
        System.out.println("设为 BC 44 年后 ERA = " + calEra.get(Calendar.ERA) + "（BC = " + GregorianCalendar.BC + "）");
        System.out.println("BC 纪年换算成毫秒为负数 -> " + (calEra.getTimeInMillis() < 0));

        section("february-basic");
        Calendar calFeb = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calFeb.clear();
        calFeb.set(2024, Calendar.FEBRUARY, 1);
        System.out.println("FEBRUARY = " + Calendar.FEBRUARY);
        System.out.println("2024-02-01 的 MONTH = " + calFeb.get(Calendar.MONTH) + "，显示名 = " + calFeb.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
        System.out.println("2024 年 2 月最大天数 = " + calFeb.getActualMaximum(Calendar.DAY_OF_MONTH));
        calFeb.set(2023, Calendar.FEBRUARY, 1);
        System.out.println("2023 年 2 月最大天数 = " + calFeb.getActualMaximum(Calendar.DAY_OF_MONTH));
        System.out.println("FEBRUARY == JANUARY + 1 -> " + (Calendar.FEBRUARY == Calendar.JANUARY + 1));

        section("field_count-basic");
        Calendar calFc = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calFc.clear();
        calFc.set(2024, Calendar.JUNE, 15);
        System.out.println("FIELD_COUNT = " + Calendar.FIELD_COUNT);
        System.out.println("ERA = " + Calendar.ERA + "，DST_OFFSET = " + Calendar.DST_OFFSET);
        System.out.println("最后一个合法字段编号 = FIELD_COUNT - 1 = " + (Calendar.FIELD_COUNT - 1));
        System.out.println("DST_OFFSET 就是最后一个 -> " + (Calendar.DST_OFFSET == Calendar.FIELD_COUNT - 1));
        System.out.println("2024-06-15 的 DAY_OF_YEAR = " + calFc.get(Calendar.DAY_OF_YEAR) + "（DAY_OF_YEAR = 6，在合法范围内）");

        section("friday-basic");
        Calendar calFri = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calFri.clear();
        calFri.set(2024, Calendar.JUNE, 21);
        System.out.println("FRIDAY = " + Calendar.FRIDAY + "，SATURDAY = " + Calendar.SATURDAY);
        System.out.println("2024-06-21 的 DAY_OF_WEEK = " + calFri.get(Calendar.DAY_OF_WEEK) + "，是周五 -> " + (calFri.get(Calendar.DAY_OF_WEEK) == Calendar.FRIDAY));
        calFri.set(2024, Calendar.JUNE, 20);
        System.out.println("2024-06-20 的 DAY_OF_WEEK = " + calFri.get(Calendar.DAY_OF_WEEK) + "，是周五 -> " + (calFri.get(Calendar.DAY_OF_WEEK) == Calendar.FRIDAY));
        System.out.println("FRIDAY == THURSDAY + 1 -> " + (Calendar.FRIDAY == Calendar.THURSDAY + 1));

        section("hour-basic");
        Calendar calHour = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calHour.clear();
        calHour.set(2024, Calendar.JUNE, 15, 22, 4, 15);
        calHour.set(Calendar.MILLISECOND, 250);
        System.out.println("HOUR = " + Calendar.HOUR);
        System.out.println("22:04:15.250 的 HOUR = " + calHour.get(Calendar.HOUR) + "，AM_PM = " + calHour.get(Calendar.AM_PM) + "（PM = " + Calendar.PM + "）");
        calHour.set(Calendar.HOUR_OF_DAY, 12);
        System.out.println("正午 12 点多时 HOUR = " + calHour.get(Calendar.HOUR) + "，AM_PM = " + calHour.get(Calendar.AM_PM));
        calHour.set(Calendar.HOUR_OF_DAY, 0);
        System.out.println("午夜 0 点多时 HOUR = " + calHour.get(Calendar.HOUR) + "，AM_PM = " + calHour.get(Calendar.AM_PM) + "（AM = " + Calendar.AM + "）");
        calHour.set(Calendar.HOUR, 10);
        calHour.set(Calendar.AM_PM, Calendar.PM);
        System.out.println("设 HOUR=10、AM_PM=PM 后 HOUR_OF_DAY = " + calHour.get(Calendar.HOUR_OF_DAY));

        section("hour_of_day-basic");
        Calendar calHod = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calHod.clear();
        calHod.set(2024, Calendar.JUNE, 15, 22, 4, 15);
        System.out.println("HOUR_OF_DAY = " + Calendar.HOUR_OF_DAY);
        System.out.println("22:04:15 的 HOUR_OF_DAY = " + calHod.get(Calendar.HOUR_OF_DAY) + "，HOUR = " + calHod.get(Calendar.HOUR));
        calHod.set(Calendar.HOUR_OF_DAY, 0);
        System.out.println("设为 0 后 HOUR_OF_DAY = " + calHod.get(Calendar.HOUR_OF_DAY) + "，HOUR = " + calHod.get(Calendar.HOUR) + "（午夜）");
        calHod.set(Calendar.HOUR_OF_DAY, 23);
        System.out.println("设为 23 后 HOUR_OF_DAY = " + calHod.get(Calendar.HOUR_OF_DAY) + "，HOUR = " + calHod.get(Calendar.HOUR));

        section("january-basic");
        Calendar calJan = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calJan.clear();
        calJan.set(2024, Calendar.JANUARY, 15);
        System.out.println("JANUARY = " + Calendar.JANUARY);
        System.out.println("2024-01-15 的 MONTH = " + calJan.get(Calendar.MONTH) + "，一月是 0 而不是 1");
        System.out.println("显示名 = " + calJan.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
        System.out.println("是 January -> " + (calJan.get(Calendar.MONTH) == Calendar.JANUARY));

        section("july-basic");
        Calendar calJul = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        calJul.clear();
        calJul.set(2024, Calendar.JULY, 15);
        System.out.println("JULY = " + Calendar.JULY);
        System.out.println("2024-07-15 的 MONTH = " + calJul.get(Calendar.MONTH) + "，是七月 -> " + (calJul.get(Calendar.MONTH) == Calendar.JULY));
        System.out.println("显示名 = " + calJul.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US));
        System.out.println("JULY == JUNE + 1 -> " + (Calendar.JULY == Calendar.JUNE + 1));
    }
}
