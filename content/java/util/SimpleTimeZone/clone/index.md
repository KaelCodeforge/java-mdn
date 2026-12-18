---
title: clone()
compat: java.util.SimpleTimeZone#clone
---

# clone()

```java
public Object clone()
```

## 描述

`SimpleTimeZone` 的 **`clone`** 返回当前实例的一份副本：内容和规则完全相同，但修改副本不会影响原对象。

由于 `SimpleTimeZone` 保存的都是基本类型字段和一个不可变的 ID 字符串，克隆得到的对象与原对象互相独立；副本的 `equals` 为 `true`，但二者不是同一个引用。

## 返回值

返回一个新的 `SimpleTimeZone` 实例（静态类型为 `Object`），其原始偏移、时区 ID 和夏令时规则都与原对象相同。返回的是**新对象**，不是原对象本身，因此对副本调用 `setRawOffset`、`setStartRule` 等方法不会影响原对象。

## 示例

<!-- doctest java/util/SimpleTimeZone/SimpleTimeZoneJob053.java#clone-copy -->
```java
SimpleTimeZone original = new SimpleTimeZone(3600000, "Test/Clone",
    Calendar.MARCH, 1, -Calendar.SUNDAY, 2 * HOUR,
    Calendar.OCTOBER, -1, Calendar.SUNDAY, 2 * HOUR, HOUR);
SimpleTimeZone copy = (SimpleTimeZone) original.clone();
System.out.println("equals 相等 = " + copy.equals(original));
// => equals 相等 = true
System.out.println("不是同一对象 = " + (copy != original));
// => 不是同一对象 = true
copy.setRawOffset(original.getRawOffset() + HOUR);
System.out.println("改副本后 原对象 rawOffset=" + original.getRawOffset()
    + ", 副本 rawOffset=" + copy.getRawOffset());
// => 改副本后 原对象 rawOffset=3600000, 副本 rawOffset=7200000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SimpleTimeZone#clone}}

## 参见

- {{Jref java.util.SimpleTimeZone#equals}} —— 比较两个时区对象的 ID 与规则是否相同
- {{Jref java.util.SimpleTimeZone#hasSameRules}} —— 只比较规则和偏移，不看 ID
- [`SimpleTimeZone`](../index.md) —— 这个类型的全部成员
