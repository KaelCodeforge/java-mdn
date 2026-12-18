---
title: getObject()
compat: java.util.ResourceBundle#getObject
generated: true
---

# getObject()

`ResourceBundle` 的 `getObject` 是实例方法，接收 1 个参数，返回 `Object`。

```java
public final Object getObject(String key)
```

> 规范原文：Gets an object for the given key from this resource bundle or one of its parents. This method first tries to obtain the object from this resource bundle using handleGetObject. If not successful, and the parent resource bundle is not null, it calls the parent's getObject method. If still not successful, it throws a MissingResourceException

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the key for the desired object</dd>
</dl>

## 返回值

the object for the given key

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ResourceBundle#getObject}}

## 参见

- {{Jref java.util.ResourceBundle#clearCache}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ResourceBundle#containsKey}} —— 同类的方法，放在一起看更清楚
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员