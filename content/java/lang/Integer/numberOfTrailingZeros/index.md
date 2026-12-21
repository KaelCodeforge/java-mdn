---
title: numberOfTrailingZeros()
compat: java.lang.Integer#numberOfTrailingZeros
---

# numberOfTrailingZeros()

```java
public static int numberOfTrailingZeros(int value)
```

## 描述

静态位工具：数**最低位 1 后面**有几个 0（`8 = 1000₂` 得 3），等价于 `Integer.log2(i)` 的整数部分。`0` 得 32。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>待计数的 <code>int</code>；为 <code>0</code> 时返回 <code>32</code>。</dd>
</dl>

## 返回值

最低位 1 后面 0 的个数（`8` 得 3）；参数为 `0` 时返回 `32`。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#trailing-zeros -->
```java
System.out.println("numberOfTrailingZeros(8) = " + Integer.numberOfTrailingZeros(8));
// => numberOfTrailingZeros(8) = 3
System.out.println("numberOfTrailingZeros(0) = " + Integer.numberOfTrailingZeros(0));
// => numberOfTrailingZeros(0) = 32
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#numberOfTrailingZeros}}
