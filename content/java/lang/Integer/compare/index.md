---
title: compare()
compat: java.lang.Integer#compare
---

# compare()

```java
public static int compare(int value, int other)
```

## 描述

静态工具：数值比较两个 `int`，返回 `-1` / `0` / `1`。直接做减法会溢出，它**不溢出**——`MAX_VALUE` 和 `-1` 相减会回绕成正数，`compare` 不会。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>两个待比较的数之一。</dd>
<dt><code>other</code></dt>
<dd>两个待比较的数中的另一个。</dd>
</dl>

## 返回值

`value < other` 为负数、相等为 `0`、`value > other` 为正数。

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
