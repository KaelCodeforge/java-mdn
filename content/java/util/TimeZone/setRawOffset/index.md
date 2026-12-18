---
title: setRawOffset()
compat: java.util.TimeZone#setRawOffset
---

# setRawOffset()

```java
public abstract void setRawOffset(int offsetMillis)
```

## 描述

`TimeZone` 的 **`setRawOffset`** 设置该时区相对 GMT 的基础偏移量（标准时间偏移），是加到 UTC 上得到本地时间所需的值。

它是抽象方法，由子类实现。如果底层实现支持历史 GMT 偏移变化，设置的偏移会被当作最新的 GMT 偏移，并用它与已知最新值的差去调整所有历史偏移。同样，因为 `TimeZone` 可变，修改前建议先 {{Jref java.util.TimeZone#clone}}。

## 参数

<dl class="api-list">
<dt><code>offsetMillis</code></dt>
<dd>新的基础时区偏移量，单位毫秒。正数表示在 UTC 之前（向东），例如东八区为 <code>28800000</code>；负数表示在 UTC 之后。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#setRawOffset-basic -->
```java
TimeZone rawZone = (TimeZone) TimeZone.getTimeZone("UTC").clone();
rawZone.setRawOffset(3600000);
System.out.println("设置后的原始偏移: " + rawZone.getRawOffset());
// => 设置后的原始偏移: 3600000
System.out.println("ID 不变: " + rawZone.getID());
// => ID 不变: UTC
rawZone.setRawOffset(-18000000);
System.out.println("负数偏移: " + rawZone.getRawOffset());
// => 负数偏移: -18000000
System.out.println("原来的 UTC 没有被改动: " + TimeZone.getTimeZone("UTC").getRawOffset());
// => 原来的 UTC 没有被改动: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#setRawOffset}}

## 参见

- {{Jref java.util.TimeZone#getRawOffset}} —— 读取基础偏移量
- {{Jref java.util.TimeZone#clone}} —— 修改前先克隆
- {{Jref java.util.TimeZone#setID}} —— 只改 ID 不改偏移
- [`TimeZone`](../index.md) —— 这个类型的全部成员
