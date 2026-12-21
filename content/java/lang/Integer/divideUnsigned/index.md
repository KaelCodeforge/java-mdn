---
title: divideUnsigned()
compat: java.lang.Integer#divideUnsigned
---

# divideUnsigned()

```java
public static int divideUnsigned(int dividend, int divisor)
```

## 描述

把两个 `int` 当 32 位**无符号数**做除法。有符号除法 `-1 / 2` 得 0（往零取整），无符号解释下 `-1` 是 4294967295，除以 2 得 2147483647。除数为 0 抛 `ArithmeticException`。

## 参数

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>被除数，按 32 位无符号数解释。</dd>
<dt><code>divisor</code></dt>
<dd>除数，按 32 位无符号数解释；为 <code>0</code> 时抛 <code>ArithmeticException</code>。</dd>
</dl>

## 返回值

无符号商，类型仍是 `int`——结果超过 2³¹−1 时位模式看起来像负数（`divideUnsigned(-1, 2)` 得 2147483647）。除数为 `0` 抛 `ArithmeticException`。

## 示例

<!-- doctest java/lang/Integer/IntegerArith.java#divide-unsigned -->
```java
System.out.println("-1 / 2 = " + (-1 / 2));
// => -1 / 2 = 0
System.out.println("divideUnsigned(-1, 2) = " + Integer.divideUnsigned(-1, 2));
// => divideUnsigned(-1, 2) = 2147483647
```
<!-- /doctest -->

**参见**：[remainderUnsigned()](../remainderUnsigned/) —— 对应的无符号取余

## 版本兼容性

{{Compat java.lang.Integer#divideUnsigned}}
