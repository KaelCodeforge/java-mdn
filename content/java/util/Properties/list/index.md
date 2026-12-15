---
title: list()
compat: java.util.Properties#list
generated: true
---

# list()

`Properties` 的 `list` 是实例方法，接收 1 个参数，共 2 个重载。

```java
public void list(java.io.PrintStream outputStream)
public void list(java.io.PrintWriter outputStream)
```

> 规范原文：Prints this property list out to the specified output stream. This method is useful for debugging

> 其余重载：Prints this property list out to the specified output stream. This method is useful for debugging

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>outputStream</code></dt>
<dd>an output stream</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if any key in this property list is not a string | `ClassCastException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Properties#list-PrintStream, java.util.Properties#list-PrintWriter}}

## 参见

- {{Jref java.util.Properties#getProperty-String}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Properties#load-InputStream}} —— 同类的方法，放在一起看更清楚
- [`Properties`](../index.md) —— 这个类型的全部成员