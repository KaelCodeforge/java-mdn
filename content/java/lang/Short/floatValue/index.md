---
title: floatValue()
compat: java.lang.Short#floatValue
---

# floatValue()

```java
public float floatValue()
```

## 描述

`Short` 的实例方法 **`floatValue()`** 把当前对象的值经拓宽基本类型转换后作为 `float` 返回。

## 返回值

返回 `float`。`float` 有 24 位有效精度，足以精确表示全部 16 位 `short` 取值，所以转换不丢精度，也不会得到无穷或 `NaN`。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#floatValue-basic -->
```java
Short f1 = Short.valueOf((short) 12345);
Short f2 = Short.valueOf((short) -32768);
System.out.println("12345 的 floatValue() = " + f1.floatValue());
// => 12345 的 floatValue() = 12345.0
System.out.println("-32768 的 floatValue() = " + f2.floatValue());
// => -32768 的 floatValue() = -32768.0
System.out.println("精确往返: " + ((short) f1.floatValue() == 12345));
// => 精确往返: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#floatValue}}

## 参见

- {{Jref java.lang.Short#doubleValue}} —— 拓宽为 `double`
- {{Jref java.lang.Short#intValue}} —— 拓宽为 `int`
- [`Short`](../index.md) —— 这个类型的全部成员
