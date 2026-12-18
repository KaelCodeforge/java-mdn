---
title: MAX_VALUE
compat: java.lang.Integer#MAX_VALUE
---

# MAX_VALUE

```java
public static final int MAX_VALUE
```

## 描述

`int` 能表示的最大值 `2147483647`（2³¹ − 1）。补码表示下「最大值 + 1」回绕成最小值，没有异常。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#field-max -->
```java
System.out.println("MAX_VALUE = " + Integer.MAX_VALUE);
// => MAX_VALUE = 2147483647
System.out.println("再加 1 就回绕成：" + (Integer.MAX_VALUE + 1));
// => 再加 1 就回绕成：-2147483648
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#MAX_VALUE}}
