import java.util.Arrays;
import java.util.IllformedLocaleException;
import java.util.List;
import java.util.Locale;

/** Locale 的常用常量字段、构造器与嵌套类型（Builder / Category / FilteringMode / LanguageRange）的示例 */
public class LocaleJob013 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("fields-language");
        System.out.println("ENGLISH  -> " + Locale.ENGLISH + " / " + Locale.ENGLISH.getLanguage() + " / [" + Locale.ENGLISH.getCountry() + "]");
        System.out.println("FRENCH   -> " + Locale.FRENCH);
        System.out.println("GERMAN   -> " + Locale.GERMAN);
        System.out.println("ITALIAN  -> " + Locale.ITALIAN);
        System.out.println("JAPANESE -> " + Locale.JAPANESE);
        System.out.println("KOREAN   -> " + Locale.KOREAN);
        System.out.println("CHINESE  -> " + Locale.CHINESE);

        section("fields-country");
        System.out.println("FRANCE        -> " + Locale.FRANCE + " / " + Locale.FRANCE.toLanguageTag());
        System.out.println("GERMANY       -> " + Locale.GERMANY + " / " + Locale.GERMANY.toLanguageTag());
        System.out.println("ITALY         -> " + Locale.ITALY + " / " + Locale.ITALY.toLanguageTag());
        System.out.println("JAPAN         -> " + Locale.JAPAN + " / " + Locale.JAPAN.toLanguageTag());
        System.out.println("KOREA         -> " + Locale.KOREA + " / " + Locale.KOREA.toLanguageTag());
        System.out.println("CHINA         -> " + Locale.CHINA + " / " + Locale.CHINA.toLanguageTag());
        System.out.println("PRC           -> " + Locale.PRC + " / " + Locale.PRC.toLanguageTag());
        System.out.println("CANADA        -> " + Locale.CANADA + " / " + Locale.CANADA.toLanguageTag());
        System.out.println("CANADA_FRENCH -> " + Locale.CANADA_FRENCH + " / " + Locale.CANADA_FRENCH.toLanguageTag());
        System.out.println("CHINA 与 PRC 语言国家相同 = "
                + (Locale.CHINA.getLanguage().equals(Locale.PRC.getLanguage())
                && Locale.CHINA.getCountry().equals(Locale.PRC.getCountry())));

        section("PRIVATE_USE_EXTENSION-basic");
        System.out.println("字段类型 char，值 = '" + Locale.PRIVATE_USE_EXTENSION + "'，码点 = " + (int) Locale.PRIVATE_USE_EXTENSION);
        Locale withPrivate = new Locale.Builder()
                .setLanguage("en")
                .setExtension(Locale.PRIVATE_USE_EXTENSION, "java")
                .build();
        System.out.println("Builder 用该键加扩展 -> " + withPrivate.toLanguageTag());
        System.out.println("getExtension('x') = " + withPrivate.getExtension(Locale.PRIVATE_USE_EXTENSION));

        section("constructors-basic");
        Locale onlyLang = new Locale("fr");
        Locale langCountry = new Locale("fr", "CA");
        Locale full = new Locale("zh", "CN", "Hans");
        System.out.println("new Locale(\"fr\") -> " + onlyLang + "，country=[" + onlyLang.getCountry() + "]");
        System.out.println("new Locale(\"fr\", \"CA\") -> " + langCountry + "，tag=" + langCountry.toLanguageTag());
        System.out.println("new Locale(\"zh\", \"CN\", \"Hans\") -> " + full + "，variant=" + full.getVariant());

        section("constructors-normalize");
        Locale mixed = new Locale("EN", "us");
        System.out.println("(\"EN\", \"us\") 规范化 -> " + mixed.getLanguage() + "_" + mixed.getCountry());
        Locale legacyHe = new Locale("he");
        Locale legacyYi = new Locale("yi");
        Locale legacyId = new Locale("id", "ID");
        System.out.println("he -> getLanguage() = " + legacyHe.getLanguage() + "，toLanguageTag = " + legacyHe.toLanguageTag());
        System.out.println("yi -> getLanguage() = " + legacyYi.getLanguage() + "，toLanguageTag = " + legacyYi.toLanguageTag());
        System.out.println("id/ID -> getLanguage() = " + legacyId.getLanguage() + "，toLanguageTag = " + legacyId.toLanguageTag());

        section("constructors-null");
        try {
            new Locale(null);
        } catch (NullPointerException e) {
            System.out.println("new Locale(null) -> " + e.getClass().getSimpleName());
        }
        try {
            new Locale("en", null);
        } catch (NullPointerException e) {
            System.out.println("new Locale(en, null) -> " + e.getClass().getSimpleName());
        }
        try {
            new Locale("en", "US", null);
        } catch (NullPointerException e) {
            System.out.println("new Locale(en, US, null) -> " + e.getClass().getSimpleName());
        }

        section("constructors-special");
        Locale jaJpJp = new Locale("ja", "JP", "JP");
        System.out.println("ja_JP_JP -> " + jaJpJp + "，u 扩展 = " + jaJpJp.getExtension('u'));
        Locale thThTh = new Locale("th", "TH", "TH");
        System.out.println("th_TH_TH -> " + thThTh + "，u 扩展 = " + thThTh.getExtension('u'));

        section("Builder-basic");
        Locale sr = new Locale.Builder().setLanguage("sr").setScript("Latn").setRegion("RS").build();
        System.out.println("build -> " + sr);
        System.out.println("language=" + sr.getLanguage() + ", script=" + sr.getScript() + ", country=" + sr.getCountry());
        System.out.println("toLanguageTag = " + sr.toLanguageTag());
        Locale fromTag = new Locale.Builder().setLanguageTag("zh-Hant-TW").build();
        System.out.println("setLanguageTag 后 build = " + fromTag + "，tag=" + fromTag.toLanguageTag());

        section("Builder-illformed");
        try {
            new Locale.Builder().setLanguage("123");
        } catch (IllformedLocaleException e) {
            System.out.println("setLanguage(123) -> " + e.getClass().getSimpleName());
        }
        try {
            new Locale.Builder().setVariant("abc");
        } catch (IllformedLocaleException e) {
            System.out.println("setVariant(abc) -> " + e.getClass().getSimpleName());
        }
        Locale.Builder reusable = new Locale.Builder().setLanguage("en").setRegion("US");
        System.out.println("reuse build = " + reusable.build());
        reusable.clear();
        System.out.println("clear 后 build = [" + reusable.build() + "]");

        section("Category-basic");
        System.out.println("values() = " + Arrays.toString(Locale.Category.values()));
        System.out.println("valueOf(\"FORMAT\") = " + Locale.Category.valueOf("FORMAT"));
        System.out.println("DISPLAY.ordinal() = " + Locale.Category.DISPLAY.ordinal()
                + "，FORMAT.ordinal() = " + Locale.Category.FORMAT.ordinal());
        System.out.println("getDefault(FORMAT) 非空 = " + (Locale.getDefault(Locale.Category.FORMAT) != null));

        section("FilteringMode-basic");
        System.out.println("values() = " + Arrays.toString(Locale.FilteringMode.values()));
        List<Locale.LanguageRange> ranges = Locale.LanguageRange.parse("de-*-DE");
        List<Locale> offered = Arrays.asList(new Locale("de", "DE"), new Locale("en", "US"));
        System.out.println("IGNORE_EXTENDED_RANGES -> "
                + Locale.filter(ranges, offered, Locale.FilteringMode.IGNORE_EXTENDED_RANGES));
        System.out.println("MAP_EXTENDED_RANGES -> "
                + Locale.filter(ranges, offered, Locale.FilteringMode.MAP_EXTENDED_RANGES));
        try {
            Locale.filter(ranges, offered, Locale.FilteringMode.REJECT_EXTENDED_RANGES);
        } catch (IllegalArgumentException e) {
            System.out.println("REJECT_EXTENDED_RANGES -> " + e.getClass().getSimpleName());
        }

        section("LanguageRange-basic");
        Locale.LanguageRange basic = new Locale.LanguageRange("en-US");
        Locale.LanguageRange weighted = new Locale.LanguageRange("ja-JP", 0.8);
        System.out.println("range = " + basic.getRange() + "，weight = " + basic.getWeight());
        System.out.println("range = " + weighted.getRange() + "，weight = " + weighted.getWeight());
        System.out.println("equals 同 range/weight = "
                + basic.equals(new Locale.LanguageRange("en-US")));
        System.out.println("hashCode 相等 = "
                + (basic.hashCode() == new Locale.LanguageRange("en-US").hashCode()));

        section("LanguageRange-parse");
        List<Locale.LanguageRange> parsed = Locale.LanguageRange.parse("Accept-Language: ja,en-US;q=0.8,en;q=0.4");
        System.out.println("parse 条数 = " + parsed.size());
        System.out.println("第 1 项 = " + parsed.get(0).getRange() + " q=" + parsed.get(0).getWeight());
        System.out.println("第 2 项 = " + parsed.get(1).getRange() + " q=" + parsed.get(1).getWeight());
        System.out.println("第 3 项 = " + parsed.get(2).getRange() + " q=" + parsed.get(2).getWeight());
        List<Locale.LanguageRange> legacy = Locale.LanguageRange.parse("iw");
        System.out.println("iw 展开 -> " + legacy.get(0).getRange() + ", " + legacy.get(1).getRange());

        section("LanguageRange-invalid");
        try {
            new Locale.LanguageRange("en_US");
        } catch (IllegalArgumentException e) {
            System.out.println("en_US -> " + e.getClass().getSimpleName());
        }
        try {
            new Locale.LanguageRange("en", 1.5);
        } catch (IllegalArgumentException e) {
            System.out.println("weight=1.5 -> " + e.getClass().getSimpleName());
        }
        try {
            Locale.LanguageRange.parse(null);
        } catch (NullPointerException e) {
            System.out.println("parse(null) -> " + e.getClass().getSimpleName());
        }
        section("ENGLISH-basic");
        System.out.println("Locale.ENGLISH = " + Locale.ENGLISH);
        System.out.println("getLanguage() = " + Locale.ENGLISH.getLanguage());
        System.out.println("getCountry() = [" + Locale.ENGLISH.getCountry() + "]");
        System.out.println("toLanguageTag() = " + Locale.ENGLISH.toLanguageTag());
        System.out.println("equals(new Locale(\"en\")) = " + Locale.ENGLISH.equals(new Locale("en")));

        section("FRENCH-basic");
        System.out.println("Locale.FRENCH = " + Locale.FRENCH);
        System.out.println("getLanguage() = " + Locale.FRENCH.getLanguage());
        System.out.println("getCountry() = [" + Locale.FRENCH.getCountry() + "]");
        System.out.println("toLanguageTag() = " + Locale.FRENCH.toLanguageTag());
        System.out.println("equals(new Locale(\"fr\")) = " + Locale.FRENCH.equals(new Locale("fr")));

        section("GERMAN-basic");
        System.out.println("Locale.GERMAN = " + Locale.GERMAN);
        System.out.println("getLanguage() = " + Locale.GERMAN.getLanguage());
        System.out.println("getCountry() = [" + Locale.GERMAN.getCountry() + "]");
        System.out.println("toLanguageTag() = " + Locale.GERMAN.toLanguageTag());
        System.out.println("equals(new Locale(\"de\")) = " + Locale.GERMAN.equals(new Locale("de")));

        section("ITALIAN-basic");
        System.out.println("Locale.ITALIAN = " + Locale.ITALIAN);
        System.out.println("getLanguage() = " + Locale.ITALIAN.getLanguage());
        System.out.println("getCountry() = [" + Locale.ITALIAN.getCountry() + "]");
        System.out.println("toLanguageTag() = " + Locale.ITALIAN.toLanguageTag());
        System.out.println("equals(new Locale(\"it\")) = " + Locale.ITALIAN.equals(new Locale("it")));

        section("JAPANESE-basic");
        System.out.println("Locale.JAPANESE = " + Locale.JAPANESE);
        System.out.println("getLanguage() = " + Locale.JAPANESE.getLanguage());
        System.out.println("getCountry() = [" + Locale.JAPANESE.getCountry() + "]");
        System.out.println("toLanguageTag() = " + Locale.JAPANESE.toLanguageTag());
        System.out.println("equals(new Locale(\"ja\")) = " + Locale.JAPANESE.equals(new Locale("ja")));

        section("KOREAN-basic");
        System.out.println("Locale.KOREAN = " + Locale.KOREAN);
        System.out.println("getLanguage() = " + Locale.KOREAN.getLanguage());
        System.out.println("getCountry() = [" + Locale.KOREAN.getCountry() + "]");
        System.out.println("toLanguageTag() = " + Locale.KOREAN.toLanguageTag());
        System.out.println("equals(new Locale(\"ko\")) = " + Locale.KOREAN.equals(new Locale("ko")));

        section("CHINESE-basic");
        System.out.println("Locale.CHINESE = " + Locale.CHINESE);
        System.out.println("getLanguage() = " + Locale.CHINESE.getLanguage());
        System.out.println("getCountry() = [" + Locale.CHINESE.getCountry() + "]");
        System.out.println("toLanguageTag() = " + Locale.CHINESE.toLanguageTag());
        System.out.println("equals(new Locale(\"zh\")) = " + Locale.CHINESE.equals(new Locale("zh")));

        section("CANADA-basic");
        System.out.println("Locale.CANADA = " + Locale.CANADA);
        System.out.println("getLanguage() = " + Locale.CANADA.getLanguage());
        System.out.println("getCountry() = " + Locale.CANADA.getCountry());
        System.out.println("toLanguageTag() = " + Locale.CANADA.toLanguageTag());
        System.out.println("equals(new Locale(\"en\", \"CA\")) = " + Locale.CANADA.equals(new Locale("en", "CA")));

        section("CANADA_FRENCH-basic");
        System.out.println("Locale.CANADA_FRENCH = " + Locale.CANADA_FRENCH);
        System.out.println("getLanguage() = " + Locale.CANADA_FRENCH.getLanguage());
        System.out.println("getCountry() = " + Locale.CANADA_FRENCH.getCountry());
        System.out.println("toLanguageTag() = " + Locale.CANADA_FRENCH.toLanguageTag());
        System.out.println("equals(new Locale(\"fr\", \"CA\")) = " + Locale.CANADA_FRENCH.equals(new Locale("fr", "CA")));

        section("CHINA-basic");
        System.out.println("Locale.CHINA = " + Locale.CHINA);
        System.out.println("getLanguage() = " + Locale.CHINA.getLanguage());
        System.out.println("getCountry() = " + Locale.CHINA.getCountry());
        System.out.println("toLanguageTag() = " + Locale.CHINA.toLanguageTag());
        System.out.println("equals(new Locale(\"zh\", \"CN\")) = " + Locale.CHINA.equals(new Locale("zh", "CN")));
        System.out.println("equals(Locale.PRC) = " + Locale.CHINA.equals(Locale.PRC));

        section("FRANCE-basic");
        System.out.println("Locale.FRANCE = " + Locale.FRANCE);
        System.out.println("getLanguage() = " + Locale.FRANCE.getLanguage());
        System.out.println("getCountry() = " + Locale.FRANCE.getCountry());
        System.out.println("toLanguageTag() = " + Locale.FRANCE.toLanguageTag());
        System.out.println("equals(new Locale(\"fr\", \"FR\")) = " + Locale.FRANCE.equals(new Locale("fr", "FR")));

        section("GERMANY-basic");
        System.out.println("Locale.GERMANY = " + Locale.GERMANY);
        System.out.println("getLanguage() = " + Locale.GERMANY.getLanguage());
        System.out.println("getCountry() = " + Locale.GERMANY.getCountry());
        System.out.println("toLanguageTag() = " + Locale.GERMANY.toLanguageTag());
        System.out.println("equals(new Locale(\"de\", \"DE\")) = " + Locale.GERMANY.equals(new Locale("de", "DE")));

        section("ITALY-basic");
        System.out.println("Locale.ITALY = " + Locale.ITALY);
        System.out.println("getLanguage() = " + Locale.ITALY.getLanguage());
        System.out.println("getCountry() = " + Locale.ITALY.getCountry());
        System.out.println("toLanguageTag() = " + Locale.ITALY.toLanguageTag());
        System.out.println("equals(new Locale(\"it\", \"IT\")) = " + Locale.ITALY.equals(new Locale("it", "IT")));

        section("JAPAN-basic");
        System.out.println("Locale.JAPAN = " + Locale.JAPAN);
        System.out.println("getLanguage() = " + Locale.JAPAN.getLanguage());
        System.out.println("getCountry() = " + Locale.JAPAN.getCountry());
        System.out.println("toLanguageTag() = " + Locale.JAPAN.toLanguageTag());
        System.out.println("equals(new Locale(\"ja\", \"JP\")) = " + Locale.JAPAN.equals(new Locale("ja", "JP")));

        section("KOREA-basic");
        System.out.println("Locale.KOREA = " + Locale.KOREA);
        System.out.println("getLanguage() = " + Locale.KOREA.getLanguage());
        System.out.println("getCountry() = " + Locale.KOREA.getCountry());
        System.out.println("toLanguageTag() = " + Locale.KOREA.toLanguageTag());
        System.out.println("equals(new Locale(\"ko\", \"KR\")) = " + Locale.KOREA.equals(new Locale("ko", "KR")));

        section("PRC-basic");
        System.out.println("Locale.PRC = " + Locale.PRC);
        System.out.println("getLanguage() = " + Locale.PRC.getLanguage());
        System.out.println("getCountry() = " + Locale.PRC.getCountry());
        System.out.println("toLanguageTag() = " + Locale.PRC.toLanguageTag());
        System.out.println("equals(new Locale(\"zh\", \"CN\")) = " + Locale.PRC.equals(new Locale("zh", "CN")));
        System.out.println("equals(Locale.CHINA) = " + Locale.PRC.equals(Locale.CHINA));
    }
}
