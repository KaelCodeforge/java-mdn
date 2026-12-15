---
title: containsKey()
compat: java.util.Hashtable#containsKey
generated: true
---

# containsKey()

`Hashtable` 的 `containsKey` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean containsKey(Object key)
```

> 规范原文：Tests if the specified object is a key in this hashtable

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>possible key</dd>
</dl>

## 返回值

true if and only if the specified object is a key in this hashtable, as determined by the equals method; false otherwise

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the key is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Hashtable#containsKey}}

## 参见

- {{Jref java.util.Hashtable#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Hashtable#clone}} —— 同类的方法，放在一起看更清楚
- [`Hashtable`](../index.md) —— 这个类型的全部成员