---
title: getDisplayName()
compat: java.util.Calendar#getDisplayName
---

# getDisplayName()

```java
public String getDisplayName(int field, int style, java.util.Locale locale)
```

## 描述

返回给定 `style` 与 `locale` 下日历字段 `field` 的当前值的字符串表示；如果该字段没有适用的字符串表示，返回 `null`。本方法只在字符串表示适用于该字段时才调用 {{Jref java.util.Calendar#get}} 读取字段值。

例如，如果本 `Calendar` 是 `GregorianCalendar` 且日期为 2005-01-01，那么 `MONTH` 字段在英文长样式下是 `"January"`，短样式下是 `"Jan"`；而 `DAY_OF_MONTH` 字段没有字符串表示，本方法返回 `null`。默认实现支持 `DateFormatSymbols` 在给定 `locale` 中具有名称的日历字段。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要返回字符串表示的日历字段编号，例如 <code>Calendar.MONTH</code>、<code>Calendar.DAY_OF_WEEK</code>。</dd>
</dl>
<dl class="api-list">
<dt><code>style</code></dt>
<dd>字符串表示采用的样式，取值为 <code>SHORT_FORMAT</code>（即 <code>SHORT</code>）、<code>SHORT_STANDALONE</code>、<code>LONG_FORMAT</code>（即 <code>LONG</code>）、<code>LONG_STANDALONE</code>、<code>NARROW_FORMAT</code> 或 <code>NARROW_STANDALONE</code>。</dd>
</dl>
<dl class="api-list">
<dt><code>locale</code></dt>
<dd>字符串表示所使用的地区；<code>locale</code> 中指定的任何日历类型都会被忽略。</dd>
</dl>

## 返回值

返回给定 `field` 在当前值、给定 `style` 和 `locale` 下的字符串表示，类型为 `String`；如果该字段没有适用的字符串表示，返回 `null`。该结论取决于字段值：例如 `MONTH` 返回月份名，`DAY_OF_MONTH` 始终返回 `null`。

## 异常

| 情况 | 异常类型 |
|---|---|
| `field` 或 `style` 非法，或本 `Calendar` 处于非宽松模式且存在非法的日历字段值 | `IllegalArgumentException` |
| `locale` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Calendar/CalendarJob008Methods.java#getDisplayName-basic -->
```java
Calendar nameCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
nameCal.clear();
nameCal.set(2005, Calendar.JANUARY, 1);
System.out.println("MONTH LONG_FORMAT = " + nameCal.getDisplayName(Calendar.MONTH, Calendar.LONG_FORMAT, Locale.US));
// => MONTH LONG_FORMAT = January
System.out.println("MONTH SHORT_FORMAT = " + nameCal.getDisplayName(Calendar.MONTH, Calendar.SHORT_FORMAT, Locale.US));
// => MONTH SHORT_FORMAT = Jan
System.out.println("MONTH SHORT_STANDALONE = " + nameCal.getDisplayName(Calendar.MONTH, Calendar.SHORT_STANDALONE, Locale.US));
// => MONTH SHORT_STANDALONE = Jan
System.out.println("MONTH NARROW_FORMAT = " + nameCal.getDisplayName(Calendar.MONTH, Calendar.NARROW_FORMAT, Locale.US));
// => MONTH NARROW_FORMAT = J
System.out.println("DAY_OF_WEEK LONG_FORMAT = " + nameCal.getDisplayName(Calendar.DAY_OF_WEEK, Calendar.LONG_FORMAT, Locale.US));
// => DAY_OF_WEEK LONG_FORMAT = Saturday
System.out.println("DAY_OF_MONTH = " + nameCal.getDisplayName(Calendar.DAY_OF_MONTH, Calendar.LONG_FORMAT, Locale.US));
// => DAY_OF_MONTH = null
try {
    nameCal.getDisplayName(Calendar.MONTH, 999, Locale.US);
} catch (IllegalArgumentException e) {
    System.out.println("非法 style -> " + e.getClass().getSimpleName());
// => 非法 style -> IllegalArgumentException
}
try {
    nameCal.getDisplayName(Calendar.MONTH, Calendar.LONG_FORMAT, null);
} catch (NullPointerException e) {
    System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
// => locale 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#getDisplayName}}

## 参见

- {{Jref java.util.Calendar#getDisplayNames}}：获取某个字段的全部名称及对应字段值
- {{Jref java.util.Calendar#get}}：读取字段的数值
- {{Jref java.util.Calendar#MONTH}}：月份字段
- {{Jref java.util.Calendar#DAY_OF_WEEK}}：星期字段
- [`Calendar`](../index.md)：这个类型的全部成员
