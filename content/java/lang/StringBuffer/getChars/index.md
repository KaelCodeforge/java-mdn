---
title: getChars()
compat: java.lang.StringBuffer#getChars
generated: true
---

# getChars()

`StringBuffer` 的 `getChars` 是实例方法，接收 4 个参数。

```java
public void getChars(int sourceBegin, int sourceEnd, char[] destination, int destinationBegin)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>sourceBegin</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>sourceEnd</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>destination</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>destinationBegin</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

没有返回值。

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