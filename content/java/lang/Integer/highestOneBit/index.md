---
title: highestOneBit()
compat: java.lang.Integer#highestOneBit
---

# highestOneBit()

```java
public static int highestOneBit(int value)
```

## 描述

静态位工具：只保留**最高位的 1**，其余位清零（100 = `1100100₂` → 64）。`x == highestOneBit(x) << 1` 恒成立时可判断 x 是 2 的幂。`0` 得 `0`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>待处理的 <code>int</code>；为 <code>0</code> 时返回 <code>0</code>。</dd>
</dl>

## 返回值

只保留最高位 1 的 `int`，其余位清零；参数为 `0` 时返回 `0`。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#highest-one-bit -->
```java
System.out.println("highestOneBit(100) = " + Integer.highestOneBit(100));
// => highestOneBit(100) = 64
System.out.println("highestOneBit(0) = " + Integer.highestOneBit(0));
// => highestOneBit(0) = 0
```
<!-- /doctest -->

**参见**：[lowestOneBit()](../lowestOneBit/) —— 对称的「只留最低位」

## 版本兼容性

{{Compat java.lang.Integer#highestOneBit}}
