---
title: numberOfLeadingZeros()
compat: java.lang.Integer#numberOfLeadingZeros
---

# numberOfLeadingZeros()

```java
public static int numberOfLeadingZeros(int value)
```

## 描述

静态位工具：数**最高位 1 前面**有几个 0（`1` 得 31）。`HashMap` 用它把哈希值折算成桶下标，`32 - numberOfLeadingZeros(x - 1)` 就是「向上取整到 2 的幂」的经典写法。`0` 得 32。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>待计数的 <code>int</code>；为 <code>0</code> 时返回 <code>32</code>。</dd>
</dl>

## 返回值

最高位 1 前面 0 的个数（`1` 得 31）；参数为 `0` 时返回 `32`。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#leading-zeros -->
```java
System.out.println("numberOfLeadingZeros(1) = " + Integer.numberOfLeadingZeros(1));
// => numberOfLeadingZeros(1) = 31
System.out.println("numberOfLeadingZeros(0) = " + Integer.numberOfLeadingZeros(0));
// => numberOfLeadingZeros(0) = 32
```
<!-- /doctest -->

**参见**：[numberOfTrailingZeros()](../numberOfTrailingZeros/) —— 数最低位 1 后面的 0

## 版本兼容性

{{Compat java.lang.Integer#numberOfLeadingZeros}}
