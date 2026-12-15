---
title: append()
compat: java.lang.StringBuffer#append
generated: true
---

# append()

`StringBuffer` 的 `append` 是实例方法，接收 1 个参数，返回 `StringBuffer`，共 13 个重载。

```java
public StringBuffer append(CharSequence str)
public StringBuffer append(CharSequence str, int start, int end)
public StringBuffer append(Object obj)
public StringBuffer append(String str)
public StringBuffer append(StringBuffer str)
public StringBuffer append(boolean value)
public StringBuffer append(char ch)
public StringBuffer append(char[] array)
```

共 13 个重载，上面列的是前 8 个，其余形状同类。

> 规范原文：Appends the specified StringBuffer to this sequence. The characters of the StringBuffer argument are appended, in order, to the contents of this StringBuffer, increasing the length of this StringBuffer by the length of the argument. If sb is null, then the four characters "null" are appended to this StringBuffer. Let n be the length of the old character sequence, the one contained in the StringBuf…

> 其余重载：Appends the specified CharSequence to this sequence. The characters of the CharSequence argument are appended, in order, increasing the length of this sequence by the length of the argument. The result of this method is exactly the same as if it were an invocation of this.append(s, 0, s.length()); T…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>start</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>end</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>obj</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>value</code></dt>
<dd>the StringBuffer to append</dd>
<dt><code>ch</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>array</code></dt>
<dd>the CharSequence to append</dd>
<dt><code>offset</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>len</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>lng</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

a reference to this object

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StringBuffer#append-CharSequence, java.lang.StringBuffer#append-CharSequence-int-int, java.lang.StringBuffer#append-Object, java.lang.StringBuffer#append-String, java.lang.StringBuffer#append-StringBuffer, java.lang.StringBuffer#append-boolean, java.lang.StringBuffer#append-char, java.lang.StringBuffer#append-char-2, java.lang.StringBuffer#append-char-int-int, java.lang.StringBuffer#append-double, java.lang.StringBuffer#append-float, java.lang.StringBuffer#append-int, java.lang.StringBuffer#append-long}}

## 参见

- {{Jref java.lang.StringBuffer#appendCodePoint}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StringBuffer#capacity}} —— 同类的方法，放在一起看更清楚
- [`StringBuffer`](../index.md) —— 这个类型的全部成员