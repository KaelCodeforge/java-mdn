---
title: max()
compat: java.lang.Integer#max
---

# max()

```java
public static int max(int value, int other)
```

## 描述

静态工具：返回两者中较大的。语义与 `Math.max(int, int)` 完全一致，为了配合函数式 API（`Integer::max` 直接当 `BinaryOperator` 用）而提供。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>两个待比较的数之一。</dd>
<dt><code>other</code></dt>
<dd>两个待比较的数中的另一个。</dd>
</dl>

## 返回值

两者中较大的 `int`；相等时返回第一个参数 `value`。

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
