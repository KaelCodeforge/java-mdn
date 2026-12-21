import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Locale.FilteringMode;
import java.util.Locale.LanguageRange;
import java.util.Set;
import java.util.TreeSet;

/** Locale 的常量字段、显示名、扩展键与 BCP 47 语言标签示例 */
public class LocaleJob014 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("ROOT-basic");
        System.out.println("ROOT.toString() -> [" + Locale.ROOT + "]");
        System.out.println("language -> [" + Locale.ROOT.getLanguage() + "], country -> ["
                + Locale.ROOT.getCountry() + "], variant -> [" + Locale.ROOT.getVariant() + "]");
        System.out.println("equals new Locale(\"\", \"\") -> " + Locale.ROOT.equals(new Locale("", "")));
        System.out.println("forLanguageTag(\"und\") equals ROOT -> "
                + Locale.forLanguageTag("und").equals(Locale.ROOT));
        System.out.println("getDisplayName(Locale.US) -> [" + Locale.ROOT.getDisplayName(Locale.US) + "]");

        section("SIMPLIFIED_CHINESE-basic");
        {
            Locale sc = Locale.SIMPLIFIED_CHINESE;
            System.out.println("toString -> " + sc);
            System.out.println("language -> " + sc.getLanguage() + ", country -> " + sc.getCountry());
            System.out.println("equals new Locale(\"zh\", \"CN\") -> " + sc.equals(new Locale("zh", "CN")));
            System.out.println("== Locale.CHINA -> " + (sc == Locale.CHINA) + ", == Locale.PRC -> "
                    + (sc == Locale.PRC));
            System.out.println("getDisplayCountry(Locale.CHINESE) -> " + sc.getDisplayCountry(Locale.CHINESE));
        }

        section("TAIWAN-basic");
        {
            Locale tw = Locale.TAIWAN;
            System.out.println("toString -> " + tw);
            System.out.println("language -> " + tw.getLanguage() + ", country -> " + tw.getCountry());
            System.out.println("equals new Locale(\"zh\", \"TW\") -> " + tw.equals(new Locale("zh", "TW")));
            System.out.println("== Locale.TRADITIONAL_CHINESE -> " + (tw == Locale.TRADITIONAL_CHINESE));
            System.out.println("getDisplayCountry(Locale.US) -> " + tw.getDisplayCountry(Locale.US));
        }

        section("TRADITIONAL_CHINESE-basic");
        {
            Locale tc = Locale.TRADITIONAL_CHINESE;
            System.out.println("toString -> " + tc);
            System.out.println("language -> " + tc.getLanguage() + ", country -> " + tc.getCountry());
            System.out.println("equals Locale.TAIWAN -> " + tc.equals(Locale.TAIWAN));
            System.out.println("== Locale.TAIWAN -> " + (tc == Locale.TAIWAN));
            System.out.println("getDisplayCountry(Locale.CHINESE) -> " + tc.getDisplayCountry(Locale.CHINESE));
        }

        section("UK-basic");
        {
            Locale uk = Locale.UK;
            System.out.println("toString -> " + uk);
            System.out.println("language -> " + uk.getLanguage() + ", country -> " + uk.getCountry());
            System.out.println("equals forLanguageTag(\"en-GB\") -> "
                    + uk.equals(Locale.forLanguageTag("en-GB")));
            System.out.println("getDisplayCountry(Locale.US) -> " + uk.getDisplayCountry(Locale.US));
        }

        section("US-basic");
        {
            Locale us = Locale.US;
            System.out.println("toString -> " + us);
            System.out.println("language -> " + us.getLanguage() + ", country -> " + us.getCountry());
            System.out.println("equals forLanguageTag(\"en-US\") -> "
                    + us.equals(Locale.forLanguageTag("en-US")));
            System.out.println("getDisplayCountry(Locale.CHINESE) -> " + us.getDisplayCountry(Locale.CHINESE));
        }

        section("UNICODE_LOCALE_EXTENSION-basic");
        {
            System.out.println("UNICODE_LOCALE_EXTENSION -> '" + Locale.UNICODE_LOCALE_EXTENSION + "' (int "
                    + (int) Locale.UNICODE_LOCALE_EXTENSION + ")");
            Locale buddhist = Locale.forLanguageTag("en-US-u-ca-buddhist");
            System.out.println("extension 'u' -> " + buddhist.getExtension(Locale.UNICODE_LOCALE_EXTENSION));
            System.out.println("keys contains 'u' -> "
                    + buddhist.getExtensionKeys().contains(Locale.UNICODE_LOCALE_EXTENSION));
        }

        section("clone-basic");
        {
            Locale original = Locale.forLanguageTag("fr-FR");
            Locale copy = (Locale) original.clone();
            System.out.println("original -> " + original + ", copy -> " + copy);
            System.out.println("copy.equals(original) -> " + copy.equals(original));
            System.out.println("copy == original -> " + (copy == original));
            System.out.println("getClass() -> " + copy.getClass().getName());
        }

        section("equals-same-values");
        {
            Locale a = new Locale("zh", "CN");
            Locale b = Locale.SIMPLIFIED_CHINESE;
            System.out.println("new Locale(\"zh\",\"CN\") equals SIMPLIFIED_CHINESE -> " + a.equals(b));
            System.out.println("hashCode 相同 -> " + (a.hashCode() == b.hashCode()));
            Locale upper = new Locale("ZH", "cn");
            System.out.println("new Locale(\"ZH\",\"cn\") toString -> " + upper + ", equals zh_CN -> "
                    + upper.equals(b));
        }

        section("equals-differences");
        {
            System.out.println("US equals UK -> " + Locale.US.equals(Locale.UK));
            System.out.println("zh_CN equals zh_TW -> "
                    + Locale.SIMPLIFIED_CHINESE.equals(Locale.TRADITIONAL_CHINESE));
            Locale plain = Locale.forLanguageTag("en-US");
            Locale withExt = Locale.forLanguageTag("en-US-u-ca-buddhist");
            System.out.println("en-US equals en-US-u-ca-buddhist -> " + plain.equals(withExt));
            System.out.println("US.equals(null) -> " + Locale.US.equals(null));
            System.out.println("US.equals(\"en_US\") -> " + Locale.US.equals("en_US"));
            System.out.println("US.equals(US) -> " + Locale.US.equals(Locale.US));
        }

        section("filter-basic");
        {
            List<LanguageRange> ranges = LanguageRange.parse("zh;q=0.9, en;q=0.8");
            Collection<Locale> candidates = Arrays.asList(Locale.US, Locale.UK,
                    Locale.SIMPLIFIED_CHINESE, Locale.TRADITIONAL_CHINESE, Locale.FRANCE);
            List<Locale> matched = Locale.filter(ranges, candidates);
            System.out.println("matched -> " + matched);
            matched.add(Locale.CANADA);
            System.out.println("返回的列表可修改，add 后 size -> " + matched.size());
        }

        section("filter-empty-and-modes");
        {
            Collection<Locale> candidates = Arrays.asList(Locale.US, Locale.SIMPLIFIED_CHINESE);
            System.out.println("ja 无匹配 -> " + Locale.filter(LanguageRange.parse("ja"), candidates));
            System.out.println("extended zh-*-CN -> " + Locale.filter(LanguageRange.parse("zh-*-CN"),
                    candidates, FilteringMode.EXTENDED_FILTERING));
            try {
                Locale.filter(LanguageRange.parse("zh-*-CN"), candidates,
                        FilteringMode.REJECT_EXTENDED_RANGES);
            } catch (IllegalArgumentException e) {
                System.out.println("REJECT_EXTENDED_RANGES 遇到扩展范围 -> "
                        + e.getClass().getSimpleName());
            }
            try {
                Locale.filter(null, candidates);
            } catch (NullPointerException e) {
                System.out.println("priorityList 为 null -> " + e.getClass().getSimpleName());
            }
            try {
                Locale.filter(LanguageRange.parse("en"), null);
            } catch (NullPointerException e) {
                System.out.println("locales 为 null -> " + e.getClass().getSimpleName());
            }
        }

        section("filterTags-basic");
        {
            Collection<String> tags = Arrays.asList("en-US", "en-GB", "fr-FR", "zh-CN", "zh-TW");
            List<String> matched = Locale.filterTags(LanguageRange.parse("zh;q=0.9, en;q=0.8"), tags);
            System.out.println("matched -> " + matched);
            matched.add("de-DE");
            System.out.println("返回的列表可修改，add 后 size -> " + matched.size());
        }

        section("filterTags-empty-and-modes");
        {
            Collection<String> tags = Arrays.asList("en-US", "fr-FR", "zh-CN", "zh-TW");
            System.out.println("ja 无匹配 -> " + Locale.filterTags(LanguageRange.parse("ja"), tags));
            System.out.println("extended zh-*-CN -> " + Locale.filterTags(LanguageRange.parse("zh-*-CN"),
                    tags, FilteringMode.EXTENDED_FILTERING));
            try {
                Locale.filterTags(LanguageRange.parse("zh-*-CN"), tags,
                        FilteringMode.REJECT_EXTENDED_RANGES);
            } catch (IllegalArgumentException e) {
                System.out.println("REJECT_EXTENDED_RANGES 遇到扩展范围 -> "
                        + e.getClass().getSimpleName());
            }
            try {
                Locale.filterTags(null, tags);
            } catch (NullPointerException e) {
                System.out.println("priorityList 为 null -> " + e.getClass().getSimpleName());
            }
            try {
                Locale.filterTags(LanguageRange.parse("en"), null);
            } catch (NullPointerException e) {
                System.out.println("tags 为 null -> " + e.getClass().getSimpleName());
            }
        }

        section("forLanguageTag-basic");
        {
            Locale zh = Locale.forLanguageTag("zh-CN");
            System.out.println("zh-CN -> " + zh + ", equals SIMPLIFIED_CHINESE -> "
                    + zh.equals(Locale.SIMPLIFIED_CHINESE));
            Locale en = Locale.forLanguageTag("EN-us");
            System.out.println("EN-us -> " + en + ", equals US -> " + en.equals(Locale.US));
            Locale hant = Locale.forLanguageTag("zh-hant-tw");
            System.out.println("zh-hant-tw -> " + hant + ", script -> " + hant.getScript());
        }

        section("forLanguageTag-conversions");
        {
            Locale und = Locale.forLanguageTag("und");
            System.out.println("und language -> [" + und.getLanguage() + "], equals ROOT -> "
                    + und.equals(Locale.ROOT));
            System.out.println("he -> " + Locale.forLanguageTag("he").getLanguage()
                    + ", yi -> " + Locale.forLanguageTag("yi").getLanguage()
                    + ", id -> " + Locale.forLanguageTag("id").getLanguage());
            Locale posix = Locale.forLanguageTag("en-US-x-lvariant-POSIX");
            System.out.println("en-US-x-lvariant-POSIX: variant=" + posix.getVariant()
                    + ", extension x=" + posix.getExtension('x'));
            Locale de = Locale.forLanguageTag("de-POSIX-x-URP-lvariant-Abc-Def");
            System.out.println("de-POSIX-x-URP-lvariant-Abc-Def: variant=" + de.getVariant()
                    + ", extension x=" + de.getExtension('x'));
            System.out.println("ar-aao language -> " + Locale.forLanguageTag("ar-aao").getLanguage());
            System.out.println("en-abc-def-us -> " + Locale.forLanguageTag("en-abc-def-us"));
            System.out.println("ja-JP-x-lvariant-JP tag -> "
                    + Locale.forLanguageTag("ja-JP-x-lvariant-JP").toLanguageTag());
            System.out.println("th-TH-x-lvariant-TH tag -> "
                    + Locale.forLanguageTag("th-TH-x-lvariant-TH").toLanguageTag());
        }

        section("forLanguageTag-grandfathered-and-illformed");
        {
            System.out.println("i-klingon -> " + Locale.forLanguageTag("i-klingon"));
            System.out.println("en-GB-oed -> " + Locale.forLanguageTag("en-GB-oed"));
            Locale bad = Locale.forLanguageTag("en-US-!!!-fr");
            System.out.println("en-US-!!!-fr -> language=" + bad.getLanguage() + ", country="
                    + bad.getCountry());
            try {
                Locale.forLanguageTag(null);
            } catch (NullPointerException e) {
                System.out.println("languageTag 为 null -> " + e.getClass().getSimpleName());
            }
        }

        section("getAvailableLocales-basic");
        {
            Locale[] available = Locale.getAvailableLocales();
            List<Locale> list = Arrays.asList(available);
            System.out.println("length > 0 -> " + (available.length > 0));
            System.out.println("contains Locale.US -> " + list.contains(Locale.US));
            System.out.println("contains new Locale(\"zh\", \"CN\") -> "
                    + list.contains(new Locale("zh", "CN")));
            System.out.println("contains Locale.JAPAN -> " + list.contains(Locale.JAPAN));
        }

        section("getCountry-basic");
        {
            System.out.println("US -> " + Locale.US.getCountry());
            System.out.println("SIMPLIFIED_CHINESE -> " + Locale.SIMPLIFIED_CHINESE.getCountry());
            System.out.println("UK -> " + Locale.UK.getCountry());
            System.out.println("ENGLISH -> [" + Locale.ENGLISH.getCountry() + "]");
            System.out.println("es-419 -> " + Locale.forLanguageTag("es-419").getCountry());
            System.out.println("new Locale(\"en\", \"gb\") -> " + new Locale("en", "gb").getCountry());
        }

        section("getDefault-basic");
        {
            Locale saved = Locale.getDefault();
            Locale savedDisplay = Locale.getDefault(Locale.Category.DISPLAY);
            Locale savedFormat = Locale.getDefault(Locale.Category.FORMAT);
            try {
                Locale.setDefault(Locale.FRANCE);
                System.out.println("setDefault(FRANCE) 后 getDefault() -> " + Locale.getDefault());
                System.out.println("DISPLAY -> " + Locale.getDefault(Locale.Category.DISPLAY)
                        + ", FORMAT -> " + Locale.getDefault(Locale.Category.FORMAT));
                Locale.setDefault(Locale.Category.DISPLAY, Locale.US);
                System.out.println("只改 DISPLAY 为 US 后 getDefault() -> " + Locale.getDefault());
                System.out.println("DISPLAY -> " + Locale.getDefault(Locale.Category.DISPLAY)
                        + ", FORMAT -> " + Locale.getDefault(Locale.Category.FORMAT));
            } finally {
                Locale.setDefault(saved);
                Locale.setDefault(Locale.Category.DISPLAY, savedDisplay);
                Locale.setDefault(Locale.Category.FORMAT, savedFormat);
            }
            try {
                Locale.getDefault(null);
            } catch (NullPointerException e) {
                System.out.println("category 为 null -> " + e.getClass().getSimpleName());
            }
        }

        section("getDisplayCountry-basic");
        {
            System.out.println("FRANCE in US -> " + Locale.FRANCE.getDisplayCountry(Locale.US));
            System.out.println("US in FRENCH -> " + Locale.US.getDisplayCountry(Locale.FRENCH));
            System.out.println("US in CHINESE -> " + Locale.US.getDisplayCountry(Locale.CHINESE));
            System.out.println("ENGLISH 没有国家 -> [" + Locale.ENGLISH.getDisplayCountry(Locale.US) + "]");
        }

        section("getDisplayCountry-default");
        {
            Locale savedDisplay = Locale.getDefault(Locale.Category.DISPLAY);
            try {
                Locale.setDefault(Locale.Category.DISPLAY, Locale.US);
                System.out.println("默认 DISPLAY 为 US 时 FRANCE -> " + Locale.FRANCE.getDisplayCountry());
            } finally {
                Locale.setDefault(Locale.Category.DISPLAY, savedDisplay);
            }
            try {
                Locale.US.getDisplayCountry(null);
            } catch (NullPointerException e) {
                System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
            }
        }

        section("getDisplayLanguage-basic");
        {
            System.out.println("FRANCE in US -> " + Locale.FRANCE.getDisplayLanguage(Locale.US));
            System.out.println("US in FRENCH -> " + Locale.US.getDisplayLanguage(Locale.FRENCH));
            System.out.println("US in CHINESE -> " + Locale.US.getDisplayLanguage(Locale.CHINESE));
            System.out.println("ROOT -> [" + Locale.ROOT.getDisplayLanguage(Locale.US) + "]");
        }

        section("getDisplayLanguage-default");
        {
            Locale savedDisplay = Locale.getDefault(Locale.Category.DISPLAY);
            try {
                Locale.setDefault(Locale.Category.DISPLAY, Locale.US);
                System.out.println("默认 DISPLAY 为 US 时 FRANCE -> " + Locale.FRANCE.getDisplayLanguage());
            } finally {
                Locale.setDefault(Locale.Category.DISPLAY, savedDisplay);
            }
            try {
                Locale.US.getDisplayLanguage(null);
            } catch (NullPointerException e) {
                System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
            }
        }

        section("getDisplayScript-basic");
        {
            Locale hant = Locale.forLanguageTag("zh-Hant-TW");
            System.out.println("zh-Hant-TW getScript() -> " + hant.getScript());
            System.out.println("in US 非空 -> " + !hant.getDisplayScript(Locale.US).isEmpty());
            System.out.println("in CHINESE 非空 -> " + !hant.getDisplayScript(Locale.CHINESE).isEmpty());
            System.out.println("US 没有 script -> [" + Locale.US.getDisplayScript(Locale.US) + "]");
        }

        section("getDisplayScript-default");
        {
            Locale hant = Locale.forLanguageTag("zh-Hant-TW");
            String expected = hant.getDisplayScript(Locale.US);
            Locale savedDisplay = Locale.getDefault(Locale.Category.DISPLAY);
            try {
                Locale.setDefault(Locale.Category.DISPLAY, Locale.US);
                System.out.println("默认 DISPLAY 为 US 时与显式 US 一致 -> "
                        + expected.equals(hant.getDisplayScript()));
            } finally {
                Locale.setDefault(Locale.Category.DISPLAY, savedDisplay);
            }
            try {
                hant.getDisplayScript(null);
            } catch (NullPointerException e) {
                System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
            }
        }

        section("getDisplayVariant-basic");
        {
            Locale posix = Locale.forLanguageTag("de-DE-x-lvariant-POSIX");
            System.out.println("variant code -> " + posix.getVariant());
            System.out.println("POSIX in US -> " + posix.getDisplayVariant(Locale.US));
            System.out.println("POSIX in CHINESE -> " + posix.getDisplayVariant(Locale.CHINESE));
            System.out.println("US 没有 variant -> [" + Locale.US.getDisplayVariant(Locale.US) + "]");
        }

        section("getDisplayVariant-default");
        {
            Locale posix = Locale.forLanguageTag("de-DE-x-lvariant-POSIX");
            Locale savedDisplay = Locale.getDefault(Locale.Category.DISPLAY);
            try {
                Locale.setDefault(Locale.Category.DISPLAY, Locale.US);
                System.out.println("默认 DISPLAY 为 US 时 POSIX -> " + posix.getDisplayVariant());
            } finally {
                Locale.setDefault(Locale.Category.DISPLAY, savedDisplay);
            }
            try {
                posix.getDisplayVariant(null);
            } catch (NullPointerException e) {
                System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
            }
        }

        section("getDisplayName-basic");
        {
            System.out.println("US in US 非空 -> " + !Locale.US.getDisplayName(Locale.US).isEmpty());
            System.out.println("FRANCE in ENGLISH 非空 -> "
                    + !Locale.FRANCE.getDisplayName(Locale.ENGLISH).isEmpty());
            Locale hant = Locale.forLanguageTag("zh-Hant-TW");
            System.out.println("zh-Hant-TW in US 非空 -> " + !hant.getDisplayName(Locale.US).isEmpty());
            System.out.println("ROOT 显示名为空 -> " + Locale.ROOT.getDisplayName(Locale.US).isEmpty());
        }

        section("getDisplayName-default");
        {
            Locale savedDisplay = Locale.getDefault(Locale.Category.DISPLAY);
            try {
                Locale.setDefault(Locale.Category.DISPLAY, Locale.US);
                System.out.println("默认 DISPLAY 为 US 时 FRANCE -> " + Locale.FRANCE.getDisplayName());
            } finally {
                Locale.setDefault(Locale.Category.DISPLAY, savedDisplay);
            }
            try {
                Locale.US.getDisplayName(null);
            } catch (NullPointerException e) {
                System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
            }
        }

        section("getExtension-basic");
        {
            Locale loc = Locale.forLanguageTag("en-US-u-ca-buddhist");
            System.out.println("u -> " + loc.getExtension('u'));
            System.out.println("U（不区分大小写）-> " + loc.getExtension('U'));
            System.out.println("x（没有这个扩展）-> " + loc.getExtension('x'));
            Locale priv = Locale.forLanguageTag("en-US-x-private");
            System.out.println("en-US-x-private getExtension('x') -> " + priv.getExtension('x'));
            System.out.println("Locale.US getExtension('u') -> " + Locale.US.getExtension('u'));
        }

        section("getExtension-invalid");
        {
            try {
                Locale.US.getExtension('-');
            } catch (IllegalArgumentException e) {
                System.out.println("'-' -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
            }
            try {
                Locale.US.getExtension(' ');
            } catch (IllegalArgumentException e) {
                System.out.println("空格 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }

        section("getExtensionKeys-basic");
        {
            Set<Character> none = Locale.US.getExtensionKeys();
            System.out.println("Locale.US -> " + none + ", isEmpty -> " + none.isEmpty());
            Locale loc = Locale.forLanguageTag("en-US-u-ca-buddhist-x-posix");
            Set<Character> keys = loc.getExtensionKeys();
            System.out.println("keys -> " + new TreeSet<Character>(keys));
            System.out.println("contains 'u' -> " + keys.contains('u') + ", contains 'x' -> "
                    + keys.contains('x'));
        }

        section("getExtensionKeys-unmodifiable");
        {
            Set<Character> keys = Locale.forLanguageTag("en-US-u-ca-buddhist").getExtensionKeys();
            try {
                keys.add('z');
            } catch (UnsupportedOperationException e) {
                System.out.println("add -> " + e.getClass().getSimpleName());
            }
            try {
                keys.clear();
            } catch (UnsupportedOperationException e) {
                System.out.println("clear -> " + e.getClass().getSimpleName());
            }
        }
    }
}
