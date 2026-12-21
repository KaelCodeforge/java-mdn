---
title: remainderUnsigned()
compat: java.lang.Integer#remainderUnsigned
---

# remainderUnsigned()

```java
public static int remainderUnsigned(int dividend, int divisor)
```

## 描述

把两个 `int` 当 32 位**无符号数**取余。有符号 `-1 % 10` 得 `-1`，无符号解释下 `-1` 是 4294967295，除以 10 余 5。除数为 0 抛 `ArithmeticException`。

## 参数

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>被除数，按 32 位无符号数解释。</dd>
<dt><code>divisor</code></dt>
<dd>除数，按 32 位无符号数解释；为 <code>0</code> 时抛 <code>ArithmeticException</code>。</dd>
</dl>

## 返回值

无符号余数，类型仍是 `int`（`remainderUnsigned(-1, 10)` 得 5）。除数为 `0` 抛 `ArithmeticException`。

## 示例

<!-- doctest java/lang/Integer/IntegerArith.java#remainder-unsigned -->
```java
System.out.println("-1 % 10 = " + (-1 % 10));
// => -1 % 10 = -1
System.out.println("remainderUnsigned(-1, 10) = " + Integer.remainderUnsigned(-1, 10));
// => remainderUnsigned(-1, 10) = 5
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#remainderUnsigned}}
