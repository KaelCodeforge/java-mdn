---
title: getDisplayNames()
compat: java.util.Calendar#getDisplayNames
---

# getDisplayNames()

```java
public Map<String, Integer> getDisplayNames(int field, int style, java.util.Locale locale)
```

## 描述

返回一个 `Map`，包含给定 `style` 与 `locale` 下日历字段 `field` 的全部名称及其对应的字段值。例如，如果本 `Calendar` 是 `GregorianCalendar`，在英文地区的短样式下，返回的映射包含 `"Jan"` 到 {{Jref java.util.Calendar#JANUARY}}、`"Feb"` 到 {{Jref java.util.Calendar#FEBRUARY}} 等条目。

窄名（narrow name）可能使用单个字符而不唯一，例如 `"S"` 同时表示 Sunday 和 Saturday；这种情况下，有歧义的窄名不会放入返回的 `Map`。本方法还可能参考其他日历字段的值来确定一组名称，例如历法为阴阳历时，如果 {{Jref java.util.Calendar#YEAR}} 指定的年份有闰月，返回的月份名会包含闰月名，并把月份名映射到该年份对应的字段值。默认实现支持 `DateFormatSymbols` 中包含的名称，例如 `field` 为 {{Jref java.util.Calendar#MONTH}} 且 `style` 为 {{Jref java.util.Calendar#ALL_STYLES}} 时，返回的 `Map` 包含 `getShortMonths()` 与 `getMonths()` 返回的全部字符串。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要返回显示名称的日历字段编号，例如 <code>Calendar.MONTH</code>、<code>Calendar.DAY_OF_WEEK</code>。</dd>
</dl>
<dl class="api-list">
<dt><code>style</code></dt>
<dd>字符串表示采用的样式，取值为 <code>SHORT_FORMAT</code>（即 <code>SHORT</code>）、<code>SHORT_STANDALONE</code>、<code>LONG_FORMAT</code>（即 <code>LONG</code>）、<code>LONG_STANDALONE</code>、<code>NARROW_FORMAT</code> 或 <code>NARROW_STANDALONE</code>；也可以用 <code>ALL_STYLES</code> 同时获取短名和长名。</dd>
</dl>
<dl class="api-list">
<dt><code>locale</code></dt>
<dd>显示名称所使用的地区。</dd>
</dl>

## 返回值

返回 `Map<String, Integer>`，键是给定 `style` 与 `locale` 下该字段的全部显示名称，值是对应的字段值；如果该字段没有定义显示名称，返回 `null`。

## 异常

| 情况 | 异常类型 |
|---|---|
| `field` 或 `style` 非法，或本 `Calendar` 处于非宽松模式且存在非法的日历字段值 | `IllegalArgumentException` |
| `locale` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getDisplayNames-basic -->
```java
Calendar namesCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
Map<String, Integer> shortMonths = namesCal.getDisplayNames(Calendar.MONTH, Calendar.SHORT_FORMAT, Locale.US);
System.out.println("短月份数量 = " + shortMonths.size());
// => 短月份数量 = 12
System.out.println("Jan -> " + shortMonths.get("Jan") + ", Dec -> " + shortMonths.get("Dec"));
// => Jan -> 0, Dec -> 11
Map<String, Integer> longMonths = namesCal.getDisplayNames(Calendar.MONTH, Calendar.LONG_FORMAT, Locale.US);
System.out.println("January -> " + longMonths.get("January"));
// => January -> 0
Map<String, Integer> allMonths = namesCal.getDisplayNames(Calendar.MONTH, Calendar.ALL_STYLES, Locale.US);
System.out.println("ALL_STYLES 数量 = " + allMonths.size()
        + ", 含 Jan = " + allMonths.containsKey("Jan")
        + ", 含 January = " + allMonths.containsKey("January"));
// => ALL_STYLES 数量 = 23, 含 Jan = true, 含 January = true
System.out.println("DAY_OF_MONTH = " + namesCal.getDisplayNames(Calendar.DAY_OF_MONTH, Calendar.ALL_STYLES, Locale.US));
// => DAY_OF_MONTH = null
try {
    namesCal.getDisplayNames(Calendar.MONTH, 999, Locale.US);
} catch (IllegalArgumentException e) {
    System.out.println("非法 style -> " + e.getClass().getSimpleName());
// => 非法 style -> IllegalArgumentException
}
try {
    namesCal.getDisplayNames(Calendar.MONTH, Calendar.LONG_FORMAT, null);
} catch (NullPointerException e) {
    System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
// => locale 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getDisplayNames}}

## 参见

- {{Jref java.util.Calendar#getDisplayName}}：查询某个字段当前值的显示名称
- {{Jref java.util.Calendar#MONTH}}：月份字段
- {{Jref java.util.Calendar#DAY_OF_WEEK}}：星期字段
- {{Jref java.util.Calendar#ALL_STYLES}}：同时包含短名与长名的样式
- [`Calendar`](../index.md)：这个类型的全部成员
