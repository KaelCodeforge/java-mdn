---
title: intValue()
compat: java.lang.Long#intValue
---

# intValue()

```java
public int intValue()
```

## 描述

返回这个 `Long` 的值经过**窄化基本类型转换**后的 `int`：只保留低 32 位，高 32 位丢弃，可能改变符号。

## 返回值

返回 `int`，等于 `(int) longValue()`。数值在 `int` 范围内（`-2147483648 ~ 2147483647`）时原样返回；超出范围时取低 32 位，例如 `0x1_0000_0005L` 得到 `5`，`0x8000_0000L` 得到 `-2147483648`。转换不抛异常。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#intValue-basic -->
```java
System.out.println("123L -> int: " + Long.valueOf(123L).intValue());
// => 123L -> int: 123
System.out.println("0x1_0000_0005L -> int: " + Long.valueOf(0x1_0000_0005L).intValue());
// => 0x1_0000_0005L -> int: 5
System.out.println("0x8000_0000L -> int: " + Long.valueOf(0x8000_0000L).intValue());
// => 0x8000_0000L -> int: -2147483648
System.out.println("和直接强转一致: " + (Long.valueOf(0x1_0000_0005L).intValue() == (int) 0x1_0000_0005L));
// => 和直接强转一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#intValue}}

## 参见

- {{Jref java.lang.Long#longValue}}：取原始 `long` 值
- {{Jref java.lang.Long#byteValue}}：窄化为 `byte`
- {{Jref java.lang.Long#shortValue}}：窄化为 `short`
- [`Long`](../index.md)：这个类型的全部成员
