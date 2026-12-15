---
title: useDelimiter()
compat: java.util.Scanner#useDelimiter
generated: true
---

# useDelimiter()

`Scanner` 的 `useDelimiter` 是实例方法，接收 1 个参数，返回 `Scanner`，共 2 个重载。

```java
public Scanner useDelimiter(java.util.regex.Pattern pattern)
public Scanner useDelimiter(String pattern)
```

> 规范原文：Sets this scanner's delimiting pattern to the specified pattern

> 其余重载：Sets this scanner's delimiting pattern to a pattern constructed from the specified String. An invocation of this method of the form useDelimiter(pattern) behaves in exactly the same way as the invocation useDelimiter(Pattern.compile(pattern)). Invoking the #reset method will set the scanner's delimi…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>pattern</code></dt>
<dd>A delimiting pattern</dd>
</dl>

## 返回值

this scanner

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#useDelimiter-Pattern, java.util.Scanner#useDelimiter-String}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员