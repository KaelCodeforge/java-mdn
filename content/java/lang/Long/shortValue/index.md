---
title: shortValue()
compat: java.lang.Long#shortValue
---

# shortValue()

```java
public short shortValue()
```

## 描述

把当前 `Long` 对象的值做窄化基本类型转换后作为 `short` 返回：只保留低 16 位，并按 `short` 的补码解释。它是 `Number` 抽象方法在 `Long` 里的实现。

## 返回值

返回 `short`。转换不检查范围、不抛异常，超出 `short` 范围的部分直接截掉（相当于 `(short) value`）：`32768L` 变成 `-32768`，`70000L` 变成 `4464`。要转成其他宽度见 `byteValue`、`intValue`、`longValue` 等同类方法。

## 示例

<!-- doctest java/lang/Long/LongExtrasMath.java#short-value -->
```java
System.out.println("Long.valueOf(70000).shortValue() = " + Long.valueOf(70000L).shortValue());
// => Long.valueOf(70000).shortValue() = 4464
System.out.println("Long.valueOf(32768).shortValue() = " + Long.valueOf(32768L).shortValue());
// => Long.valueOf(32768).shortValue() = -32768
System.out.println("Long.valueOf(-1).shortValue() = " + Long.valueOf(-1L).shortValue());
// => Long.valueOf(-1).shortValue() = -1
System.out.println("Long.valueOf(0x123456789ABCDEFL).shortValue() = " + Long.valueOf(0x123456789ABCDEFL).shortValue());
// => Long.valueOf(0x123456789ABCDEFL).shortValue() = -12817
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#shortValue}}

## 参见

- {{Jref java.lang.Long#intValue}}：窄化成 `int`
- {{Jref java.lang.Long#byteValue}}：窄化成 `byte`
- {{Jref java.lang.Long#longValue}}：取出原始的 `long`
- [`Long`](../index.md) —— 这个类型的全部成员
