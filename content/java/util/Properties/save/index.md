---
title: save()
compat: java.util.Properties#save
generated: true
---

# save()

`Properties` 的 `save` 是实例方法，接收 2 个参数。

```java
public void save(java.io.OutputStream out, String comments)
```

> 规范原文：Calls the store(OutputStream out, String comments) method and suppresses IOExceptions that were thrown

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>out</code></dt>
<dd>an output stream</dd>
<dt><code>comments</code></dt>
<dd>a description of the property list</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Properties#save}}

## 参见

- {{Jref java.util.Properties#getProperty-String}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Properties#list-PrintStream}} —— 同类的方法，放在一起看更清楚
- [`Properties`](../index.md) —— 这个类型的全部成员