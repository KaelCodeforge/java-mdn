---
title: append()
compat: java.lang.StringBuilder#append
generated: true
---

# append()

`StringBuilder` 的 `append` 是实例方法，接收 1 个参数，返回 `StringBuilder`，共 13 个重载。

```java
public StringBuilder append(CharSequence)
public StringBuilder append(CharSequence, int, int)
public StringBuilder append(Object)
public StringBuilder append(String)
public StringBuilder append(StringBuffer)
public StringBuilder append(boolean)
public StringBuilder append(char)
public StringBuilder append(char[])
```

共 13 个重载，上面列的是前 8 个，其余形状同类。

> 规范原文：Appends the specified StringBuffer to this sequence. The characters of the StringBuffer argument are appended, in order, to this sequence, increasing the length of this sequence by the length of the argument. If sb is null, then the four characters "null" are appended to this sequence. Let n be the length of this character sequence just prior to execution of the append method. Then the character a…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>sb</code></dt>
<dd>the StringBuffer to append</dd>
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

{{Compat java.lang.StringBuilder#append-CharSequence, java.lang.StringBuilder#append-CharSequence-int-int, java.lang.StringBuilder#append-Object, java.lang.StringBuilder#append-String, java.lang.StringBuilder#append-StringBuffer, java.lang.StringBuilder#append-boolean, java.lang.StringBuilder#append-char, java.lang.StringBuilder#append-char-2, java.lang.StringBuilder#append-char-int-int, java.lang.StringBuilder#append-double, java.lang.StringBuilder#append-float, java.lang.StringBuilder#append-int, java.lang.StringBuilder#append-long}}

## 参见

- {{Jref java.lang.StringBuilder#appendCodePoint}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StringBuilder#delete}} —— 同类的方法，放在一起看更清楚
- [`StringBuilder`](../index.md) —— 这个类型的全部成员