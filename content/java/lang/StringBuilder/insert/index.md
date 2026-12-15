---
title: insert()
compat: java.lang.StringBuilder#insert
generated: true
---

# insert()

`StringBuilder` 的 `insert` 是实例方法，返回 `StringBuilder`，共 12 个重载。

```java
public StringBuilder insert(int destinationOffset, CharSequence charSequence)
public StringBuilder insert(int destinationOffset, CharSequence charSequence, int start, int end)
public StringBuilder insert(int offset, Object object)
public StringBuilder insert(int offset, String string)
public StringBuilder insert(int offset, boolean value)
public StringBuilder insert(int offset, char character)
public StringBuilder insert(int offset, char[] string)
public StringBuilder insert(int index, char[] string, int offset, int length)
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

返回 `StringBuilder`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |
| javadoc 只列了类型，没写条件 | `StringIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StringBuilder#insert-int-CharSequence, java.lang.StringBuilder#insert-int-CharSequence-int-int, java.lang.StringBuilder#insert-int-Object, java.lang.StringBuilder#insert-int-String, java.lang.StringBuilder#insert-int-boolean, java.lang.StringBuilder#insert-int-char, java.lang.StringBuilder#insert-int-char-2, java.lang.StringBuilder#insert-int-char-int-int, java.lang.StringBuilder#insert-int-double, java.lang.StringBuilder#insert-int-float, java.lang.StringBuilder#insert-int-int, java.lang.StringBuilder#insert-int-long}}

## 参见

- {{Jref java.lang.StringBuilder#append-CharSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StringBuilder#appendCodePoint}} —— 同类的方法，放在一起看更清楚
- [`StringBuilder`](../index.md) —— 这个类型的全部成员