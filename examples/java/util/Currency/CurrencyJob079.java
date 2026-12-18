import java.util.Currency;
import java.util.Locale;
import java.util.Set;

/** Currency 的工厂方法、代码、数值代码、符号、显示名与 toString 示例 */
public class CurrencyJob079 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        Currency overview = Currency.getInstance("USD");
        System.out.println("代码: " + overview.getCurrencyCode());
        System.out.println("符号 (Locale.US): " + overview.getSymbol(Locale.US));
        System.out.println("名称 (Locale.JAPAN): " + overview.getDisplayName(Locale.JAPAN));
        System.out.println("是否同一实例: " + (overview == Currency.getInstance(Locale.US)));

        section("getInstance-currency-code");
        Currency usd = Currency.getInstance("USD");
        System.out.println("getInstance(\"USD\").getCurrencyCode() -> " + usd.getCurrencyCode());
        System.out.println("同一货币只有一个实例: " + (usd == Currency.getInstance("USD")));
        try {
            Currency.getInstance("ABC");
        } catch (IllegalArgumentException e) {
            System.out.println("未知代码 -> " + e.getClass().getSimpleName());
        }
        try {
            Currency.getInstance("usd");
        } catch (IllegalArgumentException e) {
            System.out.println("小写代码 -> " + e.getClass().getSimpleName());
        }
        try {
            Currency.getInstance((String) null);
        } catch (NullPointerException e) {
            System.out.println("null 代码 -> " + e.getClass().getSimpleName());
        }

        section("getInstance-locale");
        Currency fromCountry = Currency.getInstance(Locale.US);
        System.out.println("Locale.US -> " + fromCountry.getCurrencyCode());
        System.out.println("与按代码取是同一实例: " + (fromCountry == Currency.getInstance("USD")));
        System.out.println("Locale.FRANCE -> " + Currency.getInstance(Locale.FRANCE).getCurrencyCode());
        System.out.println("Locale.JAPAN -> " + Currency.getInstance(Locale.JAPAN).getCurrencyCode());
        System.out.println("南极洲没有货币: " + Currency.getInstance(new Locale("", "AQ")));
        try {
            Currency.getInstance(new Locale("", "XX"));
        } catch (IllegalArgumentException e) {
            System.out.println("不支持的国家代码 -> " + e.getClass().getSimpleName());
        }
        try {
            Currency.getInstance(new Locale("", ""));
        } catch (IllegalArgumentException e) {
            System.out.println("Locale 没有国家代码 -> " + e.getClass().getSimpleName());
        }
        try {
            Currency.getInstance((Locale) null);
        } catch (NullPointerException e) {
            System.out.println("null Locale -> " + e.getClass().getSimpleName());
        }

        section("getAvailableCurrencies-set");
        Set<Currency> available = Currency.getAvailableCurrencies();
        System.out.println("包含 USD: " + available.contains(Currency.getInstance("USD")));
        System.out.println("包含 EUR: " + available.contains(Currency.getInstance("EUR")));
        System.out.println("包含 JPY: " + available.contains(Currency.getInstance("JPY")));
        available.clear();
        System.out.println("清空返回的集合不影响运行时: "
                + Currency.getAvailableCurrencies().contains(Currency.getInstance("USD")));

        section("getCurrencyCode-iso-code");
        System.out.println("USD -> " + Currency.getInstance("USD").getCurrencyCode());
        System.out.println("Locale.US 对应的货币代码 -> " + Currency.getInstance(Locale.US).getCurrencyCode());
        System.out.println("JPY -> " + Currency.getInstance("JPY").getCurrencyCode());

        section("getDefaultFractionDigits-digits");
        System.out.println("USD -> " + Currency.getInstance("USD").getDefaultFractionDigits());
        System.out.println("JPY -> " + Currency.getInstance("JPY").getDefaultFractionDigits());
        System.out.println("XDR -> " + Currency.getInstance("XDR").getDefaultFractionDigits());

        section("getDisplayName-locale");
        Currency displayUsd = Currency.getInstance("USD");
        System.out.println("USD / Locale.US -> " + displayUsd.getDisplayName(Locale.US));
        System.out.println("USD / Locale.FRANCE -> " + displayUsd.getDisplayName(Locale.FRANCE));
        System.out.println("USD / Locale.JAPAN -> " + displayUsd.getDisplayName(Locale.JAPAN));
        System.out.println("无参等价于传入默认 DISPLAY 区域: "
                + displayUsd.getDisplayName().equals(displayUsd.getDisplayName(Locale.getDefault(Locale.Category.DISPLAY))));
        try {
            displayUsd.getDisplayName(null);
        } catch (NullPointerException e) {
            System.out.println("null Locale -> " + e.getClass().getSimpleName());
        }

        section("getNumericCode-numeric");
        System.out.println("USD -> " + Currency.getInstance("USD").getNumericCode());
        System.out.println("JPY -> " + Currency.getInstance("JPY").getNumericCode());
        System.out.println("EUR -> " + Currency.getInstance("EUR").getNumericCode());

        section("getSymbol-locale");
        Currency symbolUsd = Currency.getInstance("USD");
        System.out.println("USD / Locale.US -> " + symbolUsd.getSymbol(Locale.US));
        System.out.println("USD / Locale.CANADA -> " + symbolUsd.getSymbol(Locale.CANADA));
        System.out.println("EUR / Locale.FRANCE -> " + Currency.getInstance("EUR").getSymbol(Locale.FRANCE));
        System.out.println("无参等价于传入默认 DISPLAY 区域: "
                + symbolUsd.getSymbol().equals(symbolUsd.getSymbol(Locale.getDefault(Locale.Category.DISPLAY))));
        try {
            symbolUsd.getSymbol(null);
        } catch (NullPointerException e) {
            System.out.println("null Locale -> " + e.getClass().getSimpleName());
        }

        section("toString-code");
        Currency eur = Currency.getInstance("EUR");
        System.out.println("eur.toString() -> " + eur);
        System.out.println("与 getCurrencyCode 相同: " + eur.toString().equals(eur.getCurrencyCode()));
    }
}
