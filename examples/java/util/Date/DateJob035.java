import java.time.Instant;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

public class DateJob035 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static String fields(Date d) {
        return d.getYear() + "/" + (d.getMonth() + 1) + "/" + d.getDate()
                + " " + d.getHours() + ":" + d.getMinutes() + ":" + d.getSeconds();
    }

    public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        section("class-overview");
        Date epoch = new Date(0L);
        System.out.println("new Date(0L).getTime() -> " + epoch.getTime());
        Date fromInstant = Date.from(Instant.ofEpochMilli(1_234_567_890_123L));
        System.out.println("Date.from(Instant.ofEpochMilli(...)).getTime() -> " + fromInstant.getTime());
        System.out.println("Date 精确到毫秒，负数时间戳也合法 -> " + new Date(-1L).getTime());

        section("constructors-now");
        long before = System.currentTimeMillis();
        Date now = new Date();
        long after = System.currentTimeMillis();
        System.out.println("new Date() 落在调用前后之间 -> " + (now.getTime() >= before && now.getTime() <= after));

        section("constructors-epoch");
        System.out.println("new Date(0L).getTime() -> " + new Date(0L).getTime());
        System.out.println("new Date(1000L).getTime() -> " + new Date(1000L).getTime());
        System.out.println("new Date(-1L).getTime() -> " + new Date(-1L).getTime());

        section("constructors-fields");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        Date day = new Date(95, 7, 12);
        Date minute = new Date(95, 7, 12, 13, 30);
        Date secondDate = new Date(95, 7, 12, 13, 30, 45);
        System.out.println("new Date(95, 7, 12) -> " + fields(day));
        System.out.println("new Date(95, 7, 12, 13, 30) -> " + fields(minute));
        System.out.println("new Date(95, 7, 12, 13, 30, 45) -> " + fields(secondDate));
        System.out.println("与 Date.UTC(95, 7, 12, 0, 0, 0) 一致 -> "
                + (day.getTime() == Date.UTC(95, 7, 12, 0, 0, 0)));

        section("constructors-string");
        Date parsed = new Date("Sat, 12 Aug 1995 13:30:00 GMT");
        System.out.println("new Date(\"Sat, 12 Aug 1995 13:30:00 GMT\").getTime() -> " + parsed.getTime());
        System.out.println("与 Date.UTC(95, 7, 12, 13, 30, 0) 一致 -> "
                + (parsed.getTime() == Date.UTC(95, 7, 12, 13, 30, 0)));
        try {
            new Date("not a date");
        } catch (IllegalArgumentException ex) {
            System.out.println("非法字符串 -> " + ex.getClass().getName());
        }

        section("UTC-basic");
        TimeZone.setDefault(TimeZone.getTimeZone("GMT+08:00"));
        long utc = Date.UTC(95, 7, 12, 13, 30, 0);
        long local = new Date(95, 7, 12, 13, 30, 0).getTime();
        System.out.println("Date.UTC(95, 7, 12, 13, 30, 0) -> " + utc);
        System.out.println("同一组字段的本地构造器（GMT+08） -> " + local);
        System.out.println("UTC 结果比 GMT+08 本地构造的结果早 8 小时 -> " + (utc - local == 8L * 60 * 60 * 1000));
        System.out.println("Date.UTC(70, 0, 1, 0, 0, 0) -> " + Date.UTC(70, 0, 1, 0, 0, 0));
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        section("after-basic");
        Date early = new Date(1000L);
        Date late = new Date(2000L);
        System.out.println("late.after(early) -> " + late.after(early));
        System.out.println("early.after(late) -> " + early.after(late));
        System.out.println("early.after(new Date(1000L)) -> " + early.after(new Date(1000L)));
        try {
            early.after(null);
        } catch (NullPointerException ex) {
            System.out.println("early.after(null) -> " + ex.getClass().getName());
        }

        section("before-basic");
        Date first = new Date(1000L);
        Date second = new Date(2000L);
        System.out.println("first.before(second) -> " + first.before(second));
        System.out.println("second.before(first) -> " + second.before(first));
        System.out.println("first.before(new Date(1000L)) -> " + first.before(new Date(1000L)));
        try {
            first.before(null);
        } catch (NullPointerException ex) {
            System.out.println("first.before(null) -> " + ex.getClass().getName());
        }

        section("clone-basic");
        Date original = new Date(1000L);
        Date copy = (Date) original.clone();
        System.out.println("copy.getTime() -> " + copy.getTime());
        System.out.println("copy 与 original 不是同一对象 -> " + (copy != original));
        copy.setTime(5000L);
        System.out.println("修改 copy 不影响 original -> " + original.getTime());

        section("compareTo-basic");
        Date base = new Date(1000L);
        Date same = new Date(1000L);
        Date later = new Date(2000L);
        System.out.println("相等 -> " + base.compareTo(same));
        System.out.println("更早 -> " + Integer.signum(base.compareTo(later)));
        System.out.println("更晚 -> " + Integer.signum(later.compareTo(base)));
        try {
            base.compareTo(null);
        } catch (NullPointerException ex) {
            System.out.println("compareTo(null) -> " + ex.getClass().getName());
        }

        section("equals-basic");
        Date a = new Date(123456789L);
        Date b = new Date(123456789L);
        Date c = new Date(123456790L);
        System.out.println("a.equals(b) -> " + a.equals(b));
        System.out.println("a.equals(c) -> " + a.equals(c));
        System.out.println("a.equals(null) -> " + a.equals(null));
        System.out.println("a.equals(\"123456789\") -> " + a.equals("123456789"));

        section("from-basic");
        Date converted = Date.from(Instant.ofEpochMilli(1_234_567_890_123L));
        System.out.println("Date.from(1234567890123ms).getTime() -> " + converted.getTime());
        Date truncated = Date.from(Instant.ofEpochSecond(1L, 123_456_789L));
        System.out.println("1s + 123456789ns 截断后 -> " + truncated.getTime() + " ms");
        Date exact = Date.from(Instant.ofEpochSecond(1L, 999_000_000L));
        System.out.println("1s + 999000000ns -> " + exact.getTime() + " ms");
        try {
            Date.from(null);
        } catch (NullPointerException ex) {
            System.out.println("Date.from(null) -> " + ex.getClass().getName());
        }
        try {
            Date.from(Instant.MAX);
        } catch (IllegalArgumentException ex) {
            System.out.println("Date.from(Instant.MAX) -> " + ex.getClass().getName()
                    + "，原因 " + ex.getCause().getClass().getSimpleName());
        }

        section("getDate-basic");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        Date date = new Date(124, 2, 15, 13, 45, 30);
        System.out.println("2024-03-15 13:45:30 UTC 的 getDate() -> " + date.getDate());
        Date nearMidnight = new Date(124, 2, 15, 20, 0, 0);
        TimeZone.setDefault(TimeZone.getTimeZone("GMT+08:00"));
        System.out.println("同一时刻在 GMT+08 下的 getDate() -> " + nearMidnight.getDate());
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        section("getDay-basic");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        System.out.println("2024-03-15（周五） -> " + new Date(124, 2, 15, 13, 45, 30).getDay());
        System.out.println("2024-03-17（周日） -> " + new Date(124, 2, 17, 0, 0, 0).getDay());
        System.out.println("1970-01-01（周四） -> " + new Date(0L).getDay());

        section("getHours-basic");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        Date time = new Date(124, 2, 15, 13, 45, 30);
        System.out.println("2024-03-15 13:45:30 UTC 的 getHours() -> " + time.getHours());
        Date lateEvening = new Date(124, 2, 15, 23, 30, 0);
        TimeZone.setDefault(TimeZone.getTimeZone("GMT+08:00"));
        System.out.println("23:30 UTC 在 GMT+08 下的 getHours() -> " + lateEvening.getHours());
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        section("getMinutes-basic");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        System.out.println("13:45:30 的 getMinutes() -> " + new Date(124, 2, 15, 13, 45, 30).getMinutes());
        System.out.println("整点的 getMinutes() -> " + new Date(124, 2, 15, 13, 0, 30).getMinutes());
        System.out.println("59 分的 getMinutes() -> " + new Date(124, 2, 15, 13, 59, 30).getMinutes());

        section("getMonth-basic");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        Date march = new Date(124, 2, 15, 13, 45, 30);
        System.out.println("2024 年 3 月的 getMonth() -> " + march.getMonth());
        System.out.println("2024 年 1 月的 getMonth() -> " + new Date(124, 0, 15).getMonth());
        System.out.println("2024 年 12 月的 getMonth() -> " + new Date(124, 11, 15).getMonth());

        section("getSeconds-basic");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        System.out.println("13:45:30 的 getSeconds() -> " + new Date(124, 2, 15, 13, 45, 30).getSeconds());
        System.out.println("13:45:59 的 getSeconds() -> " + new Date(124, 2, 15, 13, 45, 59).getSeconds());
        System.out.println("13:45:00 的 getSeconds() -> " + new Date(124, 2, 15, 13, 45, 0).getSeconds());

        section("getTime-basic");
        System.out.println("new Date(0L).getTime() -> " + new Date(0L).getTime());
        System.out.println("new Date(1234567890123L).getTime() -> " + new Date(1234567890123L).getTime());
        Date mutable = new Date(0L);
        mutable.setTime(42L);
        System.out.println("setTime(42L) 后 getTime() -> " + mutable.getTime());

        section("getTimezoneOffset-basic");
        TimeZone.setDefault(new SimpleTimeZone(8 * 60 * 60 * 1000, "GMT+08"));
        System.out.println("东八区 getTimezoneOffset() -> " + new Date(124, 2, 15, 13, 45, 30).getTimezoneOffset());
        TimeZone.setDefault(new SimpleTimeZone(-5 * 60 * 60 * 1000, "GMT-05"));
        System.out.println("西五区 getTimezoneOffset() -> " + new Date(0L).getTimezoneOffset());
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        System.out.println("UTC getTimezoneOffset() -> " + new Date(0L).getTimezoneOffset());

        section("getYear-basic");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        System.out.println("2024 年的 getYear() -> " + new Date(124, 2, 15, 13, 45, 30).getYear());
        System.out.println("1970-01-01 的 getYear() -> " + new Date(0L).getYear());
        System.out.println("1900-01-01 的 getYear() -> " + new Date(0, 0, 1).getYear());

        section("hashCode-basic");
        long millis = 1234567890123L;
        Date hashed = new Date(millis);
        int expected = (int) (millis ^ (millis >>> 32));
        System.out.println("hashCode() -> " + hashed.hashCode());
        System.out.println("按公式计算 -> " + expected);
        System.out.println("与等值 Date 的哈希相同 -> " + (hashed.hashCode() == new Date(millis).hashCode()));

        section("parse-basic");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        long gmt = Date.parse("Sat, 12 Aug 1995 13:30:00 GMT");
        System.out.println("Date.parse(\"Sat, 12 Aug 1995 13:30:00 GMT\") -> " + gmt);
        System.out.println("与 Date.UTC(95, 7, 12, 13, 30, 0) 一致 -> " + (gmt == Date.UTC(95, 7, 12, 13, 30, 0)));
        long withOffset = Date.parse("Sat, 12 Aug 1995 13:30:00 GMT+0430");
        System.out.println("带 GMT+0430 偏移 -> " + withOffset);
        System.out.println("gmt - withOffset（毫秒） -> " + (gmt - withOffset));
        long localParsed = Date.parse("12 Aug 1995 13:30:00");
        System.out.println("不写时区按本地（UTC）解释，与 GMT 一致 -> " + (localParsed == gmt));
        long parenthesized = Date.parse("Sat, 12 Aug 1995 13:30:00 GMT (comment ignored)");
        System.out.println("括号内容被忽略 -> " + (parenthesized == gmt));
        try {
            Date.parse("not a date");
        } catch (IllegalArgumentException ex) {
            System.out.println("Date.parse(\"not a date\") -> " + ex.getClass().getName());
        }

        section("setDate-basic");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        Date d = new Date(124, 3, 30, 10, 20, 30);
        System.out.println("原值 2024-04-30 10:20:30 -> " + fields(d));
        d.setDate(31);
        System.out.println("setDate(31) 后（4 月只有 30 天） -> " + fields(d));
        System.out.println("时分秒保持不变 -> " + (d.getHours() == 10 && d.getMinutes() == 20 && d.getSeconds() == 30));
        d.setDate(1);
        System.out.println("再 setDate(1) -> " + fields(d));

        section("setHours-basic");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        Date timed = new Date(124, 2, 15, 10, 20, 30);
        timed.setHours(23);
        System.out.println("setHours(23) 后 -> " + fields(timed));
        System.out.println("日期与分秒不变 -> " + (timed.getYear() == 124 && timed.getMonth() == 2
                && timed.getDate() == 15 && timed.getMinutes() == 20 && timed.getSeconds() == 30));

        section("setMinutes-basic");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        Date minutesDate = new Date(124, 2, 15, 10, 20, 30);
        minutesDate.setMinutes(59);
        System.out.println("setMinutes(59) 后 -> " + fields(minutesDate));
        System.out.println("时分秒外的字段不变 -> " + (minutesDate.getYear() == 124 && minutesDate.getMonth() == 2
                && minutesDate.getDate() == 15 && minutesDate.getHours() == 10 && minutesDate.getSeconds() == 30));
    }
}
