---
title: getChars()
compat: java.lang.StringBuffer#getChars
generated: true
---

# getChars()

`StringBuffer` 的 `getChars` 是实例方法，接收 4 个参数。

```java
public void getChars(int srcBegin, int srcEnd, char[] dst, int dstBegin)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>srcBegin</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>srcEnd</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>dst</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>dstBegin</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StringBuffer#getChars}}

## 参见

- {{Jref java.lang.StringBuffer#append-CharSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StringBuffer#appendCodePoint}} —— 同类的方法，放在一起看更清楚
- [`StringBuffer`](../index.md) —— 这个类型的全部成员