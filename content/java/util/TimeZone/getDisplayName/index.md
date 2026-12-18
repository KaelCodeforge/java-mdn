---
title: getDisplayName()
compat: java.util.TimeZone#getDisplayName
---

# getDisplayName()

```java
public final String getDisplayName()
public final String getDisplayName(java.util.Locale locale)
public final String getDisplayName(boolean daylight, int style)
public String getDisplayName(boolean daylight, int style, java.util.Locale locale)
```

## 描述

`TimeZone` 的 **`getDisplayName`** 返回适合展示给用户看的时区名称，例如 `"Pacific Standard Time"` 或 `"PST"`。四个重载在"默认 locale 还是指定 locale"与"是否自定义夏令时/样式"两个维度上组合：

- `getDisplayName()` 等价于 `getDisplayName(false, LONG, Locale.getDefault(Locale.Category.DISPLAY))`；
- `getDisplayName(locale)` 等价于 `getDisplayName(false, LONG, locale)`；
- `getDisplayName(daylight, style)` 等价于 `getDisplayName(daylight, style, 默认 DISPLAY locale)`；
- 三个参数的版本最完整，可以同时指定是否取夏令时名称、样式和 locale。

`daylight` 为 `true` 时返回夏令时名称，即使该时区并不实行夏令时；为 `false` 时返回标准时间名称。查找名称时按 `ResourceBundle` 的 locale 搜索路径（包含 `Locale.ROOT`）找；都找不到时返回归一化自定义 ID 格式的字符串，例如 `"GMT+08:00"`。

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>用来提供显示名称的 locale。为 <code>null</code> 时抛 <code>NullPointerException</code>。</dd>
<dt><code>daylight</code></dt>
<dd><code>true</code> 表示取夏令时名称，<code>false</code> 表示取标准时间名称。</dd>
<dt><code>style</code></dt>
<dd>名称样式，只能是 <code>TimeZone.LONG</code> 或 <code>TimeZone.SHORT</code>；其他值抛 <code>IllegalArgumentException</code>。</dd>
</dl>

## 返回值

返回 `String`，即该时区在对应 locale 下的人类可读名称。`LONG` 样式给出完整名称（如 `Pacific Standard Time`），`SHORT` 样式给出缩写（如 `PST`）。若给定 locale 的搜索路径里找不到名称，返回归一化自定义 ID 格式的字符串（如 `GMT+08:00`）。无参和两参重载使用默认的 DISPLAY locale。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `style` 既不是 `LONG` 也不是 `SHORT` | `IllegalArgumentException` |
| 带 `locale` 的重载收到 `null` | `NullPointerException` |

## 示例

**默认 locale 与指定 locale**

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getDisplayName-default -->
```java
TimeZone laDef = TimeZone.getTimeZone("America/Los_Angeles");
String viaDefault = laDef.getDisplayName();
String explicit = laDef.getDisplayName(false, TimeZone.LONG,
        Locale.getDefault(Locale.Category.DISPLAY));
System.out.println("等价于 getDisplayName(false, LONG, 默认 DISPLAY locale): "
        + viaDefault.equals(explicit));
// => 等价于 getDisplayName(false, LONG, 默认 DISPLAY locale): true
System.out.println("返回非空字符串: " + (!viaDefault.isEmpty()));
// => 返回非空字符串: true
```
<!-- /doctest -->

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getDisplayName-locale -->
```java
TimeZone laLoc = TimeZone.getTimeZone("America/Los_Angeles");
System.out.println("Locale.US 长名称: " + laLoc.getDisplayName(Locale.US));
// => Locale.US 长名称: Pacific Standard Time
System.out.println("等价于 getDisplayName(false, LONG, Locale.US): "
        + laLoc.getDisplayName(Locale.US).equals(laLoc.getDisplayName(false, TimeZone.LONG, Locale.US)));
// => 等价于 getDisplayName(false, LONG, Locale.US): true
try {
    laLoc.getDisplayName(null);
} catch (NullPointerException e) {
    System.out.println("locale 为 null 抛: " + e.getClass().getSimpleName());
// => locale 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

**指定样式与夏令时名称**

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getDisplayName-style -->
```java
TimeZone laDefStyle = TimeZone.getTimeZone("America/Los_Angeles");
System.out.println("与指定默认 DISPLAY locale 的结果一致: "
        + laDefStyle.getDisplayName(false, TimeZone.LONG).equals(
                laDefStyle.getDisplayName(false, TimeZone.LONG,
                        Locale.getDefault(Locale.Category.DISPLAY))));
// => 与指定默认 DISPLAY locale 的结果一致: true
System.out.println("SHORT 与 LONG 不同: "
        + !laDefStyle.getDisplayName(false, TimeZone.SHORT)
                .equals(laDefStyle.getDisplayName(false, TimeZone.LONG)));
// => SHORT 与 LONG 不同: true
System.out.println("daylight 参数影响结果: "
        + !laDefStyle.getDisplayName(true, TimeZone.LONG)
                .equals(laDefStyle.getDisplayName(false, TimeZone.LONG)));
// => daylight 参数影响结果: true
try {
    laDefStyle.getDisplayName(false, 99);
} catch (IllegalArgumentException e) {
    System.out.println("非法 style 抛: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 非法 style 抛: IllegalArgumentException: Illegal style: 99
}
```
<!-- /doctest -->

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getDisplayName-style-locale -->
```java
TimeZone laAll = TimeZone.getTimeZone("America/Los_Angeles");
System.out.println("标准时间 LONG: " + laAll.getDisplayName(false, TimeZone.LONG, Locale.US));
// => 标准时间 LONG: Pacific Standard Time
System.out.println("夏令时 LONG: " + laAll.getDisplayName(true, TimeZone.LONG, Locale.US));
// => 夏令时 LONG: Pacific Daylight Time
System.out.println("标准时间 SHORT: " + laAll.getDisplayName(false, TimeZone.SHORT, Locale.US));
// => 标准时间 SHORT: PST
System.out.println("夏令时 SHORT: " + laAll.getDisplayName(true, TimeZone.SHORT, Locale.US));
// => 夏令时 SHORT: PDT
TimeZone customDisp = TimeZone.getTimeZone("GMT+08:00");
System.out.println("自定义时区找不到名称时用归一化 ID: "
        + customDisp.getDisplayName(true, TimeZone.LONG, Locale.US));
// => 自定义时区找不到名称时用归一化 ID: GMT+08:00
try {
    laAll.getDisplayName(false, 7, Locale.US);
} catch (IllegalArgumentException e) {
    System.out.println("非法 style 抛: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 非法 style 抛: IllegalArgumentException: Illegal style: 7
}
try {
    laAll.getDisplayName(false, TimeZone.LONG, null);
} catch (NullPointerException e) {
    System.out.println("locale 为 null 抛: " + e.getClass().getSimpleName());
// => locale 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#getDisplayName, java.util.TimeZone#getDisplayName-Locale, java.util.TimeZone#getDisplayName-boolean-int, java.util.TimeZone#getDisplayName-boolean-int-Locale}}

## 参见

- {{Jref java.util.TimeZone#LONG}} —— 长名称样式
- {{Jref java.util.TimeZone#SHORT}} —— 缩写样式
- {{Jref java.util.TimeZone#getID}} —— 时区原始 ID，`getDisplayName` 找不到名称时会退回归一化 ID
- [`TimeZone`](../index.md) —— 这个类型的全部成员
