---
title: Date
compat: java.util.Date
---

# Date

**`Date`** 表示一个特定的**时间点**，精度为毫秒：内部只保存一个自 1970 年 1 月 1 日 00:00:00 GMT 起的毫秒数，其余的字段读取写法都是按本地时区从这个瞬间换算出来的。

## 描述

```java
public class Date implements java.io.Serializable, Cloneable, java.lang.Comparable<java.util.Date>
```

**核心职责**：一个 `Date` 实例代表时间线上的一个瞬间，用 `getTime()` 取出它的毫秒时间戳；用 `new Date(long)` 或 `setTime(long)` 直接设置这个时间戳。比较先后用 `compareTo`、`before`、`after`，判等用 `equals`（两边毫秒值相同才相等）。它同时实现了 `Serializable`、`Cloneable` 和 `Comparable<Date>`，因此可以直接序列化、克隆和排序。

**历史包袱与替代方案**：早期的 `Date` 还兼顾两项职责：把日期解释为年、月、日、时、分、秒字段值，以及对日期字符串做格式化与解析。可惜这些功能的 API 不利于国际化，现在这两项职责分别由 [`Calendar`](../Calendar/index.md) 负责日期与时间字段的换算、由 `java.text.DateFormat` 负责日期字符串的格式化与解析，`Date` 中与之对应的构造器和读取/设置方法都已废弃。编写新代码时，如果只需要表示时间点，可以用 `java.time.Instant`；需要日历运算用 `java.time.LocalDate`、`ZonedDateTime` 等不可变类型；维护旧代码时则注意 `Date` 本身**可变**，多个线程共享同一个实例时需要自行同步。

**UTC、GMT、UT 与闰秒**：尽管 `Date` 的设计意图是反映协调世界时（UTC），受 Java 虚拟机的宿主环境影响，它未必能精确做到。几乎所有现代操作系统都假定 1 天恒等于 24 × 60 × 60 = 86400 秒；但在 UTC 中，大约每一两年就会多出 1 秒，称为"闰秒"。闰秒总是作为一天的最后 1 秒加在 12 月 31 日或 6 月 30 日，例如 1995 年的最后一分钟因为加了闰秒而长达 61 秒。多数计算机时钟的精度不足以反映这种差别。

有些计算机标准以格林尼治平时（GMT）来定义，它等价于世界时（UT）：GMT 是这一标准的"民用"名称，UT 是同一标准的"科学"名称。UTC 与 UT 的区别在于 UTC 基于原子钟，而 UT 基于天文观测。由于地球自转并不均匀（会以复杂的方式变慢变快），UT 的流逝并不总是匀速；闰秒按需引入 UTC，以把 UTC 与做了某些修正的 UT1 的偏差控制在 0.9 秒以内。还存在其他时间日期系统，例如卫星全球定位系统（GPS）使用的时间尺度与 UTC 同步，但**不做**闰秒调整。更多资料可以查阅美国海军天文台及其"Systems of Time"说明：
<http://tycho.usno.navy.mil>、<http://tycho.usno.navy.mil/systime.html>。

**字段的表示约定**：在 `Date` 中所有接受或返回年、月、日、时、分、秒的方法里，都使用下面这套表示：

| 字段 | 表示约定 |
|---|---|
| 年 *y* | 整数 *y* − 1900 |
| 月 | 0 到 11，0 表示一月，1 表示二月，11 表示十二月 |
| 日（月内第几天） | 1 到 31 |
| 小时 | 0 到 23；午夜到凌晨 1 点是 0，正午到下午 1 点是 12 |
| 分钟 | 0 到 59 |
| 秒 | 0 到 61；60 和 61 只出现在闰秒，而且只在真正跟踪闰秒的 Java 实现里，按 ISO C 的日期时间约定处理 |

所有接受这些字段的方法都**不要求参数落在上述范围内**：例如把日期指定为 1 月 32 日会被解释为 2 月 1 日，月末的溢出会自动归一到下一个月。

**成员速览**

| 用途 | 成员 |
|---|---|
| 构造 | {{Jref java.util.Date#constructors}}、{{Jref java.util.Date#from}}、{{Jref java.util.Date#parse}} |
| 读取时间点 | {{Jref java.util.Date#getTime}}、{{Jref java.util.Date#toInstant}} |
| 比较 | {{Jref java.util.Date#equals}}、{{Jref java.util.Date#hashCode}}、{{Jref java.util.Date#compareTo}}、{{Jref java.util.Date#before}}、{{Jref java.util.Date#after}} |
| 修改 | {{Jref java.util.Date#setTime}}、{{Jref java.util.Date#clone}} |
| 废弃的字段读写 | {{Jref java.util.Date#getYear}}、{{Jref java.util.Date#getMonth}}、{{Jref java.util.Date#getDate}}、{{Jref java.util.Date#getDay}}、{{Jref java.util.Date#getHours}}、{{Jref java.util.Date#getMinutes}}、{{Jref java.util.Date#getSeconds}}、{{Jref java.util.Date#getTimezoneOffset}}、{{Jref java.util.Date#UTC}}、{{Jref java.util.Date#setDate}}、{{Jref java.util.Date#setHours}}、{{Jref java.util.Date#setMinutes}} |

**示例**

<!-- doctest java/util/Date/DateJob035.java#class-overview -->
```java
Date epoch = new Date(0L);
System.out.println("new Date(0L).getTime() -> " + epoch.getTime());
// => new Date(0L).getTime() -> 0
Date fromInstant = Date.from(Instant.ofEpochMilli(1_234_567_890_123L));
System.out.println("Date.from(Instant.ofEpochMilli(...)).getTime() -> " + fromInstant.getTime());
// => Date.from(Instant.ofEpochMilli(...)).getTime() -> 1234567890123
System.out.println("Date 精确到毫秒，负数时间戳也合法 -> " + new Date(-1L).getTime());
// => Date 精确到毫秒，负数时间戳也合法 -> -1
```
<!-- /doctest -->

{{Members java.util.Date}}

## 版本兼容性

{{Compat java.util.Date}}

{{MemberCompat java.util.Date}}

## 参见

- [`Calendar`](../Calendar/index.md)：日期字段换算的推荐替代者
- {{Jref java.lang.System#currentTimeMillis}}：与 `new Date()` 对应的当前时间毫秒数
- {{Jref java.util.Date#from}}：在 `Date` 与 `java.time.Instant` 之间转换
- [`java.util`](../index.md)：本包全部类型
