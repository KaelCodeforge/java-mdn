---
title: getSymbol()
compat: java.util.Currency#getSymbol
---

# getSymbol()

```java
public String getSymbol()
public String getSymbol(java.util.Locale locale)
```

## 描述

`Currency` 的 **`getSymbol`** 返回这种货币在某个区域下用于显示的货币符号：无参重载使用默认的 `DISPLAY` 区域，带 `Locale` 的重载使用指定区域。以美元为例，在 `Locale.US` 下符号是 `$`，在其它区域可能是 `US$`；如果确定不了符号，就回退到 ISO 4217 货币代码。

无参形式等价于调用 `getSymbol(Locale.getDefault(Locale.Category.DISPLAY))`。

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>要获取货币符号的区域（<code>Locale</code>），不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `String`：该区域下这种货币的符号（例如美元在 `Locale.US` 下是 `$`，在 `Locale.CANADA` 下是 `US$`；欧元在 `Locale.FRANCE` 下是 `€`）。如果无法确定符号，返回 ISO 4217 货币代码本身。无参重载返回默认 `DISPLAY` 区域下的结果。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `locale` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Currency/CurrencyJob079.java#getSymbol-locale -->
```java
Currency symbolUsd = Currency.getInstance("USD");
System.out.println("USD / Locale.US -> " + symbolUsd.getSymbol(Locale.US));
// => USD / Locale.US -> $
System.out.println("USD / Locale.CANADA -> " + symbolUsd.getSymbol(Locale.CANADA));
// => USD / Locale.CANADA -> US$
System.out.println("EUR / Locale.FRANCE -> " + Currency.getInstance("EUR").getSymbol(Locale.FRANCE));
// => EUR / Locale.FRANCE -> €
System.out.println("无参等价于传入默认 DISPLAY 区域: "
        + symbolUsd.getSymbol().equals(symbolUsd.getSymbol(Locale.getDefault(Locale.Category.DISPLAY))));
// => 无参等价于传入默认 DISPLAY 区域: true
try {
    symbolUsd.getSymbol(null);
} catch (NullPointerException e) {
    System.out.println("null Locale -> " + e.getClass().getSimpleName());
// => null Locale -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Currency#getSymbol, java.util.Currency#getSymbol-Locale}}

## 参见

- {{Jref java.util.Currency#getDisplayName}}：同一区域下完整的货币名称
- {{Jref java.util.Currency#getCurrencyCode}}：不随区域变化的 ISO 4217 代码
- [`Currency`](../index.md)：这个类型的全部成员
