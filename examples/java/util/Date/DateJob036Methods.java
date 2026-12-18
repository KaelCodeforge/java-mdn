import java.time.Instant;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class DateJob036Methods {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static String fields(Date d) {
        return d.getYear() + "/" + (d.getMonth() + 1) + "/" + d.getDate()
                + " " + d.getHours() + ":" + d.getMinutes() + ":" + d.getSeconds();
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        section("setMonth-basic");
        Date date = new Date(124, 2, 15, 10, 20, 30);
        System.out.println("原值 2024-03-15 10:20:30 -> " + fields(date));
        date.setMonth(5);
        System.out.println("setMonth(5) 后 -> " + fields(date));
        date.setMonth(0);
        System.out.println("setMonth(0) 后（0 表示一月） -> " + fields(date));
        date.setMonth(11);
        System.out.println("setMonth(11) 后（11 表示十二月） -> " + fields(date));

        section("setMonth-rollover");
        Date october31 = new Date(124, 9, 31, 8, 0, 0);
        System.out.println("原值 2024-10-31 08:00:00 -> " + fields(october31));
        october31.setMonth(5);
        System.out.println("setMonth(5) 后（六月只有 30 天） -> " + fields(october31));
        Date overflow = new Date(124, 2, 15, 10, 20, 30);
        overflow.setMonth(12);
        System.out.println("setMonth(12) 进位后 -> " + fields(overflow));

        section("setSeconds-basic");
        Date timed = new Date(124, 2, 15, 10, 20, 30);
        timed.setSeconds(45);
        System.out.println("setSeconds(45) 后 -> " + fields(timed));
        System.out.println("其余字段保持不变 -> " + (timed.getYear() == 124 && timed.getMonth() == 2
                && timed.getDate() == 15 && timed.getHours() == 10 && timed.getMinutes() == 20));
        timed.setSeconds(0);
        System.out.println("setSeconds(0) 后 -> " + fields(timed));
        timed.setSeconds(59);
        System.out.println("setSeconds(59) 后 -> " + fields(timed));

        section("setTime-basic");
        Date mutable = new Date(0L);
        System.out.println("new Date(0L).getTime() -> " + mutable.getTime());
        mutable.setTime(1234567890123L);
        System.out.println("setTime(1234567890123L).getTime() -> " + mutable.getTime());
        System.out.println("返回 void，修改的是原对象 -> " + fields(mutable));
        mutable.setTime(-1000L);
        System.out.println("setTime(-1000L) 后 -> " + java.time.Instant.ofEpochMilli(mutable.getTime()));

        section("setYear-basic");
        Date y = new Date(124, 2, 15, 10, 20, 30);
        System.out.println("原值 2024-03-15 10:20:30 -> " + fields(y));
        y.setYear(95);
        System.out.println("setYear(95) 后（95 + 1900 = 1995） -> " + fields(y));
        y.setYear(100);
        System.out.println("setYear(100) 后 -> " + fields(y));
        System.out.println("月日时分秒保持不变 -> " + (y.getMonth() == 2 && y.getDate() == 15
                && y.getHours() == 10 && y.getMinutes() == 20 && y.getSeconds() == 30));

        section("setYear-leap");
        Date leapDay = new Date(124, 1, 29, 0, 0, 0);
        System.out.println("2024-02-29 是闰日 -> " + fields(leapDay));
        leapDay.setYear(99);
        System.out.println("setYear(99) 改到非闰年 1999 后 -> " + fields(leapDay));

        section("toGMTString-basic");
        Date gmt = new Date(124, 2, 15, 13, 45, 30);
        System.out.println("toGMTString() -> " + gmt.toGMTString());
        System.out.println("Early epoch -> " + new Date(0L).toGMTString());
        Date singleDigitDay = new Date(124, 2, 5, 1, 2, 3);
        System.out.println("个位数日期 -> " + singleDigitDay.toGMTString());
        TimeZone.setDefault(TimeZone.getTimeZone("GMT+08:00"));
        System.out.println("换默认时区后结果不变 -> " + new Date(124, 2, 15, 21, 45, 30).toGMTString());
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        section("toInstant-basic");
        Date d = new Date(1234567890123L);
        Instant instant = d.toInstant();
        System.out.println("new Date(1234567890123L).toInstant() -> " + instant);
        System.out.println("同一时刻 -> " + (instant.toEpochMilli() == d.getTime()));
        System.out.println("new Date(0L).toInstant() -> " + new Date(0L).toInstant());
        System.out.println("new Date(-1L).toInstant() -> " + new Date(-1L).toInstant());
        Date roundTrip = Date.from(instant);
        System.out.println("再经 Date.from 往返相等 -> " + roundTrip.equals(d));

        section("toLocaleString-basic");
        Date local = new Date(124, 2, 15, 13, 45, 30);
        System.out.println("Locale.US + UTC -> " + local.toLocaleString());
        Locale.setDefault(Locale.FRANCE);
        TimeZone.setDefault(TimeZone.getTimeZone("Europe/Paris"));
        System.out.println("Locale.FRANCE + Europe/Paris -> " + new Date(124, 2, 15, 13, 45, 30).toLocaleString());
        Locale.setDefault(Locale.US);
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        section("toString-basic");
        Date formatted = new Date(124, 2, 15, 13, 45, 30);
        System.out.println("toString() -> " + formatted.toString());
        System.out.println("epoch -> " + new Date(0L).toString());
        Date fixed = new Date(1710510330000L);
        System.out.println("同一时刻 UTC -> " + fixed.toString());
        TimeZone.setDefault(TimeZone.getTimeZone("GMT+08:00"));
        System.out.println("同一时刻 GMT+08 -> " + fixed.toString());
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
    }
}
