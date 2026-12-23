---
title: println()
compat: java.lang.IO#println
generated: true
---

# println()

```java
public static void println()
public static void println(Object object)
```

## 描述

向标准输出写一个换行符，或打印对象的字符串表示后换行

`IO` 的 `println` 是静态方法，共 2 个重载。

> 规范原文：Writes a line separator to the standard output. The effect is as if println() had been called on System.out

> 其余重载：Writes a string representation of the specified object and then writes a line separator to the standard output. The effect is as if println(obj) had been called on System.out

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>the object to print, may be null</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.IO#println, java.lang.IO#println-Object}}

## 参见

- {{Jref java.lang.IO#print}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.IO#readln}} —— 同类的方法，放在一起看更清楚
- [`IO`](../index.md) —— 这个类型的全部成员