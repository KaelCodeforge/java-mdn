---
title: bitCount()
compat: java.lang.Integer#bitCount
---

# bitCount()

静态工具：数一个 `int` 二进制补码表示里**有多少个 1**。JDK 1.5 起，内部是位运算巧妙实现（不是逐位循环）。`HashMap` 的 `hash` 扰动、`Arrays.binarySearch` 的分支都受它影响。

```java
public static int bitCount(int i)
```

## 参数

`i` —— 待计数的数。

## 返回值

1 的个数。负数按补码全 32 位计数，`-1` 全是 1，得 32。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#bit-count -->
```java
System.out.println("bitCount(0xFF) = " + Integer.bitCount(0xFF));
// => bitCount(0xFF) = 8
System.out.println("bitCount(-1) = " + Integer.bitCount(-1));
// => bitCount(-1) = 32
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#bitCount}}
