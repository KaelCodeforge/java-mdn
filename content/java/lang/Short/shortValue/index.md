---
title: shortValue()
compat: java.lang.Short#shortValue
---

# shortValue()

```java
public short shortValue()
```

## 描述

`Short` 的实例方法 **`shortValue()`** 返回当前对象保存的原始 `short` 值，是自动拆箱的底层方法。

## 返回值

返回 `short`，与对象包装的值完全相同，不做任何转换或截断。自动拆箱（把 `Short` 赋给 `short`）调用的就是它。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#shortValue-basic -->
```java
Short s = Short.valueOf((short) -12345);
System.out.println("shortValue() = " + s.shortValue());
// => shortValue() = -12345
System.out.println("shortValue() == -12345: " + (s.shortValue() == -12345));
// => shortValue() == -12345: true
System.out.println("shortValue() == s（自动拆箱）: " + (s.shortValue() == s));
// => shortValue() == s（自动拆箱）: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#shortValue}}

## 参见

- {{Jref java.lang.Short#intValue}} —— 拓宽为 `int`
- {{Jref java.lang.Short#byteValue}} —— 窄化为 `byte`
- [`Short`](../index.md) —— 这个类型的全部成员
