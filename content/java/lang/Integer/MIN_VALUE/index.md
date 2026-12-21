---
title: MIN_VALUE
compat: java.lang.Integer#MIN_VALUE
---

# MIN_VALUE

```java
public static final int MIN_VALUE
```

## 描述

`int` 能表示的最小值 `-2147483648`（−2³¹）。注意 `Math.abs(MIN_VALUE)` 仍是负数——补码里没有对应它的正数。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#field-min -->
```java
System.out.println("MIN_VALUE = " + Integer.MIN_VALUE);
// => MIN_VALUE = -2147483648
System.out.println("取绝对值还是它自己（没有对应的正数）：" + (Math.abs(Integer.MIN_VALUE) == Integer.MIN_VALUE));
// => 取绝对值还是它自己（没有对应的正数）：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#MIN_VALUE}}
