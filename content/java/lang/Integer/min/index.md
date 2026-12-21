---
title: min()
compat: java.lang.Integer#min
---

# min()

```java
public static int min(int value, int other)
```

## 描述

静态工具：返回两者中较小的。语义与 `Math.min(int, int)` 一致。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>两个待比较的数之一。</dd>
<dt><code>other</code></dt>
<dd>两个待比较的数中的另一个。</dd>
</dl>

## 返回值

两者中较小的 `int`；相等时返回第一个参数 `value`。

## 示例

<!-- doctest java/lang/Integer/IntegerArith.java#min -->
```java
System.out.println("min(-5, 5) = " + Integer.min(-5, 5));
// => min(-5, 5) = -5
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#min}}
