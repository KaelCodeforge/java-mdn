---
title: signum()
compat: java.lang.Integer#signum
---

# signum()

```java
public static int signum(int value)
```

## 描述

静态工具：返回指定 `int` 值的符号函数（signum function）——参数为负返回 `-1`，为零返回 `0`，为正返回 `1`。比 `(x > 0) - (x < 0)` 写起来直观。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算符号函数的值。</dd>
</dl>

## 返回值

返回指定 `int` 值的符号函数：负数 `-1`、零 `0`、正数 `1`。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#signum -->
```java
System.out.println("signum(-5) = " + Integer.signum(-5));
// => signum(-5) = -1
System.out.println("signum(0) = " + Integer.signum(0));
// => signum(0) = 0
System.out.println("signum(9) = " + Integer.signum(9));
// => signum(9) = 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#signum}}
