---
title: longValue()
compat: java.lang.Short#longValue
---

# longValue()

```java
public long longValue()
```

## 描述

`Short` 的实例方法 **`longValue()`** 把当前对象的值经拓宽基本类型转换后作为 `long` 返回。

## 返回值

返回 `long`。转换是精确的，符号保持不变：`-32768` 到 `32767` 的每个 `short` 值都得到数值相同的 `long`。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#longValue-basic -->
```java
Short l = Short.valueOf((short) -32768);
System.out.println("longValue() = " + l.longValue());
// => longValue() = -32768
System.out.println("MAX_VALUE 的 longValue() = " + Short.valueOf(Short.MAX_VALUE).longValue());
// => MAX_VALUE 的 longValue() = 32767
System.out.println("longValue() 的类型: " + ((Object) l.longValue()).getClass().getSimpleName());
// => longValue() 的类型: Long
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#longValue}}

## 参见

- {{Jref java.lang.Short#intValue}} —— 拓宽为 `int`
- {{Jref java.lang.Short#toUnsignedLong}} —— 按无符号数转成 `long`
- [`Short`](../index.md) —— 这个类型的全部成员
