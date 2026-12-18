---
title: getInstance()
compat: java.util.Currency#getInstance
---

# getInstance()

```java
public static Currency getInstance(java.util.Locale locale)
public static Currency getInstance(String currencyCode)
```

## 描述

`Currency` 的 **`getInstance`** 工厂方法有两个重载：按 ISO 4217 货币代码取，或按 `Locale` 的国家代码取。同一种货币在整个运行时只会有一个实例，所以反复调用得到的是同一个对象。

`getInstance(Locale)` 只使用 `locale` 的国家代码，语言与变体部分会被忽略；同一个国家随时代更换货币时，结果也会随之变化，例如欧洲货币联盟的创始成员国在欧元启用前返回各自旧国币，启用后返回欧元。没有货币的地区（例如南极洲）返回 `null`。

`getInstance(String)` 要求代码恰好是 3 个受支持的大写字母；不认识的代码、小写的代码、长度不对的代码都会抛出 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>要取货币的 <code>Locale</code>；只看它的国家代码，语言和变体部分被忽略。</dd>
<dt><code>currencyCode</code></dt>
<dd>ISO 4217 货币代码，例如 <code>USD</code>、<code>EUR</code>、<code>JPY</code>。</dd>
</dl>

## 返回值

返回该国家或该代码对应的 **`Currency` 单例**。按 `Locale` 取时，如果该地区没有货币（例如南极洲），返回 `null`；按代码取时不会返回 `null`。同一货币无论从哪种方式取得，返回的都是同一个实例，可以直接用 `==` 比较。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `currencyCode` 为 `null` | `NullPointerException` |
| `currencyCode` 不是受支持的 ISO 4217 代码（长度不是 3、小写或未知代码） | `IllegalArgumentException` |
| `locale` 为 `null` | `NullPointerException` |
| `locale` 的国家代码不是受支持的 ISO 3166 国家代码（包括空字符串） | `IllegalArgumentException` |

## 示例

**按货币代码取**

<!-- doctest java/util/Currency/CurrencyJob079.java#getInstance-currency-code -->
```java
Currency usd = Currency.getInstance("USD");
System.out.println("getInstance(\"USD\").getCurrencyCode() -> " + usd.getCurrencyCode());
// => getInstance("USD").getCurrencyCode() -> USD
System.out.println("同一货币只有一个实例: " + (usd == Currency.getInstance("USD")));
// => 同一货币只有一个实例: true
try {
    Currency.getInstance("ABC");
} catch (IllegalArgumentException e) {
    System.out.println("未知代码 -> " + e.getClass().getSimpleName());
// => 未知代码 -> IllegalArgumentException
}
try {
    Currency.getInstance("usd");
} catch (IllegalArgumentException e) {
    System.out.println("小写代码 -> " + e.getClass().getSimpleName());
// => 小写代码 -> IllegalArgumentException
}
try {
    Currency.getInstance((String) null);
} catch (NullPointerException e) {
    System.out.println("null 代码 -> " + e.getClass().getSimpleName());
// => null 代码 -> NullPointerException
}
```
<!-- /doctest -->

**按 `Locale` 的国家取**

<!-- doctest java/util/Currency/CurrencyJob079.java#getInstance-locale -->
```java
Currency fromCountry = Currency.getInstance(Locale.US);
System.out.println("Locale.US -> " + fromCountry.getCurrencyCode());
// => Locale.US -> USD
System.out.println("与按代码取是同一实例: " + (fromCountry == Currency.getInstance("USD")));
// => 与按代码取是同一实例: true
System.out.println("Locale.FRANCE -> " + Currency.getInstance(Locale.FRANCE).getCurrencyCode());
// => Locale.FRANCE -> EUR
System.out.println("Locale.JAPAN -> " + Currency.getInstance(Locale.JAPAN).getCurrencyCode());
// => Locale.JAPAN -> JPY
System.out.println("南极洲没有货币: " + Currency.getInstance(new Locale("", "AQ")));
// => 南极洲没有货币: null
try {
    Currency.getInstance(new Locale("", "XX"));
} catch (IllegalArgumentException e) {
    System.out.println("不支持的国家代码 -> " + e.getClass().getSimpleName());
// => 不支持的国家代码 -> IllegalArgumentException
}
try {
    Currency.getInstance(new Locale("", ""));
} catch (IllegalArgumentException e) {
    System.out.println("Locale 没有国家代码 -> " + e.getClass().getSimpleName());
// => Locale 没有国家代码 -> IllegalArgumentException
}
try {
    Currency.getInstance((Locale) null);
} catch (NullPointerException e) {
    System.out.println("null Locale -> " + e.getClass().getSimpleName());
// => null Locale -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Currency#getInstance-Locale, java.util.Currency#getInstance-String}}

## 参见

- {{Jref java.util.Currency#getAvailableCurrencies}}：列出所有可用的货币
- {{Jref java.util.Currency#getCurrencyCode}}：把实例还原成货币代码
- [`Currency`](../index.md)：这个类型的全部成员
