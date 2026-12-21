---
title: parse()
compat: java.util.Date#parse
---

# parse()

```java
public static long parse(String string)
```

## 描述

`Date.parse(String)` 尝试把字符串 `s` 解释为日期和时间。如果成功，返回的时刻用距离 epoch（1970 年 1 月 1 日 00:00:00 GMT）的毫秒数表示；如果失败，抛出 `IllegalArgumentException`。

它接受多种语法，特别是能识别 IETF 标准日期格式 `"Sat, 12 Aug 1995 13:30:00 GMT"`。它也能识别美国本土的时区缩写（`EST`、`PST` 等），但一般使用建议写时区偏移，例如 `"Sat, 12 Aug 1995 13:30:00 GMT+0430"`。如果字符串没有指定时区，则按**本地时区**解释。`GMT` 与 `UTC` 视为等价。

解析规则是从左向右扫描字符串、寻找感兴趣的数据：

**括号与允许的字符**

`s` 中位于 ASCII 括号 `(` 和 `)` 之间的内容会被忽略，括号可以嵌套。除此之外，`s` 中只允许以下 ASCII 字符和空白字符：

```text
abcdefghijklmnopqrstuvwxyz
ABCDEFGHIJKLMNOPQRSTUVWXYZ
0123456789,+-:/
```

**连续数字序列按十进制数处理**

- 如果数字前面是 `+` 或 `-`，并且已经识别出年份，那么这个数字是**时区偏移**。数字小于 24 时，偏移量以小时计；否则视为无标点的 24 小时制分钟偏移（例如 `0430` 表示 4 小时 30 分）。前面的 `-` 表示向西的偏移。时区偏移总是相对 UTC（格林尼治）。例如字符串中出现的 `-5` 表示"格林尼治以西五小时"，`+0430` 表示"格林尼治以东四小时三十分"。允许冗余地写出 `GMT`、`UT` 或 `UTC`，例如 `GMT-5` 或 `utc+0430`。
- 满足下列条件之一时，数字被视为**年份**：
  - 数字大于等于 70，且后面跟着空格、逗号、斜杠或字符串结束；
  - 数字小于 70，且月和日都已经识别出来。
  识别出的年份小于 100 时，按缩写年份解释：相对于 `Date` 类被初始化时刻之前 80 年、之后 19 年的那个世纪。调整年份数字后再减去 1900。例如当前年是 1999 时，19 到 99 被当作 1919 到 1999，0 到 18 被当作 2000 到 2018。注意这与 `SimpleDateFormat` 对小于 100 的年份的解释略有不同。
- 数字后面跟着冒号时，视为**小时**；如果小时已经识别过，则视为**分钟**。
- 数字后面跟着斜杠时，视为**月份**（会减 1 变成 `0` 到 `11`）；如果月份已经识别过，则视为**该月的第几天**。
- 数字后面跟着空白、逗号、连字符或字符串结束时：如果已识别小时但尚未识别分钟，则视为分钟；否则如果已识别分钟但尚未识别秒，则视为秒；否则视为该月的第几天。

**连续字母序列按单词处理**

- 忽略大小写匹配 `AM` 的单词被忽略（但如果小时尚未识别，或小时小于 1 或大于 12，解析失败）。
- 忽略大小写匹配 `PM` 的单词给小时加 12（同样，如果小时尚未识别或不在 1 到 12 之间，解析失败）。
- 忽略大小写匹配 `SUNDAY`、`MONDAY`、`TUESDAY`、`WEDNESDAY`、`THURSDAY`、`FRIDAY`、`SATURDAY` 任一前缀的单词被忽略，例如 `sat`、`Friday`、`TUE`、`Thurs`。
- 否则，忽略大小写匹配 `JANUARY`、`FEBRUARY`、`MARCH`、`APRIL`、`MAY`、`JUNE`、`JULY`、`AUGUST`、`SEPTEMBER`、`OCTOBER`、`NOVEMBER`、`DECEMBER` 任一前缀的单词被识别为月份，转成 `0` 到 `11`。匹配按上面列出的月份顺序进行，例如 `aug`、`Sept`、`april`、`NOV` 都能识别；`Ma` 会被识别为 `MARCH` 而不是 `MAY`。
- 忽略大小写匹配 `GMT`、`UT`、`UTC` 的单词视为指向 UTC。
- 忽略大小写匹配 `EST`、`CST`、`MST`、`PST` 的单词分别表示北美比格林尼治以西五、六、七、八小时的时区；匹配 `EDT`、`CDT`、`MDT`、`PDT` 的单词分别表示相同位置在夏令时期间的时区。

**扫描结束后的换算**

整个字符串扫描完后，按两种方式之一换算成时间结果：如果识别到了时区或时区偏移，就把年、月、日、时、分、秒按 UTC 解释，再应用该时区偏移；否则把年、月、日、时、分、秒按本地时区解释。

该方法已废弃，官方建议改用 `DateFormat.parse(String)`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要解析为日期的字符串。</dd>
</dl>

## 返回值

返回 `long`，即字符串参数所表示的、自 1970 年 1 月 1 日 00:00:00 GMT 起的毫秒数。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 字符串无法解析，例如内容无法识别，或 `AM`/`PM` 出现时小时无效 | `IllegalArgumentException` |

## 示例

**标准格式、时区偏移与非法输入**

<!-- doctest java/util/Date/DateJob035.java#parse-basic -->
```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
long gmt = Date.parse("Sat, 12 Aug 1995 13:30:00 GMT");
System.out.println("Date.parse(\"Sat, 12 Aug 1995 13:30:00 GMT\") -> " + gmt);
// => Date.parse("Sat, 12 Aug 1995 13:30:00 GMT") -> 808234200000
System.out.println("与 Date.UTC(95, 7, 12, 13, 30, 0) 一致 -> " + (gmt == Date.UTC(95, 7, 12, 13, 30, 0)));
// => 与 Date.UTC(95, 7, 12, 13, 30, 0) 一致 -> true
long withOffset = Date.parse("Sat, 12 Aug 1995 13:30:00 GMT+0430");
System.out.println("带 GMT+0430 偏移 -> " + withOffset);
// => 带 GMT+0430 偏移 -> 808218000000
System.out.println("gmt - withOffset（毫秒） -> " + (gmt - withOffset));
// => gmt - withOffset（毫秒） -> 16200000
long localParsed = Date.parse("12 Aug 1995 13:30:00");
System.out.println("不写时区按本地（UTC）解释，与 GMT 一致 -> " + (localParsed == gmt));
// => 不写时区按本地（UTC）解释，与 GMT 一致 -> true
long parenthesized = Date.parse("Sat, 12 Aug 1995 13:30:00 GMT (comment ignored)");
System.out.println("括号内容被忽略 -> " + (parenthesized == gmt));
// => 括号内容被忽略 -> true
try {
    Date.parse("not a date");
} catch (IllegalArgumentException ex) {
    System.out.println("Date.parse(\"not a date\") -> " + ex.getClass().getName());
// => Date.parse("not a date") -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#parse}}

## 参见

- {{Jref java.util.Date#Date-String}}：按同样规则解析字符串的构造器
- {{Jref java.util.Date#UTC}}：按 UTC 解析字段的静态方法
- {{Jref java.util.Date#getTimezoneOffset}}：本地时区偏移
- [`Date`](../index.md)：这个类型的全部成员
