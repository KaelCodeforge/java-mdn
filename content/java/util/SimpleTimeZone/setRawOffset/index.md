---
title: setRawOffset()
compat: java.util.SimpleTimeZone#setRawOffset
---

# setRawOffset()

```java
public void setRawOffset(int offsetMillis)
```

## 描述

`SimpleTimeZone` 的 **`setRawOffset`** 设置相对 GMT 的基础偏移量，即加到 UTC 上得到当地时间所需的基础毫秒数（不含夏令时）。

设置后，{{Jref java.util.SimpleTimeZone#getRawOffset}} 和 {{Jref java.util.SimpleTimeZone#getOffset}} 都会反映新的偏移；夏令时规则本身不变。

## 参数

<dl class="api-list">
<dt><code>offsetMillis</code></dt>
<dd>新的基础 GMT 偏移量，单位为毫秒。正值表示位于 UTC 以东。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#setRawOffset-change -->
```java
SimpleTimeZone raw = new SimpleTimeZone(0, "Test/SetRaw");
System.out.println("修改前 rawOffset=" + raw.getRawOffset()
    + ", getOffset=" + raw.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 修改前 rawOffset=0, getOffset=0
raw.setRawOffset(8 * HOUR);
System.out.println("修改后 rawOffset=" + raw.getRawOffset()
    + ", getOffset=" + raw.getOffset(utc(2023, Calendar.JUNE, 15, 12).getTime()));
// => 修改后 rawOffset=28800000, getOffset=28800000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#setRawOffset}}

## 参见

- {{Jref java.util.SimpleTimeZone#getRawOffset}} —— 读取基础偏移量
- {{Jref java.util.SimpleTimeZone#getOffset}} —— 某时刻包含夏令时的总偏移
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
