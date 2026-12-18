import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class CalendarJob007Methods {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("add-basic");
        Calendar addCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        addCal.clear();
        addCal.set(2024, Calendar.JANUARY, 31);
        addCal.add(Calendar.DAY_OF_MONTH, 1);
        System.out.println("2024-01-31 加 1 天 -> " + addCal.get(Calendar.YEAR) + "-"
                + (addCal.get(Calendar.MONTH) + 1) + "-" + addCal.get(Calendar.DAY_OF_MONTH));
        addCal.clear();
        addCal.set(2024, Calendar.JANUARY, 31);
        addCal.add(Calendar.MONTH, 1);
        System.out.println("2024-01-31 加 1 个月 -> " + addCal.get(Calendar.YEAR) + "-"
                + (addCal.get(Calendar.MONTH) + 1) + "-" + addCal.get(Calendar.DAY_OF_MONTH));
        addCal.clear();
        addCal.set(2024, Calendar.FEBRUARY, 29);
        addCal.add(Calendar.YEAR, -1);
        System.out.println("2024-02-29 减 1 年 -> " + addCal.get(Calendar.YEAR) + "-"
                + (addCal.get(Calendar.MONTH) + 1) + "-" + addCal.get(Calendar.DAY_OF_MONTH));
        addCal.clear();
        addCal.set(2024, Calendar.JUNE, 15);
        addCal.add(Calendar.DAY_OF_MONTH, -5);
        System.out.println("2024-06-15 减 5 天 -> " + addCal.get(Calendar.YEAR) + "-"
                + (addCal.get(Calendar.MONTH) + 1) + "-" + addCal.get(Calendar.DAY_OF_MONTH));

        section("after-basic");
        Calendar afterA = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        afterA.clear();
        afterA.set(2024, Calendar.JUNE, 15);
        Calendar afterB = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        afterB.clear();
        afterB.set(2023, Calendar.JUNE, 15);
        Calendar afterSame = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        afterSame.clear();
        afterSame.set(2024, Calendar.JUNE, 15);
        System.out.println("2024 晚于 2023 -> " + afterA.after(afterB));
        System.out.println("2023 晚于 2024 -> " + afterB.after(afterA));
        System.out.println("同一时刻 after -> " + afterA.after(afterSame));
        System.out.println("传入非 Calendar -> " + afterA.after("2024-06-15"));

        section("before-basic");
        Calendar beforeA = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        beforeA.clear();
        beforeA.set(2024, Calendar.JUNE, 15);
        Calendar beforeB = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        beforeB.clear();
        beforeB.set(2023, Calendar.JUNE, 15);
        Calendar beforeSame = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        beforeSame.clear();
        beforeSame.set(2024, Calendar.JUNE, 15);
        System.out.println("2023 早于 2024 -> " + beforeB.before(beforeA));
        System.out.println("2024 早于 2023 -> " + beforeA.before(beforeB));
        System.out.println("同一时刻 before -> " + beforeA.before(beforeSame));
        System.out.println("传入非 Calendar -> " + beforeA.before("2024-06-15"));

        section("clear-all");
        Calendar clearCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        clearCal.clear();
        clearCal.set(2024, Calendar.JUNE, 15, 10, 30, 0);
        System.out.println("clear 前 isSet(YEAR) = " + clearCal.isSet(Calendar.YEAR));
        clearCal.clear();
        System.out.println("clear 后 isSet(YEAR) = " + clearCal.isSet(Calendar.YEAR)
                + "，isSet(MONTH) = " + clearCal.isSet(Calendar.MONTH));
        System.out.println("字段未定义时按公历默认值求得 " + clearCal.get(Calendar.YEAR) + "-"
                + (clearCal.get(Calendar.MONTH) + 1) + "-" + clearCal.get(Calendar.DAY_OF_MONTH)
                + "，getTimeInMillis() = " + clearCal.getTimeInMillis());

        section("clear-field");
        Calendar clearFieldCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        clearFieldCal.clear();
        clearFieldCal.set(2024, Calendar.JUNE, 15, 10, 30, 0);
        clearFieldCal.clear(Calendar.MONTH);
        System.out.println("clear(MONTH) 后 isSet(YEAR) = " + clearFieldCal.isSet(Calendar.YEAR)
                + "，isSet(MONTH) = " + clearFieldCal.isSet(Calendar.MONTH));
        System.out.println("日期变成 " + clearFieldCal.get(Calendar.YEAR) + "-"
                + (clearFieldCal.get(Calendar.MONTH) + 1) + "-" + clearFieldCal.get(Calendar.DAY_OF_MONTH));
        clearFieldCal.clear(Calendar.HOUR_OF_DAY);
        System.out.println("clear(HOUR_OF_DAY) 后 HOUR_OF_DAY 仍是 " + clearFieldCal.get(Calendar.HOUR_OF_DAY));
        clearFieldCal.set(Calendar.HOUR_OF_DAY, 0);
        System.out.println("set(HOUR_OF_DAY, 0) 后 HOUR_OF_DAY = " + clearFieldCal.get(Calendar.HOUR_OF_DAY));

        section("clone-basic");
        Calendar cloneOrig = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        cloneOrig.clear();
        cloneOrig.set(2024, Calendar.JUNE, 15);
        Calendar cloneCopy = (Calendar) cloneOrig.clone();
        System.out.println("副本与原对象 equals -> " + cloneCopy.equals(cloneOrig));
        System.out.println("是不同的实例 -> " + (cloneCopy != cloneOrig));
        System.out.println("时间值相同 -> " + (cloneCopy.getTimeInMillis() == cloneOrig.getTimeInMillis()));
        cloneCopy.add(Calendar.DAY_OF_MONTH, 1);
        System.out.println("改副本后原对象仍是 " + cloneOrig.get(Calendar.DAY_OF_MONTH) + " 日，副本是 "
                + cloneCopy.get(Calendar.DAY_OF_MONTH) + " 日");

        section("compareTo-basic");
        Calendar cmpA = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        cmpA.clear();
        cmpA.set(2024, Calendar.JUNE, 15);
        Calendar cmpB = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        cmpB.clear();
        cmpB.set(2023, Calendar.JUNE, 15);
        Calendar cmpSame = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        cmpSame.clear();
        cmpSame.set(2024, Calendar.JUNE, 15);
        System.out.println("cmpA.compareTo(cmpSame) = " + cmpA.compareTo(cmpSame));
        System.out.println("cmpA.compareTo(cmpB) = " + cmpA.compareTo(cmpB));
        System.out.println("cmpB.compareTo(cmpA) = " + cmpB.compareTo(cmpA));
        try {
            cmpA.compareTo(null);
        } catch (NullPointerException e) {
            System.out.println("compareTo(null) 抛出 " + e.getClass().getSimpleName());
        }

        section("complete-basic");
        class CompleteProbe extends GregorianCalendar {
            CompleteProbe() { super(TimeZone.getTimeZone("UTC"), Locale.US); }
            boolean fieldsSynced() { return areFieldsSet; }
            int rawField(int field) { return fields[field]; }
            void finishFields() { complete(); }
        }
        CompleteProbe completeCal = new CompleteProbe();
        completeCal.clear();
        completeCal.set(Calendar.YEAR, 2024);
        completeCal.set(Calendar.MONTH, Calendar.JUNE);
        completeCal.set(Calendar.DAY_OF_MONTH, 15);
        System.out.println("complete 前 areFieldsSet = " + completeCal.fieldsSynced()
                + "，fields[DAY_OF_WEEK] = " + completeCal.rawField(Calendar.DAY_OF_WEEK));
        completeCal.finishFields();
        System.out.println("complete 后 areFieldsSet = " + completeCal.fieldsSynced()
                + "，fields[DAY_OF_WEEK] = " + completeCal.rawField(Calendar.DAY_OF_WEEK));
        System.out.println("时间值 = " + completeCal.getTimeInMillis());

        section("computeFields-basic");
        class FieldsComputeProbe extends GregorianCalendar {
            FieldsComputeProbe() { super(TimeZone.getTimeZone("UTC"), Locale.US); }
            int rawField(int field) { return fields[field]; }
            void setRawTime(long millis) { time = millis; isTimeSet = true; areFieldsSet = false; }
            void syncFieldsFromTime() { computeFields(); }
        }
        FieldsComputeProbe computeFieldsCal = new FieldsComputeProbe();
        computeFieldsCal.clear();
        computeFieldsCal.setRawTime(0L);
        computeFieldsCal.syncFieldsFromTime();
        System.out.println("时间值 0 经 computeFields 得到 -> " + computeFieldsCal.rawField(Calendar.YEAR) + "-"
                + (computeFieldsCal.rawField(Calendar.MONTH) + 1) + "-"
                + computeFieldsCal.rawField(Calendar.DAY_OF_MONTH) + " "
                + computeFieldsCal.rawField(Calendar.HOUR_OF_DAY) + ":"
                + computeFieldsCal.rawField(Calendar.MINUTE));
        System.out.println("DAY_OF_WEEK = " + computeFieldsCal.rawField(Calendar.DAY_OF_WEEK)
                + "，Calendar.THURSDAY = " + Calendar.THURSDAY);

        section("computeTime-basic");
        class TimeComputeProbe extends GregorianCalendar {
            TimeComputeProbe() { super(TimeZone.getTimeZone("UTC"), Locale.US); }
            void syncTimeFromFields() { computeTime(); }
        }
        TimeComputeProbe computeTimeCal = new TimeComputeProbe();
        computeTimeCal.clear();
        computeTimeCal.set(2024, Calendar.JUNE, 15);
        computeTimeCal.syncTimeFromFields();
        System.out.println("2024-06-15 00:00:00 UTC 的毫秒时间值 = " + computeTimeCal.getTimeInMillis());
        computeTimeCal.set(Calendar.DAY_OF_MONTH, 16);
        computeTimeCal.syncTimeFromFields();
        System.out.println("改成 16 日后 = " + computeTimeCal.getTimeInMillis());

        section("equals-basic");
        Calendar equalsA = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        equalsA.clear();
        equalsA.set(2024, Calendar.JUNE, 15);
        Calendar equalsB = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        equalsB.clear();
        equalsB.set(2024, Calendar.JUNE, 15);
        Calendar equalsEarlier = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        equalsEarlier.clear();
        equalsEarlier.set(2023, Calendar.JUNE, 15);
        Calendar equalsOtherZone = new GregorianCalendar(TimeZone.getTimeZone("GMT+08:00"), Locale.US);
        equalsOtherZone.clear();
        equalsOtherZone.set(2024, Calendar.JUNE, 15, 8, 0, 0);
        Calendar equalsNonLenient = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        equalsNonLenient.clear();
        equalsNonLenient.set(2024, Calendar.JUNE, 15);
        equalsNonLenient.setLenient(false);
        System.out.println("相同系统、时刻与时区 -> " + equalsA.equals(equalsB));
        System.out.println("时刻不同 -> " + equalsA.equals(equalsEarlier));
        System.out.println("同一时刻但时区不同 -> " + equalsA.equals(equalsOtherZone)
                + "，compareTo = " + equalsA.compareTo(equalsOtherZone));
        System.out.println("lenient 设置不同 -> " + equalsA.equals(equalsNonLenient));
        System.out.println("传入非 Calendar -> " + equalsA.equals("2024-06-15"));

        section("get-basic");
        Calendar getCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        getCal.clear();
        getCal.set(2024, Calendar.JUNE, 15, 13, 30, 45);
        System.out.println("YEAR=" + getCal.get(Calendar.YEAR) + " MONTH=" + getCal.get(Calendar.MONTH)
                + " DAY_OF_MONTH=" + getCal.get(Calendar.DAY_OF_MONTH));
        System.out.println("HOUR_OF_DAY=" + getCal.get(Calendar.HOUR_OF_DAY)
                + " MINUTE=" + getCal.get(Calendar.MINUTE) + " SECOND=" + getCal.get(Calendar.SECOND));
        try {
            getCal.get(-1);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("get(-1) 抛出 " + e.getClass().getSimpleName() + "，消息：" + e.getMessage());
        }
        try {
            getCal.get(Calendar.FIELD_COUNT);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("get(FIELD_COUNT) 抛出 " + e.getClass().getSimpleName() + "，消息：" + e.getMessage());
        }

        section("getActualMaximum-basic");
        Calendar maxCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        maxCal.clear();
        maxCal.set(2024, Calendar.JUNE, 1);
        System.out.println("2024 年 6 月 DAY_OF_MONTH：getActualMaximum = " + maxCal.getActualMaximum(Calendar.DAY_OF_MONTH)
                + "，getMaximum = " + maxCal.getMaximum(Calendar.DAY_OF_MONTH));
        maxCal.clear();
        maxCal.set(2024, Calendar.FEBRUARY, 1);
        System.out.println("2024 年 2 月（闰年）DAY_OF_MONTH 实际上限 = " + maxCal.getActualMaximum(Calendar.DAY_OF_MONTH));
        maxCal.clear();
        maxCal.set(2023, Calendar.FEBRUARY, 1);
        System.out.println("2023 年 2 月（平年）DAY_OF_MONTH 实际上限 = " + maxCal.getActualMaximum(Calendar.DAY_OF_MONTH));
        System.out.println("MONTH 的实际上限 = " + maxCal.getActualMaximum(Calendar.MONTH));
    }
}
