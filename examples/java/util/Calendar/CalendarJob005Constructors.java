import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

public class CalendarJob005Constructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class DemoCalendar extends Calendar {
        DemoCalendar() {
            super();
        }

        DemoCalendar(TimeZone zone, Locale locale) {
            super(zone, locale);
        }

        protected void computeTime() {
            throw new UnsupportedOperationException("demo only");
        }

        protected void computeFields() {
            throw new UnsupportedOperationException("demo only");
        }

        public void add(int field, int amount) {
            throw new UnsupportedOperationException("demo only");
        }

        public void roll(int field, boolean up) {
            throw new UnsupportedOperationException("demo only");
        }

        public int getMinimum(int field) {
            return 0;
        }

        public int getMaximum(int field) {
            return 0;
        }

        public int getGreatestMinimum(int field) {
            return 0;
        }

        public int getLeastMaximum(int field) {
            return 0;
        }
    }

    public static void main(String[] args) {
        section("constructors-default");
        DemoCalendar defaultCal = new DemoCalendar();
        Calendar factory = Calendar.getInstance();
        System.out.println("时区是默认时区 -> " + defaultCal.getTimeZone().equals(TimeZone.getDefault()));
        System.out.println("一周第一天与 Calendar.getInstance() 一致 -> " + (defaultCal.getFirstDayOfWeek() == factory.getFirstDayOfWeek()));
        System.out.println("第一周最少天数与 Calendar.getInstance() 一致 -> " + (defaultCal.getMinimalDaysInFirstWeek() == factory.getMinimalDaysInFirstWeek()));
        System.out.println("默认是宽松模式 -> " + defaultCal.isLenient());

        section("constructors-zone-locale");
        DemoCalendar usCal = new DemoCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        System.out.println("时区 id = " + usCal.getTimeZone().getID());
        System.out.println("Locale.US 一周第一天 = " + usCal.getFirstDayOfWeek() + "（SUNDAY = " + Calendar.SUNDAY + "）");
        System.out.println("Locale.US 第一周最少天数 = " + usCal.getMinimalDaysInFirstWeek());
        DemoCalendar frCal = new DemoCalendar(TimeZone.getTimeZone("UTC"), Locale.FRANCE);
        System.out.println("Locale.FRANCE 一周第一天 = " + frCal.getFirstDayOfWeek() + "（MONDAY = " + Calendar.MONDAY + "）");
        System.out.println("Locale.FRANCE 第一周最少天数 = " + frCal.getMinimalDaysInFirstWeek());
        try {
            new DemoCalendar(null, Locale.US);
        } catch (NullPointerException ex) {
            System.out.println("zone 为 null -> " + ex.getClass().getName());
        }
        try {
            new DemoCalendar(TimeZone.getTimeZone("UTC"), null);
        } catch (NullPointerException ex) {
            System.out.println("locale 为 null -> " + ex.getClass().getName());
        }
    }
}
