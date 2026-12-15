---
title: nextLong()
compat: java.util.Scanner#nextLong
generated: true
---

# nextLong()

`Scanner` 的 `nextLong` 是实例方法，不接收参数，返回 `long`，共 2 个重载。

```java
public long nextLong()
public long nextLong(int radix)
```

> 规范原文：Scans the next token of the input as a long. An invocation of this method of the form nextLong() behaves in exactly the same way as the invocation nextLong(radix), where radix is the default radix of this scanner

> 其余重载：Scans the next token of the input as a long. This method will throw InputMismatchException if the next token cannot be translated into a valid long value as described below. If the translation is successful, the scanner advances past the input that matched. If the next token matches the &lt;a href="…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>the radix used to interpret the token as an int value</dd>
</dl>

## 返回值

the long scanned from the input

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the next token does not match the Integer regular expression, or is… | `InputMismatchException` |
| if input is exhausted | `NoSuchElementException` |
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#nextLong, java.util.Scanner#nextLong-int}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员