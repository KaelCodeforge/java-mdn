import java.time.ZoneId;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/** TimeZone 的成员演示：获取时区、偏移、夏令时、显示名与 ZoneId 互转 */
public class TimeZoneJob055 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("TimeZone-overview");
        TimeZone sh = TimeZone.getTimeZone("Asia/Shanghai");
        System.out.println("ID: " + sh.getID());
        System.out.println("原始偏移（小时）: " + sh.getRawOffset() / 3600000);
        TimeZone custom = TimeZone.getTimeZone("GMT-8");
        System.out.println("自定义 ID 归一化: " + custom.getID());
        System.out.println("未知 ID 退化为 GMT: " + TimeZone.getTimeZone("Mars/Olympus").getID());

        section("LONG-basic");
        TimeZone la = TimeZone.getTimeZone("America/Los_Angeles");
        System.out.println("LONG 的值: " + TimeZone.LONG);
        System.out.println("用 LONG 取长名称: " + la.getDisplayName(false, TimeZone.LONG, Locale.US));
        System.out.println("与 SHORT 不同: " + !la.getDisplayName(false, TimeZone.LONG, Locale.US)
                .equals(la.getDisplayName(false, TimeZone.SHORT, Locale.US)));

        section("SHORT-basic");
        System.out.println("SHORT 的值: " + TimeZone.SHORT);
        TimeZone laShort = TimeZone.getTimeZone("America/Los_Angeles");
        System.out.println("用 SHORT 取缩写: " + laShort.getDisplayName(false, TimeZone.SHORT, Locale.US));
        System.out.println("夏令时缩写: " + laShort.getDisplayName(true, TimeZone.SHORT, Locale.US));

        section("TimeZone-constructor");
        TimeZone simple = new SimpleTimeZone(8 * 3600000, "MyZone-8");
        System.out.println("子类 SimpleTimeZone 构造后 ID: " + simple.getID());
        System.out.println("原始偏移: " + simple.getRawOffset());
        System.out.println("是 TimeZone 实例: " + (simple instanceof TimeZone));

        section("clone-basic");
        TimeZone original = TimeZone.getTimeZone("GMT+08:00");
        TimeZone copy = (TimeZone) original.clone();
        copy.setID("Changed");
        System.out.println("克隆后改 ID 只影响副本: " + copy.getID() + " / " + original.getID());
        System.out.println("规则仍与原对象一致: " + copy.hasSameRules(original));
        System.out.println("是不同的对象: " + (copy != original));

        section("getAvailableIDs-all");
        String[] all = TimeZone.getAvailableIDs();
        System.out.println("数量超过 100 个: " + (all.length > 100));
        System.out.println("包含 UTC: " + Arrays.asList(all).contains("UTC"));
        System.out.println("包含 Asia/Shanghai: " + Arrays.asList(all).contains("Asia/Shanghai"));

        section("getAvailableIDs-by-offset");
        String[] plus8 = TimeZone.getAvailableIDs(8 * 3600000);
        System.out.println("东八区 ID 数量大于 0: " + (plus8.length > 0));
        System.out.println("包含 Asia/Shanghai: " + Arrays.asList(plus8).contains("Asia/Shanghai"));
        boolean allMatch = true;
        for (String id : plus8) {
            if (TimeZone.getTimeZone(id).getRawOffset() != 8 * 3600000) {
                allMatch = false;
                break;
            }
        }
        System.out.println("返回的 ID 原始偏移都等于 8 小时: " + allMatch);
        String[] none = TimeZone.getAvailableIDs(0);
        System.out.println("偏移为 0 的 ID 包含 UTC: " + Arrays.asList(none).contains("UTC"));

        section("getDSTSavings-basic");
        System.out.println("America/Los_Angeles 的夏令时增量: "
                + TimeZone.getTimeZone("America/Los_Angeles").getDSTSavings());
        System.out.println("Asia/Shanghai 的夏令时增量: "
                + TimeZone.getTimeZone("Asia/Shanghai").getDSTSavings());
        System.out.println("UTC 的夏令时增量: " + TimeZone.getTimeZone("UTC").getDSTSavings());

        section("getDefault-basic");
        TimeZone d1 = TimeZone.getDefault();
        TimeZone d2 = TimeZone.getDefault();
        System.out.println("默认时区不为 null: " + (d1 != null));
        System.out.println("两次调用返回不同对象（各自是克隆）: " + (d1 != d2));
        System.out.println("两次调用 ID 相同: " + d1.getID().equals(d2.getID()));
        d1.setRawOffset(12345);
        System.out.println("改第一个返回值不影响第二个: " + (d2.getRawOffset() != 12345));

        section("getDisplayName-default");
        TimeZone laDef = TimeZone.getTimeZone("America/Los_Angeles");
        String viaDefault = laDef.getDisplayName();
        String explicit = laDef.getDisplayName(false, TimeZone.LONG,
                Locale.getDefault(Locale.Category.DISPLAY));
        System.out.println("等价于 getDisplayName(false, LONG, 默认 DISPLAY locale): "
                + viaDefault.equals(explicit));
        System.out.println("返回非空字符串: " + (!viaDefault.isEmpty()));

        section("getDisplayName-locale");
        TimeZone laLoc = TimeZone.getTimeZone("America/Los_Angeles");
        System.out.println("Locale.US 长名称: " + laLoc.getDisplayName(Locale.US));
        System.out.println("等价于 getDisplayName(false, LONG, Locale.US): "
                + laLoc.getDisplayName(Locale.US).equals(laLoc.getDisplayName(false, TimeZone.LONG, Locale.US)));
        try {
            laLoc.getDisplayName(null);
        } catch (NullPointerException e) {
            System.out.println("locale 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("getDisplayName-style");
        TimeZone laDefStyle = TimeZone.getTimeZone("America/Los_Angeles");
        System.out.println("与指定默认 DISPLAY locale 的结果一致: "
                + laDefStyle.getDisplayName(false, TimeZone.LONG).equals(
                        laDefStyle.getDisplayName(false, TimeZone.LONG,
                                Locale.getDefault(Locale.Category.DISPLAY))));
        System.out.println("SHORT 与 LONG 不同: "
                + !laDefStyle.getDisplayName(false, TimeZone.SHORT)
                        .equals(laDefStyle.getDisplayName(false, TimeZone.LONG)));
        System.out.println("daylight 参数影响结果: "
                + !laDefStyle.getDisplayName(true, TimeZone.LONG)
                        .equals(laDefStyle.getDisplayName(false, TimeZone.LONG)));
        try {
            laDefStyle.getDisplayName(false, 99);
        } catch (IllegalArgumentException e) {
            System.out.println("非法 style 抛: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("getDisplayName-style-locale");
        TimeZone laAll = TimeZone.getTimeZone("America/Los_Angeles");
        System.out.println("标准时间 LONG: " + laAll.getDisplayName(false, TimeZone.LONG, Locale.US));
        System.out.println("夏令时 LONG: " + laAll.getDisplayName(true, TimeZone.LONG, Locale.US));
        System.out.println("标准时间 SHORT: " + laAll.getDisplayName(false, TimeZone.SHORT, Locale.US));
        System.out.println("夏令时 SHORT: " + laAll.getDisplayName(true, TimeZone.SHORT, Locale.US));
        TimeZone customDisp = TimeZone.getTimeZone("GMT+08:00");
        System.out.println("自定义时区找不到名称时用归一化 ID: "
                + customDisp.getDisplayName(true, TimeZone.LONG, Locale.US));
        try {
            laAll.getDisplayName(false, 7, Locale.US);
        } catch (IllegalArgumentException e) {
            System.out.println("非法 style 抛: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            laAll.getDisplayName(false, TimeZone.LONG, null);
        } catch (NullPointerException e) {
            System.out.println("locale 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("getID-basic");
        System.out.println("内置时区: " + TimeZone.getTimeZone("Asia/Shanghai").getID());
        System.out.println("自定义时区归一化: " + TimeZone.getTimeZone("GMT+10").getID());
        System.out.println("GMT+0010 归一化: " + TimeZone.getTimeZone("GMT+0010").getID());
        System.out.println("无法识别的 ID: " + TimeZone.getTimeZone("No/Such_Zone").getID());

        section("getOffset-long");
        TimeZone laOff = TimeZone.getTimeZone("America/Los_Angeles");
        long jan = 1577836800000L;
        long jul = 1593561600000L;
        System.out.println("2020-01-01T00:00:00Z 偏移: " + laOff.getOffset(jan));
        System.out.println("2020-07-01T00:00:00Z 偏移: " + laOff.getOffset(jul));
        System.out.println("Asia/Shanghai 同一时刻偏移: " + TimeZone.getTimeZone("Asia/Shanghai").getOffset(jan));
        System.out.println("UTC 偏移: " + TimeZone.getTimeZone("UTC").getOffset(jul));

        section("getOffset-calendar");
        TimeZone laCal = TimeZone.getTimeZone("America/Los_Angeles");
        int janOffset = laCal.getOffset(GregorianCalendar.AD, 2020, Calendar.JANUARY, 1, Calendar.WEDNESDAY, 0);
        int julOffset = laCal.getOffset(GregorianCalendar.AD, 2020, Calendar.JULY, 1, Calendar.WEDNESDAY, 0);
        System.out.println("2020 年 1 月 1 日（月从 0 计）偏移: " + janOffset);
        System.out.println("2020 年 7 月 1 日（月从 0 计）偏移: " + julOffset);
        System.out.println("与 getOffset(long) 一致: "
                + (janOffset == laCal.getOffset(jan)) + " / " + (julOffset == laCal.getOffset(jul)));

        section("getRawOffset-basic");
        System.out.println("Asia/Shanghai 原始偏移: " + TimeZone.getTimeZone("Asia/Shanghai").getRawOffset());
        System.out.println("自定义 GMT-05:00 原始偏移: " + TimeZone.getTimeZone("GMT-05:00").getRawOffset());
        System.out.println("夏季 Los Angeles 的原始偏移不受夏令时影响: "
                + TimeZone.getTimeZone("America/Los_Angeles").getRawOffset());

        section("getTimeZone-string");
        System.out.println("内置 ID: " + TimeZone.getTimeZone("America/Los_Angeles").getID());
        System.out.println("自定义 GMT-8: " + TimeZone.getTimeZone("GMT-8").getID());
        System.out.println("自定义 GMT+0010: " + TimeZone.getTimeZone("GMT+0010").getID());
        System.out.println("不认识的 ID 退回 GMT: " + TimeZone.getTimeZone("Not/A_Zone").getID());
        System.out.println("空串也退回 GMT: " + TimeZone.getTimeZone("").getID());

        section("getTimeZone-zoneid");
        System.out.println("Europe/Paris: " + TimeZone.getTimeZone(ZoneId.of("Europe/Paris")).getID());
        System.out.println("偏移量 ZoneId +08:00: " + TimeZone.getTimeZone(ZoneId.of("+08:00")).getID());
        System.out.println("ZoneId Z: " + TimeZone.getTimeZone(ZoneId.of("Z")).getID());
        try {
            TimeZone.getTimeZone((ZoneId) null);
        } catch (NullPointerException e) {
            System.out.println("zoneId 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("hasSameRules-basic");
        TimeZone shBase = TimeZone.getTimeZone("Asia/Shanghai");
        TimeZone sameRules = (TimeZone) shBase.clone();
        sameRules.setID("Asia/Chongqing");
        System.out.println("只有 ID 不同: " + shBase.hasSameRules(sameRules));
        System.out.println("GMT+08:00 与 GMT+08:00 的两个实例: "
                + TimeZone.getTimeZone("GMT+08:00").hasSameRules(TimeZone.getTimeZone("GMT+08:00")));
        System.out.println("原始偏移不同: "
                + TimeZone.getTimeZone("GMT+08:00").hasSameRules(TimeZone.getTimeZone("GMT+09:00")));
        TimeZone phoenix = TimeZone.getTimeZone("America/Phoenix");
        TimeZone denver = TimeZone.getTimeZone("America/Denver");
        System.out.println("Phoenix 与 Denver 原始偏移相同但夏令时规则不同: " + phoenix.hasSameRules(denver));
        System.out.println("参数为 null: " + shBase.hasSameRules(null));
        SimpleTimeZone s1 = new SimpleTimeZone(8 * 3600000, "ZoneA");
        SimpleTimeZone s2 = new SimpleTimeZone(8 * 3600000, "ZoneB");
        System.out.println("SimpleTimeZone 同规则不同 ID: " + s1.hasSameRules(s2));

        section("inDaylightTime-basic");
        TimeZone laDst = TimeZone.getTimeZone("America/Los_Angeles");
        System.out.println("2020-01-01T00:00:00Z 在夏令时: " + laDst.inDaylightTime(new Date(jan)));
        System.out.println("2020-07-01T00:00:00Z 在夏令时: " + laDst.inDaylightTime(new Date(jul)));
        System.out.println("Asia/Shanghai 2020-07-01T00:00:00Z 在夏令时: "
                + TimeZone.getTimeZone("Asia/Shanghai").inDaylightTime(new Date(jul)));

        section("observesDaylightTime-basic");
        System.out.println("America/Los_Angeles: " + TimeZone.getTimeZone("America/Los_Angeles").observesDaylightTime());
        System.out.println("Asia/Shanghai: " + TimeZone.getTimeZone("Asia/Shanghai").observesDaylightTime());
        System.out.println("UTC: " + TimeZone.getTimeZone("UTC").observesDaylightTime());

        section("setDefault-basic");
        TimeZone saved = TimeZone.getDefault();
        TimeZone.setDefault(TimeZone.getTimeZone("GMT+08:00"));
        System.out.println("设置后 getDefault().getID(): " + TimeZone.getDefault().getID());
        TimeZone.setDefault(null);
        TimeZone afterClear = TimeZone.getDefault();
        System.out.println("setDefault(null) 清空缓存后重新得到非 null: " + (afterClear != null));
        TimeZone.setDefault(saved);
        System.out.println("恢复后 ID 与原来一致: " + TimeZone.getDefault().getID().equals(saved.getID()));

        section("setID-basic");
        TimeZone mutable = (TimeZone) TimeZone.getTimeZone("Asia/Shanghai").clone();
        int rawBefore = mutable.getRawOffset();
        mutable.setID("Renamed/Zone");
        System.out.println("新 ID: " + mutable.getID());
        System.out.println("原始偏移没有改变: " + (mutable.getRawOffset() == rawBefore));
        try {
            mutable.setID(null);
        } catch (NullPointerException e) {
            System.out.println("ID 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("setRawOffset-basic");
        TimeZone rawZone = (TimeZone) TimeZone.getTimeZone("UTC").clone();
        rawZone.setRawOffset(3600000);
        System.out.println("设置后的原始偏移: " + rawZone.getRawOffset());
        System.out.println("ID 不变: " + rawZone.getID());
        rawZone.setRawOffset(-18000000);
        System.out.println("负数偏移: " + rawZone.getRawOffset());
        System.out.println("原来的 UTC 没有被改动: " + TimeZone.getTimeZone("UTC").getRawOffset());

        section("toZoneId-basic");
        System.out.println("Asia/Shanghai: " + TimeZone.getTimeZone("Asia/Shanghai").toZoneId());
        System.out.println("UTC: " + TimeZone.getTimeZone("UTC").toZoneId());
        System.out.println("自定义 GMT+08:00: " + TimeZone.getTimeZone("GMT+08:00").toZoneId());
        ZoneId paris = ZoneId.of("Europe/Paris");
        System.out.println("ZoneId 往返一致: " + TimeZone.getTimeZone(paris).toZoneId().equals(paris));

        section("useDaylightTime-basic");
        System.out.println("America/Los_Angeles: " + TimeZone.getTimeZone("America/Los_Angeles").useDaylightTime());
        System.out.println("Asia/Shanghai: " + TimeZone.getTimeZone("Asia/Shanghai").useDaylightTime());
        System.out.println("America/Phoenix: " + TimeZone.getTimeZone("America/Phoenix").useDaylightTime());
        System.out.println("UTC: " + TimeZone.getTimeZone("UTC").useDaylightTime());
    }
}
