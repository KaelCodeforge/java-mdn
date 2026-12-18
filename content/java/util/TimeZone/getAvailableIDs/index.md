---
title: getAvailableIDs()
compat: java.util.TimeZone#getAvailableIDs
---

# getAvailableIDs()

```java
public static String[] getAvailableIDs()
public static String[] getAvailableIDs(int rawOffset)
```

## 描述

`TimeZone` 的 **`getAvailableIDs`** 是静态方法，用来列出系统支持的全部时区 ID；带 `rawOffset` 参数的重载只返回原始偏移等于给定值的那些时区 ID。

无参重载返回所有已知时区 ID（如 `"Asia/Shanghai"`、`"America/Los_Angeles"`、`"UTC"`）；带参数的重载按原始偏移筛选，例如偏移相同但夏令时规则不同的 `"America/Phoenix"` 和 `"America/Denver"` 会同时出现在同一偏移的结果里。

## 参数

<dl class="api-list">
<dt><code>rawOffset</code></dt>
<dd>目标时区的 GMT 原始偏移，单位毫秒。只有原始偏移恰好等于该值的时区 ID 才会被返回。无参重载没有这个参数。</dd>
</dl>

## 返回值

返回 `String[]`。无参重载是全部可用时区 ID 的数组；带 `rawOffset` 的重载是原始偏移等于 `rawOffset` 的时区 ID 数组。每次调用都会返回一个新数组，内容取决于运行环境的时区数据库。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getAvailableIDs-all -->
```java
String[] all = TimeZone.getAvailableIDs();
System.out.println("数量超过 100 个: " + (all.length > 100));
// => 数量超过 100 个: true
System.out.println("包含 UTC: " + Arrays.asList(all).contains("UTC"));
// => 包含 UTC: true
System.out.println("包含 Asia/Shanghai: " + Arrays.asList(all).contains("Asia/Shanghai"));
// => 包含 Asia/Shanghai: true
```
<!-- /doctest -->

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#getAvailableIDs-by-offset -->
```java
String[] plus8 = TimeZone.getAvailableIDs(8 * 3600000);
System.out.println("东八区 ID 数量大于 0: " + (plus8.length > 0));
// => 东八区 ID 数量大于 0: true
System.out.println("包含 Asia/Shanghai: " + Arrays.asList(plus8).contains("Asia/Shanghai"));
// => 包含 Asia/Shanghai: true
boolean allMatch = true;
for (String id : plus8) {
    if (TimeZone.getTimeZone(id).getRawOffset() != 8 * 3600000) {
        allMatch = false;
        break;
    }
}
System.out.println("返回的 ID 原始偏移都等于 8 小时: " + allMatch);
// => 返回的 ID 原始偏移都等于 8 小时: true
String[] none = TimeZone.getAvailableIDs(0);
System.out.println("偏移为 0 的 ID 包含 UTC: " + Arrays.asList(none).contains("UTC"));
// => 偏移为 0 的 ID 包含 UTC: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#getAvailableIDs, java.util.TimeZone#getAvailableIDs-int}}

## 参见

- {{Jref java.util.TimeZone#getTimeZone}} —— 用这里列出的 ID 获取对应的 `TimeZone`
- {{Jref java.util.TimeZone#getRawOffset}} —— `rawOffset` 筛选依据的正是它
- {{Jref java.util.TimeZone#getID}} —— 取单个时区对象的 ID
- [`TimeZone`](../index.md) —— 这个类型的全部成员
