---
title: getDisplayName()
compat: java.util.Currency#getDisplayName
---

# getDisplayName()

```java
public String getDisplayName()
public String getDisplayName(java.util.Locale locale)
```

## 描述

`Currency` 的 **`getDisplayName`** 返回适合向用户展示的货币名称：无参重载使用默认的 `DISPLAY` 区域，带 `Locale` 的重载使用指定区域。如果该区域找不到合适的显示名，就退回到 ISO 4217 货币代码。

无参形式等价于调用 `getDisplayName(Locale.getDefault(Locale.Category.DISPLAY))`。

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>要获取货币显示名的区域（<code>Locale</code>），不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `String`：这种货币在该区域下的显示名（例如 `USD` 在 `Locale.US` 下是 `US Dollar`，在 `Locale.JAPAN` 下是 `米ドル`）。如果指定区域没有合适的显示名，返回 ISO 4217 货币代码本身。无参重载返回默认 `DISPLAY` 区域下的结果。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `locale` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Currency/CurrencyJob079.java#getDisplayName-locale -->
```java
Currency displayUsd = Currency.getInstance("USD");
System.out.println("USD / Locale.US -> " + displayUsd.getDisplayName(Locale.US));
// => USD / Locale.US -> US Dollar
System.out.println("USD / Locale.FRANCE -> " + displayUsd.getDisplayName(Locale.FRANCE));
// => USD / Locale.FRANCE -> dollar des États-Unis
System.out.println("USD / Locale.JAPAN -> " + displayUsd.getDisplayName(Locale.JAPAN));
// => USD / Locale.JAPAN -> 米ドル
System.out.println("无参等价于传入默认 DISPLAY 区域: "
        + displayUsd.getDisplayName().equals(displayUsd.getDisplayName(Locale.getDefault(Locale.Category.DISPLAY))));
// => 无参等价于传入默认 DISPLAY 区域: true
try {
    displayUsd.getDisplayName(null);
} catch (NullPointerException e) {
    System.out.println("null Locale -> " + e.getClass().getSimpleName());
// => null Locale -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Currency#getDisplayName, java.util.Currency#getDisplayName-Locale}}

## 参见

- {{Jref java.util.Currency#getSymbol}}：同一区域下更短的货币符号
- {{Jref java.util.Currency#getCurrencyCode}}：不随区域变化的 ISO 4217 代码
- [`Currency`](../index.md)：这个类型的全部成员
