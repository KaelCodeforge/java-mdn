---
title: useRadix()
compat: java.util.Scanner#useRadix
generated: true
---

# useRadix()

`Scanner` 的 `useRadix` 是实例方法，接收 1 个参数，返回 `Scanner`。

```java
public Scanner useRadix(int radix)
```

> 规范原文：Sets this scanner's default radix to the specified radix. A scanner's radix affects elements of its default number matching regular expressions; see &lt;a href= "#localized-numbers"&gt;localized numbers&lt;/a&gt; above. If the radix is less than Character.MIN_RADIX or greater than Character.MAX_RADIX, then an IllegalArgumentException is thrown. Invoking the #reset method will set the scanner's rad…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>The radix to use when scanning numbers</dd>
</dl>

## 返回值

this scanner

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if radix is out of range | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#useRadix}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员