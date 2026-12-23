---
title: print()
compat: java.lang.IO#print
generated: true
---

# print()

```java
public static void print(Object object)
```

## 描述

把对象的字符串表示打印到标准输出，不换行

`IO` 的 `print` 是静态方法，接收 1 个参数。

> 规范原文：Writes a string representation of the specified object to the standard output. The effect is as if print(obj) had been called on System.out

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

{{Compat java.lang.IO#print}}

## 参见

- {{Jref java.lang.IO#println}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.IO#readln}} —— 同类的方法，放在一起看更清楚
- [`IO`](../index.md) —— 这个类型的全部成员