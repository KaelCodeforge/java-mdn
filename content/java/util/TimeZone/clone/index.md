---
title: clone()
compat: java.util.TimeZone#clone
---

# clone()

```java
public Object clone()
```

## 描述

`TimeZone` 的 **`clone`** 返回当前时区对象的一份副本：ID、原始偏移和夏令时规则都与原对象相同，但两者是相互独立的对象，修改副本不会影响原对象。

由于 `TimeZone` 可变（{{Jref java.util.TimeZone#setID}}、{{Jref java.util.TimeZone#setRawOffset}}），想安全地改一个共享的时区对象时应先调用它。

## 返回值

返回类型声明为 `Object`，实际是 `TimeZone` 的浅拷贝（使用时通常强转为 `TimeZone`）。副本与原对象内容一致，但引用不同。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#clone-basic -->
```java
TimeZone original = TimeZone.getTimeZone("GMT+08:00");
TimeZone copy = (TimeZone) original.clone();
copy.setID("Changed");
System.out.println("克隆后改 ID 只影响副本: " + copy.getID() + " / " + original.getID());
// => 克隆后改 ID 只影响副本: Changed / GMT+08:00
System.out.println("规则仍与原对象一致: " + copy.hasSameRules(original));
// => 规则仍与原对象一致: true
System.out.println("是不同的对象: " + (copy != original));
// => 是不同的对象: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#clone}}

## 参见

- {{Jref java.util.TimeZone#getDefault}} —— 每次调用返回的也是缓存默认时区的克隆
- {{Jref java.util.TimeZone#setID}} —— 修改 ID 前建议先克隆
- {{Jref java.util.TimeZone#hasSameRules}} —— 克隆后的两个对象规则相同
- [`TimeZone`](../index.md) —— 这个类型的全部成员
