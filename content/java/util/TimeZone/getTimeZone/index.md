---
title: getTimeZone()
compat: java.util.TimeZone#getTimeZone
---

# getTimeZone()

```java
public static TimeZone getTimeZone(String date)
public static TimeZone getTimeZone(java.time.ZoneId zoneId)
```

## 描述

`TimeZone` 的 **`getTimeZone`** 是静态工厂方法，按 ID 或 `ZoneId` 获取对应的 `TimeZone` 对象。

`String` 重载可以接收：

- 完整时区 ID，如 `"America/Los_Angeles"`、`"Asia/Shanghai"`；
- 自定义 GMT 偏移 ID，如 `"GMT-8"`、`"GMT+10"`、`"GMT+0010"`、`"GMT-8:00"`（小时 0 到 23，分钟 00 到 59，创建时归一化为 `GMT-08:00` 这类格式）；
- 为了兼容旧代码保留的三个字母缩写，如 `"PST"`，但同一缩写可能对应多个时区，**不推荐使用**。

如果传入的字符串不符合语法或无法识别，方法不会抛异常，而是返回 GMT 时区。

`ZoneId` 重载从 `zoneId.getId()` 取 ID 再委托给 `String` 重载；以 `+` 或 `-` 开头的偏移量 ID 会补上 `GMT` 前缀，纯 `"Z"` 会转换为 `"UTC"`。返回对象是从时区数据库构造出来的实例，修改前建议先克隆。

## 参数

<dl class="api-list">
<dt><code>date</code></dt>
<dd>时区 ID 字符串（参数名是历史遗留，语义是 ID 而非日期）：完整名称如 <code>America/Los_Angeles</code>、自定义偏移如 <code>GMT-8:00</code>，或旧式三字母缩写。无法识别时返回 GMT。</dd>
<dt><code>zoneId</code></dt>
<dd>要从其中取得时区 ID 的 <code>ZoneId</code>。为 <code>null</code> 时抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回 `TimeZone`，即对应的时区对象。无法识别的 ID 返回 GMT 时区。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `zoneId` 为 `null` | `NullPointerException` |

## 示例

**按字符串 ID 获取**

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getTimeZone-string -->
```java
System.out.println("内置 ID: " + TimeZone.getTimeZone("America/Los_Angeles").getID());
// => 内置 ID: America/Los_Angeles
System.out.println("自定义 GMT-8: " + TimeZone.getTimeZone("GMT-8").getID());
// => 自定义 GMT-8: GMT-08:00
System.out.println("自定义 GMT+0010: " + TimeZone.getTimeZone("GMT+0010").getID());
// => 自定义 GMT+0010: GMT+00:10
System.out.println("不认识的 ID 退回 GMT: " + TimeZone.getTimeZone("Not/A_Zone").getID());
// => 不认识的 ID 退回 GMT: GMT
System.out.println("空串也退回 GMT: " + TimeZone.getTimeZone("").getID());
// => 空串也退回 GMT: GMT
```
<!-- /doctest -->

**按 ZoneId 获取**

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getTimeZone-zoneid -->
```java
System.out.println("Europe/Paris: " + TimeZone.getTimeZone(ZoneId.of("Europe/Paris")).getID());
// => Europe/Paris: Europe/Paris
System.out.println("偏移量 ZoneId +08:00: " + TimeZone.getTimeZone(ZoneId.of("+08:00")).getID());
// => 偏移量 ZoneId +08:00: GMT+08:00
System.out.println("ZoneId Z: " + TimeZone.getTimeZone(ZoneId.of("Z")).getID());
// => ZoneId Z: UTC
try {
    TimeZone.getTimeZone((ZoneId) null);
} catch (NullPointerException e) {
    System.out.println("zoneId 为 null 抛: " + e.getClass().getSimpleName());
// => zoneId 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#getTimeZone-String, java.util.TimeZone#getTimeZone-ZoneId}}

## 参见

- {{Jref java.util.TimeZone#getAvailableIDs}} —— 列出所有可用 ID
- {{Jref java.util.TimeZone#toZoneId}} —— `TimeZone` 转 `java.time.ZoneId`
- {{Jref java.util.TimeZone#getDefault}} —— 获取 JVM 默认时区
- [`TimeZone`](../index.md) —— 这个类型的全部成员
