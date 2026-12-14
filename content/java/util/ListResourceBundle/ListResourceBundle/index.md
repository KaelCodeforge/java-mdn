---
title: ListResourceBundle(...)
compat: java.util.ListResourceBundle#ListResourceBundle
generated: true
---

# ListResourceBundle(...)

`ListResourceBundle` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public ListResourceBundle()
```

> 规范原文：ListResourceBundle is an abstract subclass of ResourceBundle that manages resources for a locale in a convenient and easy to use list. See ResourceBundle for more information about resource bundles in general. &lt;P&gt; Subclasses must override getContents and provide an array, where each item in the array is a pair of objects. The first element of each pair is the key, which must be a String, and…

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ListResourceBundle#ListResourceBundle}}

## 参见

- {{Jref java.util.ListResourceBundle#getKeys}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ListResourceBundle#handleGetObject}} —— 同类的方法，放在一起看更清楚
- [`ListResourceBundle`](../index.md) —— 这个类型的全部成员