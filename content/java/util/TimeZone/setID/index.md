---
title: setID()
compat: java.util.TimeZone#setID
---

# setID()

```java
public void setID(String zoneId)
```

## 描述

`TimeZone` 的 **`setID`** 设置当前时区对象的 ID。它只改 ID 字符串，不会改动偏移量、夏令时规则等其他任何数据。

因为 `TimeZone` 可能是共享或缓存的，修改前通常先用 {{Jref java.util.TimeZone#clone}} 复制一份。另外，实现会在 ID 为 `null` 时抛 `NullPointerException`（javadoc 未声明该异常，但源码行为如此）。

## 参数

<dl class="api-list">
<dt><code>zoneId</code></dt>
<dd>新的时区 ID。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#setID-basic -->
```java
TimeZone mutable = (TimeZone) TimeZone.getTimeZone("Asia/Shanghai").clone();
int rawBefore = mutable.getRawOffset();
mutable.setID("Renamed/Zone");
System.out.println("新 ID: " + mutable.getID());
// => 新 ID: Renamed/Zone
System.out.println("原始偏移没有改变: " + (mutable.getRawOffset() == rawBefore));
// => 原始偏移没有改变: true
try {
    mutable.setID(null);
} catch (NullPointerException e) {
    System.out.println("ID 为 null 抛: " + e.getClass().getSimpleName());
// => ID 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#setID}}

## 参见

- {{Jref java.util.TimeZone#getID}} —— 读取时区 ID
- {{Jref java.util.TimeZone#clone}} —— 修改前先克隆，避免影响共享对象
- {{Jref java.util.TimeZone#setRawOffset}} —— 修改偏移量
- [`TimeZone`](../index.md) —— 这个类型的全部成员
