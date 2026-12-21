---
title: lowestOneBit()
compat: java.lang.Integer#lowestOneBit
---

# lowestOneBit()

```java
public static int lowestOneBit(int value)
```

## 描述

静态位工具：只保留**最低位的 1**（100 → 4），等价于老 trick `value & -value`（补码性质：`-value` 是 `value` 按位取反加一）。`0` 得 `0`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>待处理的 <code>int</code>；为 <code>0</code> 时返回 <code>0</code>。</dd>
</dl>

## 返回值

只保留最低位 1 的 `int`；参数为 `0` 时返回 `0`。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#lowest-one-bit -->
```java
System.out.println("lowestOneBit(100) = " + Integer.lowestOneBit(100));
// => lowestOneBit(100) = 4
System.out.println("lowestOneBit(0) = " + Integer.lowestOneBit(0));
// => lowestOneBit(0) = 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#lowestOneBit}}
