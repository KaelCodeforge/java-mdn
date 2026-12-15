---
title: setProperty()
compat: java.util.Properties#setProperty
generated: true
---

# setProperty()

`Properties` 的 `setProperty` 是实例方法，接收 2 个参数，返回 `Object`。

```java
public Object setProperty(String key, String value)
```

> 规范原文：Calls the Hashtable method put. Provided for parallelism with the getProperty method. Enforces use of strings for property keys and values. The value returned is the result of the Hashtable call to put

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the key to be placed into this property list</dd>
<dt><code>value</code></dt>
<dd>the value corresponding to key</dd>
</dl>

## 返回值

the previous value of the specified key in this property list, or null if it did not have one

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Properties#setProperty}}

## 参见

- {{Jref java.util.Properties#getProperty-String}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Properties#list-PrintStream}} —— 同类的方法，放在一起看更清楚
- [`Properties`](../index.md) —— 这个类型的全部成员