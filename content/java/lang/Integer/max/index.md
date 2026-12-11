---
title: max()
compat: java.lang.Integer#max
---

# max()

静态工具：返回两者中较大的。语义与 `Math.max(int, int)` 完全一致，为了配合 Java 8 的函数式 API（`Integer::max` 直接当 `BinaryOperator` 用）而加入。JDK 1.8 起。

```java
public static int max(int a, int b)
```

## 返回值

两者中较大的 `int`；相等时返回第一个参数 `a`。

## 示例

<!-- doctest java/lang/Integer/IntegerArith.java#max -->
```java
System.out.println("max(-5, 5) = " + Integer.max(-5, 5));
// => max(-5, 5) = 5
```
<!-- /doctest -->

**参见**：[min()](../min/) / [sum()](../sum/) —— 同批加入的同族方法

## 版本兼容性

{{Compat java.lang.Integer#max}}
