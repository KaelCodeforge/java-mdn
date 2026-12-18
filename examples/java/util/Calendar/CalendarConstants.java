import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class CalendarConstants {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("june-basic");
        java.util.Calendar cal = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        cal.clear();
        cal.set(2024, java.util.Calendar.JUNE, 15);
        System.out.println("JUNE = " + java.util.Calendar.JUNE);
        System.out.println("cal.get(MONTH) = " + cal.get(java.util.Calendar.MONTH));
        System.out.println("是六月 -> " + (cal.get(java.util.Calendar.MONTH) == java.util.Calendar.JUNE));
        System.out.println("英文长名 -> " + cal.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, java.util.Locale.US));

        section("march-basic");
        java.util.Calendar calMarch = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calMarch.clear();
        calMarch.set(2024, java.util.Calendar.MARCH, 15);
        System.out.println("MARCH = " + java.util.Calendar.MARCH);
        System.out.println("calMarch.get(MONTH) = " + calMarch.get(java.util.Calendar.MONTH));
        System.out.println("是三月 -> " + (calMarch.get(java.util.Calendar.MONTH) == java.util.Calendar.MARCH));
        System.out.println("英文长名 -> " + calMarch.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, java.util.Locale.US));

        section("may-basic");
        java.util.Calendar calMay = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calMay.clear();
        calMay.set(2024, java.util.Calendar.MAY, 15);
        System.out.println("MAY = " + java.util.Calendar.MAY);
        System.out.println("calMay.get(MONTH) = " + calMay.get(java.util.Calendar.MONTH));
        System.out.println("是五月 -> " + (calMay.get(java.util.Calendar.MONTH) == java.util.Calendar.MAY));
        System.out.println("英文长名 -> " + calMay.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, java.util.Locale.US));

        section("september-basic");
        java.util.Calendar calSep = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calSep.clear();
        calSep.set(2024, java.util.Calendar.SEPTEMBER, 15);
        System.out.println("SEPTEMBER = " + java.util.Calendar.SEPTEMBER);
        System.out.println("calSep.get(MONTH) = " + calSep.get(java.util.Calendar.MONTH));
        System.out.println("是九月 -> " + (calSep.get(java.util.Calendar.MONTH) == java.util.Calendar.SEPTEMBER));
        System.out.println("英文长名 -> " + calSep.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, java.util.Locale.US));

        section("october-basic");
        java.util.Calendar calOct = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calOct.clear();
        calOct.set(2024, java.util.Calendar.OCTOBER, 15);
        System.out.println("OCTOBER = " + java.util.Calendar.OCTOBER);
        System.out.println("calOct.get(MONTH) = " + calOct.get(java.util.Calendar.MONTH));
        System.out.println("是十月 -> " + (calOct.get(java.util.Calendar.MONTH) == java.util.Calendar.OCTOBER));
        System.out.println("英文长名 -> " + calOct.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, java.util.Locale.US));

        section("november-basic");
        java.util.Calendar calNov = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calNov.clear();
        calNov.set(2024, java.util.Calendar.NOVEMBER, 15);
        System.out.println("NOVEMBER = " + java.util.Calendar.NOVEMBER);
        System.out.println("calNov.get(MONTH) = " + calNov.get(java.util.Calendar.MONTH));
        System.out.println("是十一月 -> " + (calNov.get(java.util.Calendar.MONTH) == java.util.Calendar.NOVEMBER));
        System.out.println("英文长名 -> " + calNov.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, java.util.Locale.US));

        section("sunday-basic");
        java.util.Calendar calSun = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calSun.clear();
        calSun.set(2024, java.util.Calendar.JUNE, 16);
        System.out.println("SUNDAY = " + java.util.Calendar.SUNDAY);
        System.out.println("2024-06-16 的 DAY_OF_WEEK = " + calSun.get(java.util.Calendar.DAY_OF_WEEK));
        System.out.println("是周日 -> " + (calSun.get(java.util.Calendar.DAY_OF_WEEK) == java.util.Calendar.SUNDAY));
        calSun.set(2024, java.util.Calendar.JUNE, 15);
        System.out.println("2024-06-15 是周日 -> " + (calSun.get(java.util.Calendar.DAY_OF_WEEK) == java.util.Calendar.SUNDAY));

        section("monday-basic");
        java.util.Calendar calMon = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calMon.clear();
        calMon.set(2024, java.util.Calendar.JUNE, 17);
        System.out.println("MONDAY = " + java.util.Calendar.MONDAY);
        System.out.println("2024-06-17 的 DAY_OF_WEEK = " + calMon.get(java.util.Calendar.DAY_OF_WEEK));
        System.out.println("是周一 -> " + (calMon.get(java.util.Calendar.DAY_OF_WEEK) == java.util.Calendar.MONDAY));
        System.out.println("MONDAY == SUNDAY + 1 -> " + (java.util.Calendar.MONDAY == java.util.Calendar.SUNDAY + 1));

        section("saturday-basic");
        java.util.Calendar calSat = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calSat.clear();
        calSat.set(2024, java.util.Calendar.JUNE, 15);
        System.out.println("SATURDAY = " + java.util.Calendar.SATURDAY);
        System.out.println("2024-06-15 的 DAY_OF_WEEK = " + calSat.get(java.util.Calendar.DAY_OF_WEEK));
        System.out.println("是周六 -> " + (calSat.get(java.util.Calendar.DAY_OF_WEEK) == java.util.Calendar.SATURDAY));
        System.out.println("SATURDAY == SUNDAY + 6 -> " + (java.util.Calendar.SATURDAY == java.util.Calendar.SUNDAY + 6));

        section("month-basic");
        java.util.Calendar calMonth = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calMonth.clear();
        calMonth.set(2024, java.util.Calendar.JUNE, 15);
        System.out.println("MONTH = " + java.util.Calendar.MONTH);
        System.out.println("calMonth.get(MONTH) = " + calMonth.get(java.util.Calendar.MONTH));
        calMonth.set(java.util.Calendar.MONTH, java.util.Calendar.DECEMBER);
        System.out.println("设为 DECEMBER 后 get(MONTH) = " + calMonth.get(java.util.Calendar.MONTH));
        System.out.println("日期仍是 " + calMonth.get(java.util.Calendar.DAY_OF_MONTH) + " 日");
        System.out.println("DECEMBER = " + java.util.Calendar.DECEMBER + "，一月的值是 " + java.util.Calendar.JANUARY);

        section("minute-basic");
        java.util.Calendar calMin = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calMin.clear();
        calMin.set(2024, java.util.Calendar.JUNE, 15, 22, 4, 15);
        calMin.set(java.util.Calendar.MILLISECOND, 250);
        System.out.println("MINUTE = " + java.util.Calendar.MINUTE);
        System.out.println("get(MINUTE) = " + calMin.get(java.util.Calendar.MINUTE));
        calMin.set(java.util.Calendar.MINUTE, 59);
        System.out.println("set(MINUTE, 59) 后 get(MINUTE) = " + calMin.get(java.util.Calendar.MINUTE));

        section("second-basic");
        java.util.Calendar calSec = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calSec.clear();
        calSec.set(2024, java.util.Calendar.JUNE, 15, 22, 4, 15);
        calSec.set(java.util.Calendar.MILLISECOND, 250);
        System.out.println("SECOND = " + java.util.Calendar.SECOND);
        System.out.println("get(SECOND) = " + calSec.get(java.util.Calendar.SECOND));
        calSec.set(java.util.Calendar.SECOND, 30);
        System.out.println("set(SECOND, 30) 后 get(SECOND) = " + calSec.get(java.util.Calendar.SECOND));

        section("millisecond-basic");
        java.util.Calendar calMs = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calMs.clear();
        calMs.set(2024, java.util.Calendar.JUNE, 15, 22, 4, 15);
        calMs.set(java.util.Calendar.MILLISECOND, 250);
        System.out.println("MILLISECOND = " + java.util.Calendar.MILLISECOND);
        System.out.println("get(MILLISECOND) = " + calMs.get(java.util.Calendar.MILLISECOND));
        calMs.set(java.util.Calendar.MILLISECOND, 999);
        System.out.println("set(MILLISECOND, 999) 后 get(MILLISECOND) = " + calMs.get(java.util.Calendar.MILLISECOND));

        section("pm-basic");
        java.util.Calendar calPm = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calPm.clear();
        calPm.set(2024, java.util.Calendar.JUNE, 15, 22, 0, 0);
        System.out.println("PM = " + java.util.Calendar.PM);
        System.out.println("22 点的 AM_PM = " + calPm.get(java.util.Calendar.AM_PM));
        System.out.println("是 PM -> " + (calPm.get(java.util.Calendar.AM_PM) == java.util.Calendar.PM));
        calPm.set(java.util.Calendar.HOUR_OF_DAY, 10);
        System.out.println("10 点的 AM_PM = " + calPm.get(java.util.Calendar.AM_PM));
        System.out.println("是 PM -> " + (calPm.get(java.util.Calendar.AM_PM) == java.util.Calendar.PM));
        System.out.println("10 点的英文显示名 -> " + calPm.getDisplayName(java.util.Calendar.AM_PM, java.util.Calendar.SHORT_FORMAT, java.util.Locale.US));

        section("short-basic");
        java.util.Calendar calShort = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calShort.clear();
        calShort.set(2024, java.util.Calendar.JUNE, 15);
        System.out.println("SHORT = " + java.util.Calendar.SHORT);
        System.out.println("SHORT == SHORT_FORMAT -> " + (java.util.Calendar.SHORT == java.util.Calendar.SHORT_FORMAT));
        System.out.println("SHORT == LONG -> " + (java.util.Calendar.SHORT == java.util.Calendar.LONG));
        System.out.println("月份短名 -> " + calShort.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.SHORT, java.util.Locale.US));

        section("long-basic");
        java.util.Calendar calLong = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calLong.clear();
        calLong.set(2024, java.util.Calendar.JUNE, 15);
        System.out.println("LONG = " + java.util.Calendar.LONG);
        System.out.println("LONG == LONG_FORMAT -> " + (java.util.Calendar.LONG == java.util.Calendar.LONG_FORMAT));
        System.out.println("LONG == SHORT -> " + (java.util.Calendar.LONG == java.util.Calendar.SHORT));
        System.out.println("月份长名 -> " + calLong.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG, java.util.Locale.US));

        section("short-format-basic");
        java.util.Calendar calSf = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calSf.clear();
        calSf.set(2024, java.util.Calendar.JUNE, 15);
        java.util.Locale ruShort = java.util.Locale.forLanguageTag("ru");
        System.out.println("SHORT_FORMAT = " + java.util.Calendar.SHORT_FORMAT);
        System.out.println("英文月份短名 -> " + calSf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.SHORT_FORMAT, java.util.Locale.US));
        System.out.println("俄语格式短名 -> " + calSf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.SHORT_FORMAT, ruShort));
        System.out.println("俄语独立短名 -> " + calSf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.SHORT_STANDALONE, ruShort));

        section("long-format-basic");
        java.util.Calendar calLf = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calLf.clear();
        calLf.set(2024, java.util.Calendar.JUNE, 15);
        java.util.Locale ruLong = java.util.Locale.forLanguageTag("ru");
        System.out.println("LONG_FORMAT = " + java.util.Calendar.LONG_FORMAT);
        System.out.println("英文月份长名 -> " + calLf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, java.util.Locale.US));
        System.out.println("俄语格式长名 -> " + calLf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, ruLong));
        System.out.println("俄语独立长名 -> " + calLf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_STANDALONE, ruLong));

        section("narrow-format-basic");
        java.util.Calendar calNf = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calNf.clear();
        calNf.set(2024, java.util.Calendar.JUNE, 15);
        System.out.println("NARROW_FORMAT = " + java.util.Calendar.NARROW_FORMAT);
        System.out.println("月份窄名 -> " + calNf.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.NARROW_FORMAT, java.util.Locale.US));
        System.out.println("星期窄名 -> " + calNf.getDisplayName(java.util.Calendar.DAY_OF_WEEK, java.util.Calendar.NARROW_FORMAT, java.util.Locale.US));

        section("narrow-standalone-basic");
        java.util.Calendar calNs = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calNs.clear();
        calNs.set(2024, java.util.Calendar.JUNE, 15);
        System.out.println("NARROW_STANDALONE = " + java.util.Calendar.NARROW_STANDALONE);
        System.out.println("等于 NARROW_FORMAT | 0x8000 -> "
                + (java.util.Calendar.NARROW_STANDALONE == (java.util.Calendar.NARROW_FORMAT | 0x8000)));
        System.out.println("月份窄名 -> " + calNs.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.NARROW_STANDALONE, java.util.Locale.US));

        section("short-standalone-basic");
        java.util.Calendar calSs = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calSs.clear();
        calSs.set(2024, java.util.Calendar.JUNE, 15);
        java.util.Locale ruSs = java.util.Locale.forLanguageTag("ru");
        System.out.println("SHORT_STANDALONE = " + java.util.Calendar.SHORT_STANDALONE);
        System.out.println("等于 SHORT_FORMAT | 0x8000 -> "
                + (java.util.Calendar.SHORT_STANDALONE == (java.util.Calendar.SHORT_FORMAT | 0x8000)));
        System.out.println("俄语格式短名 -> " + calSs.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.SHORT_FORMAT, ruSs));
        System.out.println("俄语独立短名 -> " + calSs.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.SHORT_STANDALONE, ruSs));

        section("long-standalone-basic");
        java.util.Calendar calLs = new java.util.GregorianCalendar(java.util.TimeZone.getTimeZone("UTC"), java.util.Locale.US);
        calLs.clear();
        calLs.set(2024, java.util.Calendar.JUNE, 15);
        java.util.Locale ruLs = java.util.Locale.forLanguageTag("ru");
        System.out.println("LONG_STANDALONE = " + java.util.Calendar.LONG_STANDALONE);
        System.out.println("等于 LONG_FORMAT | 0x8000 -> "
                + (java.util.Calendar.LONG_STANDALONE == (java.util.Calendar.LONG_FORMAT | 0x8000)));
        System.out.println("俄语格式长名 -> " + calLs.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_FORMAT, ruLs));
        System.out.println("俄语独立长名 -> " + calLs.getDisplayName(java.util.Calendar.MONTH, java.util.Calendar.LONG_STANDALONE, ruLs));
    }
}
