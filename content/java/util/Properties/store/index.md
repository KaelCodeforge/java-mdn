---
title: store()
compat: java.util.Properties#store
generated: true
---

# store()

`Properties` 的 `store` 是实例方法，接收 2 个参数，共 2 个重载。

```java
public void store(java.io.OutputStream out, String comments)
public void store(java.io.Writer writer, String comments)
```

> 规范原文：Writes this property list (key and element pairs) in this Properties table to the output stream in a format suitable for loading into a Properties table using the load(InputStream) method. Properties from the defaults table of this Properties table (if any) are not written out by this method. This method outputs the comments, properties keys and values in the same format as specified in store(Writ…

> 其余重载：Writes this property list (key and element pairs) in this Properties table to the output character stream in a format suitable for using the load(Reader) method. Properties from the defaults table of this Properties table (if any) are not written out by this method. If the comments argument is not n…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>out</code></dt>
<dd>an output stream</dd>
<dt><code>comments</code></dt>
<dd>a description of the property list</dd>
<dt><code>writer</code></dt>
<dd>an output character stream writer</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Properties#store-OutputStream-String, java.util.Properties#store-Writer-String}}

## 参见

- {{Jref java.util.Properties#getProperty-String}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Properties#list-PrintStream}} —— 同类的方法，放在一起看更清楚
- [`Properties`](../index.md) —— 这个类型的全部成员