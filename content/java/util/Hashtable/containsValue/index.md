---
title: containsValue()
compat: java.util.Hashtable#containsValue
generated: true
---

# containsValue()

`Hashtable` 的 `containsValue` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean containsValue(Object value)
```

> 规范原文：Returns true if this hashtable maps one or more keys to this value. Note that this method is identical in functionality to contains (which predates the Map interface)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>value whose presence in this hashtable is to be tested</dd>
</dl>

## 返回值

true if this map maps one or more keys to the specified value

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the value is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Hashtable#containsValue}}

## 参见

- {{Jref java.util.Hashtable#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Hashtable#clone}} —— 同类的方法，放在一起看更清楚
- [`Hashtable`](../index.md) —— 这个类型的全部成员