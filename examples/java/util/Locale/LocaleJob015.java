import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Locale.Category;
import java.util.Locale.LanguageRange;
import java.util.MissingResourceException;
import java.util.TreeSet;

/** Locale 的代码取值、扩展属性和语言标签匹配示例 */
public class LocaleJob015 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("getISO3Country-basic");
        {
            System.out.println("US -> " + Locale.US.getISO3Country());
            System.out.println("CHINA -> " + Locale.CHINA.getISO3Country());
            System.out.println("JAPAN -> " + Locale.JAPAN.getISO3Country());
            System.out.println("FRANCE -> " + Locale.FRANCE.getISO3Country());
            System.out.println("ENGLISH（无国家） -> [" + Locale.ENGLISH.getISO3Country() + "]");
            System.out.println("ROOT -> [" + Locale.ROOT.getISO3Country() + "]");
        }

        section("getISO3Country-missing");
        {
            try {
                System.out.println(new Locale("en", "ZZ").getISO3Country());
            } catch (MissingResourceException ex) {
                System.out.println("异常类型 -> " + ex.getClass().getName());
                System.out.println("异常消息 -> " + ex.getMessage());
            }
        }

        section("getISO3Language-basic");
        {
            System.out.println("ENGLISH -> " + Locale.ENGLISH.getISO3Language());
            System.out.println("CHINESE -> " + Locale.CHINESE.getISO3Language());
            System.out.println("JAPANESE -> " + Locale.JAPANESE.getISO3Language());
            System.out.println("FRENCH -> " + Locale.FRENCH.getISO3Language());
            System.out.println("三字母语言 fil -> " + new Locale("fil").getISO3Language());
            System.out.println("ROOT（无语言） -> [" + Locale.ROOT.getISO3Language() + "]");
            System.out.println("_GB（无语言） -> [" + new Locale("", "GB").getISO3Language() + "]");
        }

        section("getISO3Language-unknown");
        {
            try {
                System.out.println(new Locale("xx").getISO3Language());
                System.out.println("未抛异常");
            } catch (MissingResourceException ex) {
                System.out.println("异常类型 -> " + ex.getClass().getName());
                System.out.println("异常消息 -> " + ex.getMessage());
            }
        }

        section("getISOCountries-basic");
        {
            String[] countries = Locale.getISOCountries();
            List<String> list = Arrays.asList(countries);
            System.out.println("数量 -> " + countries.length);
            System.out.println("包含 US -> " + list.contains("US"));
            System.out.println("包含 CN -> " + list.contains("CN"));
            System.out.println("包含 GB -> " + list.contains("GB"));
            System.out.println("用返回的代码构造 Locale -> " + new Locale("en", "CH").getDisplayCountry(Locale.US));
        }

        section("getISOCountries-copy");
        {
            String[] first = Locale.getISOCountries();
            String original = first[0];
            first[0] = "XX";
            System.out.println("修改返回的数组不影响下一次调用 -> "
                    + !Locale.getISOCountries()[0].equals("XX"));
            System.out.println("下一次调用首元素与原值相同 -> "
                    + Locale.getISOCountries()[0].equals(original));
        }

        section("getISOLanguages-basic");
        {
            String[] languages = Locale.getISOLanguages();
            List<String> list = Arrays.asList(languages);
            System.out.println("数量 -> " + languages.length);
            System.out.println("包含 en -> " + list.contains("en"));
            System.out.println("包含 zh -> " + list.contains("zh"));
            System.out.println("包含 ja -> " + list.contains("ja"));
            System.out.println("包含旧代码 iw（Hebrew） -> " + list.contains("iw"));
        }

        section("getLanguage-basic");
        {
            System.out.println("US -> " + Locale.US.getLanguage());
            System.out.println("CHINESE -> " + Locale.CHINESE.getLanguage());
            System.out.println("new Locale(\"fr\", \"CA\") -> " + new Locale("fr", "CA").getLanguage());
            System.out.println("ROOT -> [" + Locale.ROOT.getLanguage() + "]");
            System.out.println("new Locale(\"\", \"GB\") -> [" + new Locale("", "GB").getLanguage() + "]");
            System.out.println("构造器归一成小写 -> " + new Locale("EN", "us").getLanguage());
        }

        section("getLanguage-old-code");
        {
            System.out.println("new Locale(\"he\") -> " + new Locale("he").getLanguage());
            System.out.println("new Locale(\"iw\") -> " + new Locale("iw").getLanguage());
            System.out.println("getLanguage().equals(\"he\") -> " + new Locale("he").getLanguage().equals("he"));
            System.out.println("与 new Locale(\"he\") 的 getLanguage 相等 -> "
                    + new Locale("he").getLanguage().equals(new Locale("he").getLanguage()));
            System.out.println("new Locale(\"id\") -> " + new Locale("id").getLanguage());
            System.out.println("new Locale(\"in\") -> " + new Locale("in").getLanguage());
            System.out.println("new Locale(\"yi\") -> " + new Locale("yi").getLanguage());
            System.out.println("new Locale(\"ji\") -> " + new Locale("ji").getLanguage());
        }

        section("getScript-basic");
        {
            System.out.println("forLanguageTag(\"zh-Hant-TW\") -> "
                    + Locale.forLanguageTag("zh-Hant-TW").getScript());
            System.out.println("forLanguageTag(\"sr-Cyrl-RS\") -> "
                    + Locale.forLanguageTag("sr-Cyrl-RS").getScript());
            System.out.println("new Locale(\"zh\", \"CN\") -> [" + new Locale("zh", "CN").getScript() + "]");
            System.out.println("US -> [" + Locale.US.getScript() + "]");
            Locale built = new Locale.Builder().setLanguage("zh").setScript("HANS").setRegion("CN").build();
            System.out.println("Builder setScript(\"HANS\") 归一 -> " + built.getScript());
            System.out.println("Builder 构造结果 -> " + built);
        }

        section("getUnicodeLocaleAttributes-basic");
        {
            Locale loc = Locale.forLanguageTag("en-US-u-attr1-attr2-co-phonebk");
            System.out.println("attributes -> " + new TreeSet<>(loc.getUnicodeLocaleAttributes()));
            System.out.println("keys -> " + new TreeSet<>(loc.getUnicodeLocaleKeys()));
            System.out.println("US -> " + Locale.US.getUnicodeLocaleAttributes());
            System.out.println("ROOT -> " + Locale.ROOT.getUnicodeLocaleAttributes());
        }

        section("getUnicodeLocaleAttributes-unmodifiable");
        {
            Locale loc = Locale.forLanguageTag("en-US-u-attr1");
            try {
                loc.getUnicodeLocaleAttributes().add("attr2");
            } catch (UnsupportedOperationException ex) {
                System.out.println("attributes 不可修改 -> " + ex.getClass().getName());
            }
        }

        section("getUnicodeLocaleKeys-basic");
        {
            Locale loc = Locale.forLanguageTag("th-TH-u-nu-thai-ca-buddhist");
            System.out.println("keys -> " + new TreeSet<>(loc.getUnicodeLocaleKeys()));
            System.out.println("new Locale(\"en\", \"US\") -> " + Locale.US.getUnicodeLocaleKeys());
            System.out.println("只有属性没有关键字 -> "
                    + Locale.forLanguageTag("en-US-u-attr1").getUnicodeLocaleKeys());
            Locale built = new Locale.Builder().setLanguage("ja").setUnicodeLocaleKeyword("nu", "fullwide").build();
            System.out.println("Builder keys -> " + new TreeSet<>(built.getUnicodeLocaleKeys()));
            try {
                built.getUnicodeLocaleKeys().add("x");
            } catch (UnsupportedOperationException ex) {
                System.out.println("keys 不可修改 -> " + ex.getClass().getName());
            }
        }

        section("getUnicodeLocaleType-basic");
        {
            Locale loc = Locale.forLanguageTag("th-TH-u-nu-thai-ca-buddhist");
            System.out.println("key nu -> " + loc.getUnicodeLocaleType("nu"));
            System.out.println("key ca -> " + loc.getUnicodeLocaleType("ca"));
            System.out.println("key 大小写不敏感 NU -> " + loc.getUnicodeLocaleType("NU"));
            System.out.println("未定义的 key co -> " + loc.getUnicodeLocaleType("co"));
            System.out.println("US 上取 nu -> " + Locale.US.getUnicodeLocaleType("nu"));
            Locale noType = Locale.forLanguageTag("en-US-u-attr1");
            System.out.println("只声明属性时取 nu -> " + noType.getUnicodeLocaleType("nu"));
            Locale typedNone = new Locale.Builder().setLanguage("en").setUnicodeLocaleKeyword("kb", "").build();
            System.out.println("关键字无类型 -> [" + typedNone.getUnicodeLocaleType("kb") + "]");
        }

        section("getUnicodeLocaleType-invalid");
        {
            Locale loc = Locale.forLanguageTag("en-US-u-nu-thai");
            try {
                loc.getUnicodeLocaleType("n");
            } catch (IllegalArgumentException ex) {
                System.out.println("长度不对 -> " + ex.getClass().getName() + ": " + ex.getMessage());
            }
            try {
                loc.getUnicodeLocaleType("n-");
            } catch (IllegalArgumentException ex) {
                System.out.println("含非字母数字 -> " + ex.getClass().getName() + ": " + ex.getMessage());
            }
            try {
                loc.getUnicodeLocaleType(null);
            } catch (NullPointerException ex) {
                System.out.println("key 为 null -> " + ex.getClass().getName());
            }
        }

        section("getVariant-basic");
        {
            System.out.println("new Locale(\"en\", \"US\", \"POSIX\") -> "
                    + new Locale("en", "US", "POSIX").getVariant());
            System.out.println("forLanguageTag(\"de-DE-1996\") -> "
                    + Locale.forLanguageTag("de-DE-1996").getVariant());
            System.out.println("US -> [" + Locale.US.getVariant() + "]");
            System.out.println("ROOT -> [" + Locale.ROOT.getVariant() + "]");
            Locale built = new Locale.Builder().setLanguage("en").setRegion("US").setVariant("POSIX").build();
            System.out.println("Builder variant -> " + built.getVariant());
        }

        section("hasExtensions-basic");
        {
            System.out.println("US -> " + Locale.US.hasExtensions());
            System.out.println("forLanguageTag(\"en-US-u-ca-gregory\") -> "
                    + Locale.forLanguageTag("en-US-u-ca-gregory").hasExtensions());
            System.out.println("forLanguageTag(\"en-US-x-private\") -> "
                    + Locale.forLanguageTag("en-US-x-private").hasExtensions());
            System.out.println("forLanguageTag(\"en-US\") -> "
                    + Locale.forLanguageTag("en-US").hasExtensions());
            System.out.println("ROOT -> " + Locale.ROOT.hasExtensions());
        }

        section("hashCode-basic");
        {
            Locale a = new Locale("en", "US");
            Locale b = Locale.forLanguageTag("en-US");
            System.out.println("a.equals(b) -> " + a.equals(b));
            System.out.println("a.hashCode() == b.hashCode() -> " + (a.hashCode() == b.hashCode()));
            System.out.println("a.hashCode() == Locale.US.hashCode() -> "
                    + (a.hashCode() == Locale.US.hashCode()));
            System.out.println("hasExtensions 前后 hashCode 变化 -> "
                    + (Locale.US.hashCode() != Locale.forLanguageTag("en-US-u-ca-gregory").hashCode()));
            System.out.println("多次调用结果一致 -> " + (a.hashCode() == a.hashCode()));
            System.out.println("ROOT.hashCode() 稳定 -> " + (Locale.ROOT.hashCode() == Locale.ROOT.hashCode()));
        }

        section("lookup-basic");
        {
            List<LanguageRange> priorityList = LanguageRange.parse("fr-FR, en-GB;q=0.8, en;q=0.6");
            Collection<Locale> locales = Arrays.asList(Locale.US, Locale.UK, Locale.FRANCE, Locale.JAPAN);
            Locale best = Locale.lookup(priorityList, locales);
            System.out.println("priorityList 条数 -> " + priorityList.size());
            System.out.println("首项 -> " + priorityList.get(0).getRange() + " (q=" + priorityList.get(0).getWeight() + ")");
            System.out.println("best -> " + best);
            System.out.println("best.equals(Locale.FRANCE) -> " + Locale.FRANCE.equals(best));
        }

        section("lookup-truncate");
        {
            Collection<Locale> locales = Arrays.asList(Locale.US, Locale.CHINA);
            List<LanguageRange> longRange = LanguageRange.parse("zh-CN-x-private");
            System.out.println("zh-CN-x-private 逐级截断到 zh-CN -> "
                    + Locale.lookup(longRange, locales));
            List<LanguageRange> miss = LanguageRange.parse("ja-JP");
            System.out.println("无匹配 -> " + Locale.lookup(miss, locales));
            List<LanguageRange> wildcard = LanguageRange.parse("*");
            System.out.println("通配符 * 被忽略 -> " + Locale.lookup(wildcard, locales));
            List<LanguageRange> fallback = LanguageRange.parse("fr, en-GB;q=0.5");
            System.out.println("优先项不匹配时看下一项 -> "
                    + Locale.lookup(fallback, Arrays.asList(Locale.US, Locale.UK)));
        }

        section("lookup-null");
        {
            try {
                Locale.lookup(null, Collections.singletonList(Locale.US));
            } catch (NullPointerException ex) {
                System.out.println("priorityList 为 null -> " + ex.getClass().getName());
            }
            try {
                Locale.lookup(LanguageRange.parse("en"), null);
            } catch (NullPointerException ex) {
                System.out.println("locales 为 null -> " + ex.getClass().getName());
            }
        }

        section("lookupTag-basic");
        {
            List<LanguageRange> priorityList = LanguageRange.parse("en-gb, zh-cn;q=0.5");
            Collection<String> tags = Arrays.asList("en-us", "en-gb", "zh-cn");
            System.out.println("best tag -> " + Locale.lookupTag(priorityList, tags));
            List<LanguageRange> zh = LanguageRange.parse("zh-cn-x-private");
            System.out.println("zh-cn-x-private 截断到 zh-cn -> " + Locale.lookupTag(zh, tags));
            List<LanguageRange> ja = LanguageRange.parse("ja-jp");
            System.out.println("无匹配 -> " + Locale.lookupTag(ja, tags));
            List<LanguageRange> onlyPriority = LanguageRange.parse("zh-cn, en-us;q=0.5");
            System.out.println("按优先级取第一个匹配 -> " + Locale.lookupTag(onlyPriority, tags));
        }

        section("lookupTag-null");
        {
            try {
                Locale.lookupTag(null, Collections.singletonList("en-US"));
            } catch (NullPointerException ex) {
                System.out.println("priorityList 为 null -> " + ex.getClass().getName());
            }
            try {
                Locale.lookupTag(LanguageRange.parse("en"), null);
            } catch (NullPointerException ex) {
                System.out.println("tags 为 null -> " + ex.getClass().getName());
            }
        }

        section("setDefault-basic");
        {
            Locale original = Locale.getDefault();
            Locale originalDisplay = Locale.getDefault(Category.DISPLAY);
            Locale originalFormat = Locale.getDefault(Category.FORMAT);
            try {
                Locale.setDefault(Locale.FRANCE);
                System.out.println("setDefault(FRANCE) 后 getDefault -> " + Locale.getDefault());
                System.out.println("DISPLAY -> " + Locale.getDefault(Category.DISPLAY));
                System.out.println("FORMAT -> " + Locale.getDefault(Category.FORMAT));
                Locale.setDefault(Locale.US);
                System.out.println("再设为 US -> " + Locale.getDefault());
            } finally {
                Locale.setDefault(original);
                Locale.setDefault(Category.DISPLAY, originalDisplay);
                Locale.setDefault(Category.FORMAT, originalFormat);
            }
            System.out.println("恢复后 getDefault 等于原值 -> " + Locale.getDefault().equals(original));
            System.out.println("恢复后 DISPLAY 等于原值 -> "
                    + Locale.getDefault(Category.DISPLAY).equals(originalDisplay));
            System.out.println("恢复后 FORMAT 等于原值 -> "
                    + Locale.getDefault(Category.FORMAT).equals(originalFormat));
        }

        section("setDefault-category");
        {
            Locale original = Locale.getDefault();
            Locale originalDisplay = Locale.getDefault(Category.DISPLAY);
            Locale originalFormat = Locale.getDefault(Category.FORMAT);
            try {
                Locale.setDefault(Category.FORMAT, Locale.GERMANY);
                System.out.println("只设 FORMAT=GERMANY -> FORMAT=" + Locale.getDefault(Category.FORMAT));
                System.out.println("DISPLAY 仍是原值 -> " + Locale.getDefault(Category.DISPLAY).equals(originalDisplay));
                System.out.println("getDefault() 不受影响 -> " + Locale.getDefault().equals(original));
            } finally {
                Locale.setDefault(Category.DISPLAY, originalDisplay);
                Locale.setDefault(Category.FORMAT, originalFormat);
                Locale.setDefault(original);
                Locale.setDefault(Category.DISPLAY, originalDisplay);
                Locale.setDefault(Category.FORMAT, originalFormat);
            }
        }

        section("setDefault-null");
        {
            try {
                Locale.setDefault((Locale) null);
            } catch (NullPointerException ex) {
                System.out.println("newLocale 为 null -> " + ex.getMessage());
            }
            try {
                Locale.setDefault((Category) null, Locale.US);
            } catch (NullPointerException ex) {
                System.out.println("category 为 null -> " + ex.getMessage());
            }
            try {
                Locale.setDefault(Category.FORMAT, null);
            } catch (NullPointerException ex) {
                System.out.println("category 重载的 newLocale 为 null -> " + ex.getMessage());
            }
        }

        section("stripExtensions-basic");
        {
            Locale withExt = Locale.forLanguageTag("en-US-u-ca-gregory-x-foo");
            Locale stripped = withExt.stripExtensions();
            System.out.println("原 locale -> " + withExt);
            System.out.println("strip 后 -> " + stripped);
            System.out.println("hasExtensions -> " + stripped.hasExtensions());
            System.out.println("equals forLanguageTag(\"en-US\") -> "
                    + stripped.equals(Locale.forLanguageTag("en-US")));
            System.out.println("返回的是新对象 -> " + (stripped != withExt));
        }

        section("stripExtensions-identity");
        {
            Locale plain = Locale.US;
            Locale result = plain.stripExtensions();
            System.out.println("无扩展时返回 this -> " + (result == plain));
            Locale withAttr = Locale.forLanguageTag("en-US-u-attr1");
            System.out.println("只有属性也算扩展 -> " + withAttr.hasExtensions());
            System.out.println("strip 后 attributes -> " + withAttr.stripExtensions().getUnicodeLocaleAttributes());
        }

        section("toLanguageTag-basic");
        {
            System.out.println("US -> " + Locale.US.toLanguageTag());
            System.out.println("UK -> " + Locale.UK.toLanguageTag());
            System.out.println("SIMPLIFIED_CHINESE -> " + Locale.SIMPLIFIED_CHINESE.toLanguageTag());
            System.out.println("ENGLISH -> " + Locale.ENGLISH.toLanguageTag());
            System.out.println("new Locale(\"zh\", \"CN\") -> " + new Locale("zh", "CN").toLanguageTag());
            System.out.println("ROOT -> " + Locale.ROOT.toLanguageTag());
            System.out.println("forLanguageTag(\"zh-Hant-TW\") 往返 -> "
                    + Locale.forLanguageTag("zh-Hant-TW").toLanguageTag());
            System.out.println("带扩展 en-US-u-ca-gregory -> "
                    + Locale.forLanguageTag("en-US-u-ca-gregory").toLanguageTag());
        }

        section("toLanguageTag-special");
        {
            System.out.println("旧代码 iw -> " + new Locale("iw").toLanguageTag());
            System.out.println("旧代码 ji -> " + new Locale("ji").toLanguageTag());
            System.out.println("旧代码 in -> " + new Locale("in").toLanguageTag());
            System.out.println("no_NO_NY -> " + new Locale("no", "NO", "NY").toLanguageTag());
            System.out.println("空语言 -> " + new Locale("").toLanguageTag());
            System.out.println("非法国家 USA 被省略 -> " + new Locale("en", "USA").toLanguageTag());
            System.out.println("合法变体 POSIX -> " + new Locale("en", "US", "POSIX").toLanguageTag());
            System.out.println("过短的变体 WIN 走私有扩展 -> " + new Locale("en", "US", "WIN").toLanguageTag());
            System.out.println("xx_YY 只是格式合法 -> " + new Locale("xx", "YY").toLanguageTag());
        }

        section("toString-basic");
        {
            System.out.println("US -> " + Locale.US);
            System.out.println("FRANCE -> " + Locale.FRANCE);
            System.out.println("SIMPLIFIED_CHINESE -> " + Locale.SIMPLIFIED_CHINESE);
            System.out.println("ROOT -> [" + Locale.ROOT + "]");
            System.out.println("ENGLISH -> " + Locale.ENGLISH);
            System.out.println("new Locale(\"en\", \"US\", \"POSIX\") -> " + new Locale("en", "US", "POSIX"));
            System.out.println("new Locale(\"\", \"GB\") -> " + new Locale("", "GB"));
            System.out.println("new Locale(\"de\", \"\", \"POSIX\") -> " + new Locale("de", "", "POSIX"));
        }

        section("toString-script-ext");
        {
            System.out.println("zh-Hans-CN -> " + Locale.forLanguageTag("zh-Hans-CN"));
            System.out.println("zh-Hant-TW-x-java -> " + Locale.forLanguageTag("zh-Hant-TW-x-java"));
            System.out.println("th-TH-u-nu-thai -> " + Locale.forLanguageTag("th-TH-u-nu-thai"));
            System.out.println("zh-CN-u-ca-chinese -> " + Locale.forLanguageTag("zh-CN-u-ca-chinese"));
            System.out.println("只有私有扩展 x-java（无语言和国家） -> [" + Locale.forLanguageTag("x-java") + "]");
            Locale built = new Locale.Builder().setLanguage("zh").setScript("Hans").setRegion("CN").build();
            System.out.println("Builder zh-Hans-CN -> " + built);
        }
    }
}
