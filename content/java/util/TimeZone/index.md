---
title: TimeZone
compat: java.util.TimeZone
---

# TimeZone

**`TimeZone`** 表示一个时区：它同时给出与 UTC 的固定偏移量，以及该时区是否实行夏令时、何时切换的规则。

## 描述

拿到一个 `TimeZone` 最常用的方式有两种：

1. 用 {{Jref java.util.TimeZone#getDefault}} 取 JVM 的默认时区（通常跟随运行机器的系统时区）；
2. 用 {{Jref java.util.TimeZone#getTimeZone}} 按 ID 取指定时区，例如 `TimeZone.getTimeZone("America/Los_Angeles")`。

```java
public abstract class TimeZone implements java.io.Serializable, Cloneable
```

它是抽象类，不能直接 `new`。常见的内置实现是 `SimpleTimeZone` 以及 JDK 内部的规则实现；需要自定义规则时可以继承它并实现 `getOffset(int, int, int, int, int, int)`、`getRawOffset()`、`setRawOffset(int)`、`useDaylightTime()` 和 `inDaylightTime(Date)` 这几个抽象方法。

**时区 ID 的三种写法**

| 写法 | 例子 | 说明 |
|---|---|---|
| 全名 | `America/Los_Angeles`、`Asia/Shanghai` | 最推荐，含义明确，可用 {{Jref java.util.TimeZone#getAvailableIDs}} 枚举 |
| 自定义 GMT 偏移 | `GMT+10`、`GMT+0010`、`GMT-8:00` | 只有固定偏移、没有夏令时；小时 0 到 23，分钟 00 到 59 |
| 三个字母缩写 | `PST`、`CTT`、`CST` | 为兼容旧代码保留，**已弃用**：同一缩写常对应多个时区 |

自定义 ID 在创建时会被归一化：`getTimeZone("GMT-8").getID()` 得到 `GMT-08:00`。格式不合法或 ID 无法识别时，`getTimeZone` 不会抛异常，而是退回为 `GMT`。

**容易踩的坑**

- `CST` 既可能是美国中部标准时间，也可能是中国标准时间，平台只能选其中一个，所以不要依赖缩写，请用全名。
- `TimeZone` 对象是**可变的**：{{Jref java.util.TimeZone#setID}} 和 {{Jref java.util.TimeZone#setRawOffset}} 会改动对象自身。想安全地修改，先 {{Jref java.util.TimeZone#clone}} 一份再改。
- {{Jref java.util.TimeZone#getDefault}} 返回的是缓存默认时区的**克隆**，改它不会影响 JVM 的默认时区；要真正改默认时区请用 {{Jref java.util.TimeZone#setDefault}}。
- {{Jref java.util.TimeZone#getRawOffset}} 是不含夏令时的"原始偏移"，而 {{Jref java.util.TimeZone#getOffset-long}} / {{Jref java.util.TimeZone#getOffset-int-int-int-int-int-int}} 是某一时刻实际生效的偏移（夏令时期间会多出 {{Jref java.util.TimeZone#getDSTSavings}}）。
- 新旧时间 API 之间可以互转：{{Jref java.util.TimeZone#toZoneId}} 把 `TimeZone` 变成 `java.time.ZoneId`，{{Jref java.util.TimeZone#getTimeZone-ZoneId}} 反向转换。

**常用成员一览**

| 场景 | 成员 |
|---|---|
| 获取时区 | {{Jref java.util.TimeZone#getDefault}}、{{Jref java.util.TimeZone#getTimeZone}}、{{Jref java.util.TimeZone#getAvailableIDs}} |
| 读 ID 与偏移 | {{Jref java.util.TimeZone#getID}}、{{Jref java.util.TimeZone#getRawOffset}}、{{Jref java.util.TimeZone#getOffset}} |
| 夏令时 | {{Jref java.util.TimeZone#useDaylightTime}}、{{Jref java.util.TimeZone#inDaylightTime}}、{{Jref java.util.TimeZone#observesDaylightTime}}、{{Jref java.util.TimeZone#getDSTSavings}} |
| 展示名称 | {{Jref java.util.TimeZone#getDisplayName}}、{{Jref java.util.TimeZone#LONG}}、{{Jref java.util.TimeZone#SHORT}} |
| 修改与复制 | {{Jref java.util.TimeZone#setID}}、{{Jref java.util.TimeZone#setRawOffset}}、{{Jref java.util.TimeZone#setDefault}}、{{Jref java.util.TimeZone#clone}} |
| 比较与互转 | {{Jref java.util.TimeZone#hasSameRules}}、{{Jref java.util.TimeZone#toZoneId}} |

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#TimeZone-overview -->
```java
TimeZone sh = TimeZone.getTimeZone("Asia/Shanghai");
System.out.println("ID: " + sh.getID());
// => ID: Asia/Shanghai
System.out.println("原始偏移（小时）: " + sh.getRawOffset() / 3600000);
// => 原始偏移（小时）: 8
TimeZone custom = TimeZone.getTimeZone("GMT-8");
System.out.println("自定义 ID 归一化: " + custom.getID());
// => 自定义 ID 归一化: GMT-08:00
System.out.println("未知 ID 退化为 GMT: " + TimeZone.getTimeZone("Mars/Olympus").getID());
// => 未知 ID 退化为 GMT: GMT
```
<!-- /doctest -->

{{Members java.util.TimeZone}}

## 版本兼容性

{{Compat java.util.TimeZone}}

{{MemberCompat java.util.TimeZone}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [Calendar](../Calendar/index.md) —— 结合 `TimeZone` 做日期时间计算与格式化
- [GregorianCalendar](../GregorianCalendar/index.md) —— `Calendar` 的常用具体子类
- [SimpleTimeZone](../SimpleTimeZone/index.md) —— 简单的固定规则 `TimeZone` 实现
- `java.time.ZoneId` —— 时间 API 中对应的时区标识，可通过 `toZoneId()` / `getTimeZone(ZoneId)` 互转
