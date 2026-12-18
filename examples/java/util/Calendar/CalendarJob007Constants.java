import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class CalendarJob007Constants {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("thursday-basic");
        Calendar thursdayCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        thursdayCal.clear();
        thursdayCal.set(2024, Calendar.JUNE, 20);
        System.out.println("Calendar.THURSDAY = " + Calendar.THURSDAY);
        System.out.println("2024-06-20 的 DAY_OF_WEEK = " + thursdayCal.get(Calendar.DAY_OF_WEEK));
        System.out.println("2024-06-20 是周四 -> " + (thursdayCal.get(Calendar.DAY_OF_WEEK) == Calendar.THURSDAY));
        thursdayCal.set(2024, Calendar.JUNE, 19);
        System.out.println("2024-06-19 是周四 -> " + (thursdayCal.get(Calendar.DAY_OF_WEEK) == Calendar.THURSDAY));
        System.out.println("THURSDAY == SUNDAY + 4 -> " + (Calendar.THURSDAY == Calendar.SUNDAY + 4));

        section("tuesday-basic");
        Calendar tuesdayCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        tuesdayCal.clear();
        tuesdayCal.set(2024, Calendar.JUNE, 18);
        System.out.println("Calendar.TUESDAY = " + Calendar.TUESDAY);
        System.out.println("2024-06-18 的 DAY_OF_WEEK = " + tuesdayCal.get(Calendar.DAY_OF_WEEK));
        System.out.println("2024-06-18 是周二 -> " + (tuesdayCal.get(Calendar.DAY_OF_WEEK) == Calendar.TUESDAY));
        tuesdayCal.set(2024, Calendar.JUNE, 19);
        System.out.println("2024-06-19 是周二 -> " + (tuesdayCal.get(Calendar.DAY_OF_WEEK) == Calendar.TUESDAY));
        System.out.println("TUESDAY == SUNDAY + 2 -> " + (Calendar.TUESDAY == Calendar.SUNDAY + 2));

        section("wednesday-basic");
        Calendar wednesdayCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        wednesdayCal.clear();
        wednesdayCal.set(2024, Calendar.JUNE, 19);
        System.out.println("Calendar.WEDNESDAY = " + Calendar.WEDNESDAY);
        System.out.println("2024-06-19 的 DAY_OF_WEEK = " + wednesdayCal.get(Calendar.DAY_OF_WEEK));
        System.out.println("2024-06-19 是周三 -> " + (wednesdayCal.get(Calendar.DAY_OF_WEEK) == Calendar.WEDNESDAY));
        wednesdayCal.set(2024, Calendar.JUNE, 20);
        System.out.println("2024-06-20 是周三 -> " + (wednesdayCal.get(Calendar.DAY_OF_WEEK) == Calendar.WEDNESDAY));
        System.out.println("WEDNESDAY == TUESDAY + 1 -> " + (Calendar.WEDNESDAY == Calendar.TUESDAY + 1));

        section("undecimber-basic");
        Calendar undecimberCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        undecimberCal.clear();
        System.out.println("Calendar.UNDECIMBER = " + Calendar.UNDECIMBER);
        System.out.println("UNDECIMBER == DECEMBER + 1 -> " + (Calendar.UNDECIMBER == Calendar.DECEMBER + 1));
        System.out.println("公历 MONTH 的实际上限 = " + undecimberCal.getActualMaximum(Calendar.MONTH));
        undecimberCal.set(2024, Calendar.UNDECIMBER, 15);
        System.out.println("把月份设为 UNDECIMBER 后 -> " + undecimberCal.get(Calendar.YEAR) + "-"
                + (undecimberCal.get(Calendar.MONTH) + 1) + "-" + undecimberCal.get(Calendar.DAY_OF_MONTH));

        section("year-basic");
        Calendar yearCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        yearCal.clear();
        yearCal.set(2024, Calendar.JUNE, 15);
        System.out.println("Calendar.YEAR = " + Calendar.YEAR + "，Calendar.ERA = " + Calendar.ERA);
        System.out.println("get(YEAR) = " + yearCal.get(Calendar.YEAR));
        System.out.println("get(ERA) == GregorianCalendar.AD -> " + (yearCal.get(Calendar.ERA) == GregorianCalendar.AD));
        yearCal.set(Calendar.YEAR, 2000);
        System.out.println("set(YEAR, 2000) 后 -> " + yearCal.get(Calendar.YEAR) + "-"
                + (yearCal.get(Calendar.MONTH) + 1) + "-" + yearCal.get(Calendar.DAY_OF_MONTH));

        section("zone-offset-basic");
        Calendar utcCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        utcCal.clear();
        utcCal.set(2024, Calendar.JUNE, 15, 12, 0, 0);
        System.out.println("Calendar.ZONE_OFFSET = " + Calendar.ZONE_OFFSET);
        System.out.println("UTC 时区 get(ZONE_OFFSET) = " + utcCal.get(Calendar.ZONE_OFFSET));
        Calendar shanghaiCal = new GregorianCalendar(TimeZone.getTimeZone("GMT+08:00"), Locale.US);
        shanghaiCal.clear();
        shanghaiCal.set(2024, Calendar.JUNE, 15, 12, 0, 0);
        System.out.println("GMT+08:00 时区 get(ZONE_OFFSET) = " + shanghaiCal.get(Calendar.ZONE_OFFSET));
        System.out.println("GMT+08:00 时区 get(DST_OFFSET) = " + shanghaiCal.get(Calendar.DST_OFFSET));

        section("week-of-year-basic");
        Calendar weekYearCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        weekYearCal.setFirstDayOfWeek(Calendar.MONDAY);
        weekYearCal.setMinimalDaysInFirstWeek(4);
        weekYearCal.clear();
        weekYearCal.set(2024, Calendar.JANUARY, 1);
        System.out.println("Calendar.WEEK_OF_YEAR = " + Calendar.WEEK_OF_YEAR);
        System.out.println("2024-01-01（周一）的 WEEK_OF_YEAR = " + weekYearCal.get(Calendar.WEEK_OF_YEAR));
        weekYearCal.set(2024, Calendar.JANUARY, 8);
        System.out.println("2024-01-08（周一）的 WEEK_OF_YEAR = " + weekYearCal.get(Calendar.WEEK_OF_YEAR));
        weekYearCal.set(2023, Calendar.DECEMBER, 31);
        System.out.println("2023-12-31（周日）的 WEEK_OF_YEAR = " + weekYearCal.get(Calendar.WEEK_OF_YEAR)
                + "，YEAR = " + weekYearCal.get(Calendar.YEAR));
        weekYearCal.set(2024, Calendar.JANUARY, 3);
        System.out.println("2024-01-03（周三）的 WEEK_OF_YEAR = " + weekYearCal.get(Calendar.WEEK_OF_YEAR));

        section("week-of-month-basic");
        Calendar weekMonthCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        weekMonthCal.setFirstDayOfWeek(Calendar.SUNDAY);
        weekMonthCal.setMinimalDaysInFirstWeek(1);
        weekMonthCal.clear();
        weekMonthCal.set(2024, Calendar.JUNE, 1);
        System.out.println("Calendar.WEEK_OF_MONTH = " + Calendar.WEEK_OF_MONTH);
        System.out.println("2024-06-01（周六）的 WEEK_OF_MONTH = " + weekMonthCal.get(Calendar.WEEK_OF_MONTH));
        weekMonthCal.set(2024, Calendar.JUNE, 2);
        System.out.println("2024-06-02（周日）的 WEEK_OF_MONTH = " + weekMonthCal.get(Calendar.WEEK_OF_MONTH));
        weekMonthCal.set(2024, Calendar.JUNE, 15);
        System.out.println("2024-06-15（周六）的 WEEK_OF_MONTH = " + weekMonthCal.get(Calendar.WEEK_OF_MONTH));
        weekMonthCal.set(2024, Calendar.JUNE, 30);
        System.out.println("2024-06-30（周日）的 WEEK_OF_MONTH = " + weekMonthCal.get(Calendar.WEEK_OF_MONTH));

        section("fields-basic");
        class FieldsProbe extends GregorianCalendar {
            FieldsProbe() { super(TimeZone.getTimeZone("UTC"), Locale.US); }
            int rawField(int field) { return fields[field]; }
            int fieldCount() { return fields.length; }
        }
        FieldsProbe fieldsCal = new FieldsProbe();
        fieldsCal.clear();
        System.out.println("fields 长度 = " + fieldsCal.fieldCount() + "，Calendar.FIELD_COUNT = " + Calendar.FIELD_COUNT);
        System.out.println("clear 后 fields[YEAR] = " + fieldsCal.rawField(Calendar.YEAR));
        fieldsCal.set(2024, Calendar.JUNE, 15);
        System.out.println("set 后 fields[YEAR]/[MONTH]/[DAY_OF_MONTH] = " + fieldsCal.rawField(Calendar.YEAR) + "/"
                + fieldsCal.rawField(Calendar.MONTH) + "/" + fieldsCal.rawField(Calendar.DAY_OF_MONTH));
        System.out.println("尚未计算时 fields[DAY_OF_WEEK] = " + fieldsCal.rawField(Calendar.DAY_OF_WEEK));
        System.out.println("get(DAY_OF_WEEK) = " + fieldsCal.get(Calendar.DAY_OF_WEEK)
                + "，之后 fields[DAY_OF_WEEK] = " + fieldsCal.rawField(Calendar.DAY_OF_WEEK));

        section("areFieldsSet-basic");
        class SyncProbe extends GregorianCalendar {
            SyncProbe() { super(TimeZone.getTimeZone("UTC"), Locale.US); }
            boolean fieldsSynced() { return areFieldsSet; }
        }
        SyncProbe syncCal = new SyncProbe();
        syncCal.clear();
        System.out.println("clear 后 areFieldsSet = " + syncCal.fieldsSynced());
        syncCal.set(2024, Calendar.JUNE, 15);
        System.out.println("set 后 areFieldsSet = " + syncCal.fieldsSynced());
        syncCal.get(Calendar.YEAR);
        System.out.println("读取字段后 areFieldsSet = " + syncCal.fieldsSynced());
        syncCal.set(Calendar.MONTH, Calendar.DECEMBER);
        System.out.println("再次 set 后 areFieldsSet = " + syncCal.fieldsSynced());
    }
}
