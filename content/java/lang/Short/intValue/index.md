---
title: intValue()
compat: java.lang.Short#intValue
---

# intValue()

```java
public int intValue()
```

## 描述

`Short` 的实例方法 **`intValue()`** 把当前对象的值经拓宽基本类型转换后作为 `int` 返回。

## 返回值

返回 `int`。`short` 的 16 位全部能放进 `int` 的 32 位里，所以转换是精确的：`-32768` 到 `32767` 的每个 `short` 值都得到数值相同的 `int`，不会溢出。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#intValue-basic -->
```java
System.out.println("min.intValue() = " + Short.valueOf(Short.MIN_VALUE).intValue());
// => min.intValue() = -32768
System.out.println("max.intValue() = " + Short.valueOf(Short.MAX_VALUE).intValue());
// => max.intValue() = 32767
System.out.println("intValue() 与自动拆箱一致: " + (Short.valueOf((short) -7).intValue() == -7));
// => intValue() 与自动拆箱一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#intValue}}

## 参见

- {{Jref java.lang.Short#longValue}} —— 拓宽为 `long`
- {{Jref java.lang.Short#toUnsignedInt}} —— 按无符号数转成 `int`
- [`Short`](../index.md) —— 这个类型的全部成员
