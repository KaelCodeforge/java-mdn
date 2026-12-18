---
title: getString()
compat: java.util.ResourceBundle#getString
generated: true
---

# getString()

`ResourceBundle` 的 `getString` 是实例方法，接收 1 个参数，返回 `String`。

```java
public final String getString(String key)
```

> 规范原文：Gets a string for the given key from this resource bundle or one of its parents. Calling this method is equivalent to calling &lt;blockquote&gt; (String) getObject(key). &lt;/blockquote&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the key for the desired string</dd>
</dl>

## 返回值

the string for the given key

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ResourceBundle#getString}}

## 参见

- {{Jref java.util.ResourceBundle#clearCache}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ResourceBundle#containsKey}} —— 同类的方法，放在一起看更清楚
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员