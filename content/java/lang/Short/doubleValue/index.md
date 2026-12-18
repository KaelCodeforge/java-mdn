---
title: doubleValue()
compat: java.lang.Short#doubleValue
---

# doubleValue()

```java
public double doubleValue()
```

## 描述

`Short` 的实例方法 **`doubleValue()`** 把当前对象的值经拓宽基本类型转换后作为 `double` 返回。

## 返回值

返回 `double`。转换是精确的，`-32768` 到 `32767` 的每个 `short` 值都得到数值相同的 `double`，不会丢失精度。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#doubleValue-basic -->
```java
Short d = Short.valueOf((short) 12345);
System.out.println("12345 的 doubleValue() = " + d.doubleValue());
// => 12345 的 doubleValue() = 12345.0
System.out.println("MIN_VALUE 的 doubleValue() = " + Short.valueOf(Short.MIN_VALUE).doubleValue());
// => MIN_VALUE 的 doubleValue() = -32768.0
System.out.println("精确往返: " + ((short) d.doubleValue() == 12345));
// => 精确往返: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#doubleValue}}

## 参见

- {{Jref java.lang.Short#floatValue}} —— 拓宽为 `float`
- {{Jref java.lang.Short#longValue}} —— 拓宽为 `long`
- [`Short`](../index.md) —— 这个类型的全部成员
