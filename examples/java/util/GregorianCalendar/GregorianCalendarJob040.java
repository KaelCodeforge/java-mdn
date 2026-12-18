import java.text.SimpleDateFormat;
import java.time.ZonedDateTime;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class GregorianCalendarJob040 {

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

    static final long DAY = 24L * 60 * 60 * 1000;

    public static void main(String[] args) {
        section("isWeekDateSupported-basic");
        GregorianCalendar weekCal = utc();
        System.out.println("isWeekDateSupported() -> " + weekCal.isWeekDateSupported());
        weekCal.setWeekDate(2024, 1, Calendar.MONDAY);
        System.out.println("支持周日期: 2024 年第 1 周周一 -> " + ymd(weekCal) + "，weekYear=" + weekCal.getWeekYear());

        section("roll-boolean");
        GregorianCalendar rollUp = utc();
        rollUp.set(1999, Calendar.DECEMBER, 31);
        rollUp.roll(Calendar.MONTH, true);
        System.out.println("1999-12-31 roll(MONTH, true) -> " + ymd(rollUp));
        GregorianCalendar rollDown = utc();
        rollDown.set(1999, Calendar.JANUARY, 31);
        rollDown.roll(Calendar.MONTH, false);
        System.out.println("1999-01-31 roll(MONTH, false) -> " + ymd(rollDown));

        section("roll-amount");
        GregorianCalendar aug = utc();
        aug.set(1999, Calendar.AUGUST, 31);
        aug.roll(Calendar.MONTH, 8);
        System.out.println("1999-08-31 roll(MONTH, 8) -> " + ymd(aug) + "（年份不变，日取四月的最大值 30）");
        GregorianCalendar jun = utc();
        jun.set(1999, Calendar.JUNE, 6);
        jun.roll(Calendar.WEEK_OF_MONTH, -1);
        System.out.println("1999-06-06 roll(WEEK_OF_MONTH, -1) -> " + ymd(jun));
        GregorianCalendar same = utc();
        same.set(1999, Calendar.AUGUST, 31);
        same.roll(Calendar.MONTH, 0);
        System.out.println("roll(MONTH, 0) 保持不变 -> " + ymd(same));

        section("roll-exceptions");
        GregorianCalendar bad = utc();
        bad.set(2024, Calendar.MARCH, 15);
        bad.roll(Calendar.ZONE_OFFSET, 0);
        System.out.println("roll(ZONE_OFFSET, 0) 提前返回，不抛异常 -> " + ymd(bad));
        try {
            bad.roll(Calendar.ZONE_OFFSET, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("roll(ZONE_OFFSET, 1) 抛: " + e.getClass().getSimpleName());
        }
        GregorianCalendar strict = utc();
        strict.setLenient(false);
        strict.set(2024, Calendar.MARCH, 15);
        strict.set(Calendar.DAY_OF_MONTH, 40);
        try {
            strict.roll(Calendar.MONTH, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("非宽松模式下字段越界时 roll 抛: " + e.getClass().getSimpleName());
        }

        section("setGregorianChange-basic");
        GregorianCalendar cutover = utc();
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        fmt.setTimeZone(TimeZone.getTimeZone("UTC"));
        ((GregorianCalendar) fmt.getCalendar()).setGregorianChange(new Date(Long.MIN_VALUE));
        System.out.println("默认切换日 -> " + fmt.format(cutover.getGregorianChange()));
        GregorianCalendar pureGregorian = utc();
        pureGregorian.setGregorianChange(new Date(Long.MIN_VALUE));
        pureGregorian.set(1500, Calendar.MARCH, 1);
        GregorianCalendar pureJulian = utc();
        pureJulian.setGregorianChange(new Date(Long.MAX_VALUE));
        pureJulian.set(1500, Calendar.MARCH, 1);
        System.out.println("同一天 1500-03-01 纯格里高利历 -> " + fmt.format(new Date(pureGregorian.getTimeInMillis())));
        System.out.println("同一天 1500-03-01 纯儒略历 -> " + fmt.format(new Date(pureJulian.getTimeInMillis())));
        System.out.println("两种历法的毫秒差（天）-> " + (pureJulian.getTimeInMillis() - pureGregorian.getTimeInMillis()) / DAY);
        System.out.println("切换日已设为 Date(Long.MIN_VALUE) -> " + (pureGregorian.getGregorianChange().getTime() == Long.MIN_VALUE));

        section("setTimeZone-basic");
        GregorianCalendar zoneCal = utc();
        zoneCal.setTimeInMillis(0L);
        System.out.println("时区 UTC，1970-01-01T00:00:00Z 的小时 -> " + zoneCal.get(Calendar.HOUR_OF_DAY));
        zoneCal.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        System.out.println("setTimeZone 后 getTimeZone().getID() -> " + zoneCal.getTimeZone().getID());
        System.out.println("同一瞬间在 GMT+8 的小时 -> " + zoneCal.get(Calendar.HOUR_OF_DAY));
        System.out.println("瞬间毫秒值不变 -> " + (zoneCal.getTimeInMillis() == 0L));

        section("setWeekDate-basic");
        GregorianCalendar iso = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.UK);
        iso.clear();
        iso.setWeekDate(2021, 1, Calendar.MONDAY);
        System.out.println("英国 locale 下 setWeekDate(2021, 1, MONDAY) -> " + ymd(iso));
        System.out.println("回读 weekYear=" + iso.getWeekYear() + "，WEEK_OF_YEAR=" + iso.get(Calendar.WEEK_OF_YEAR)
                + "，DAY_OF_WEEK=" + iso.get(Calendar.DAY_OF_WEEK));
        iso.setWeekDate(2020, 53, Calendar.SUNDAY);
        System.out.println("setWeekDate(2020, 53, SUNDAY) -> " + ymd(iso));
        GregorianCalendar lenient = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.UK);
        lenient.clear();
        lenient.setWeekDate(2021, 54, Calendar.MONDAY);
        System.out.println("宽松模式 setWeekDate(2021, 54, MONDAY) 自动调整 -> " + ymd(lenient)
                + "，weekYear=" + lenient.getWeekYear() + "，WEEK_OF_YEAR=" + lenient.get(Calendar.WEEK_OF_YEAR));

        section("setWeekDate-exceptions");
        GregorianCalendar strictIso = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.UK);
        strictIso.clear();
        try {
            strictIso.setWeekDate(2021, 1, 9);
        } catch (IllegalArgumentException e) {
            System.out.println("dayOfWeek=9 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        strictIso.setLenient(false);
        try {
            strictIso.setWeekDate(2021, 54, Calendar.MONDAY);
        } catch (IllegalArgumentException e) {
            System.out.println("非宽松模式下 weekOfYear=54 抛: " + e.getClass().getSimpleName());
        }

        section("toZonedDateTime-basic");
        GregorianCalendar zonedCal = utc();
        zonedCal.set(2024, Calendar.FEBRUARY, 29, 12, 30, 45);
        zonedCal.set(Calendar.MILLISECOND, 123);
        ZonedDateTime zdt = zonedCal.toZonedDateTime();
        System.out.println("UTC 2024-02-29 12:30:45.123 -> " + zdt);
        System.out.println("表示同一瞬间 -> " + (zdt.toInstant().toEpochMilli() == zonedCal.getTimeInMillis()));

        GregorianCalendar oldStyle = utc();
        oldStyle.set(1500, Calendar.JANUARY, 1);
        System.out.println("默认切换日前设置的 1500-01-01（儒略历字段）-> toZonedDateTime: " + oldStyle.toZonedDateTime());
        System.out.println("日历自己的字段仍然是 -> " + ymd(oldStyle));
    }
}
