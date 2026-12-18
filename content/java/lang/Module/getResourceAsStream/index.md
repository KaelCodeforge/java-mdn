---
title: getResourceAsStream()
compat: java.lang.Module#getResourceAsStream
generated: true
---

# getResourceAsStream()

`Module` 的 `getResourceAsStream` 是实例方法，接收 1 个参数，返回 `InputStream`。

```java
public InputStream getResourceAsStream(String name)
```

> 规范原文：Returns an input stream for reading a resource in this module. The name parameter is a '/'-separated path name that identifies the resource. As with Class#getResourceAsStream Class.getResourceAsStream, this method delegates to the module's class loader ClassLoader#findResource(String,String) findResource(String,String) method, invoking it with the module name (or null when the module is unnamed) a…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The resource name</dd>
</dl>

## 返回值

An input stream for reading the resource or null

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If an I/O error occurs | `IOException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#getResourceAsStream}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addOpens}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员