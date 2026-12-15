---
title: insert()
compat: java.lang.StringBuffer#insert
generated: true
---

# insert()

`StringBuffer` 的 `insert` 是实例方法，返回 `StringBuffer`，共 12 个重载。

```java
public StringBuffer insert(int destinationOffset, CharSequence charSequence)
public StringBuffer insert(int destinationOffset, CharSequence charSequence, int start, int end)
public StringBuffer insert(int offset, Object object)
public StringBuffer insert(int offset, String string)
public StringBuffer insert(int offset, boolean value)
public StringBuffer insert(int offset, char character)
public StringBuffer insert(int offset, char[] string)
public StringBuffer insert(int index, char[] string, int offset, int length)
```

共 12 个重载，上面列的是前 8 个，其余形状同类。

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>destinationOffset</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>charSequence</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>start</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>end</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>offset</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>object</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>string</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>value</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>character</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>index</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>length</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `StringBuffer`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |
| javadoc 只列了类型，没写条件 | `StringIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StringBuffer#insert-int-CharSequence, java.lang.StringBuffer#insert-int-CharSequence-int-int, java.lang.StringBuffer#insert-int-Object, java.lang.StringBuffer#insert-int-String, java.lang.StringBuffer#insert-int-boolean, java.lang.StringBuffer#insert-int-char, java.lang.StringBuffer#insert-int-char-2, java.lang.StringBuffer#insert-int-char-int-int, java.lang.StringBuffer#insert-int-double, java.lang.StringBuffer#insert-int-float, java.lang.StringBuffer#insert-int-int, java.lang.StringBuffer#insert-int-long}}

## 参见

- {{Jref java.lang.StringBuffer#append-CharSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StringBuffer#appendCodePoint}} —— 同类的方法，放在一起看更清楚
- [`StringBuffer`](../index.md) —— 这个类型的全部成员