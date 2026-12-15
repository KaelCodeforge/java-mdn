---
title: nextBigInteger()
compat: java.util.Scanner#nextBigInteger
generated: true
---

# nextBigInteger()

`Scanner` 的 `nextBigInteger` 是实例方法，不接收参数，返回 `BigInteger`，共 2 个重载。

```java
public BigInteger nextBigInteger()
public BigInteger nextBigInteger(int radix)
```

> 规范原文：Scans the next token of the input as a java.math.BigInteger BigInteger. An invocation of this method of the form nextBigInteger() behaves in exactly the same way as the invocation nextBigInteger(radix), where radix is the default radix of this scanner

> 其余重载：Scans the next token of the input as a java.math.BigInteger BigInteger. If the next token matches the &lt;a href="#Integer-regex"&gt;Integer&lt;/a&gt; regular expression defined above then the token is converted into a BigInteger value as if by removing all group separators, mapping non-ASCII digits…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>the radix used to interpret the token</dd>
</dl>

## 返回值

the BigInteger scanned from the input

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the next token does not match the Integer regular expression, or is… | `InputMismatchException` |
| if the input is exhausted | `NoSuchElementException` |
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#nextBigInteger, java.util.Scanner#nextBigInteger-int}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员