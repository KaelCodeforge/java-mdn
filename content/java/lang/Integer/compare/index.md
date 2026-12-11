---
title: compare()
compat: java.lang.Integer#compare
---

# compare()

静态工具：数值比较两个 `int`，返回 `-1` / `0` / `1`。与 `x - y` 的差值不同，它**不溢出**——`MAX_VALUE` 和 `-1` 相减会回绕成正数，`compare` 不会。JDK 1.7 起。

```java
public static int compare(int x, int y)
```

## 参数

`x`、`y` —— 两个待比较的数。

## 返回值

`x < y` 为负数、相等为 `0`、`x > y` 为正数。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#compare -->
```java
System.out.println("compare(1, 2) = " + Integer.compare(1, 2));
// => compare(1, 2) = -1
System.out.println("compare(2, 2) = " + Integer.compare(2, 2));
// => compare(2, 2) = 0
System.out.println("compare(3, 2) = " + Integer.compare(3, 2));
// => compare(3, 2) = 1
System.out.println("MAX_VALUE 减 -1 会溢出，compare 不会：" + Integer.compare(Integer.MAX_VALUE, -1));
// => MAX_VALUE 减 -1 会溢出，compare 不会：1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#compare}}
