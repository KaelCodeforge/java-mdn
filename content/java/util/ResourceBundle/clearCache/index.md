---
title: clearCache()
compat: java.util.ResourceBundle#clearCache
generated: true
---

# clearCache()

`ResourceBundle` 的 `clearCache` 是静态方法，不接收参数，共 2 个重载。

```java
public static void clearCache()
public static void clearCache(ClassLoader loader)
```

> 规范原文：Removes all resource bundles from the cache that have been loaded using the caller's class loader

> 其余重载：Removes all resource bundles from the cache that have been loaded using the given class loader

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>loader</code></dt>
<dd>the class loader</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ResourceBundle#clearCache, java.util.ResourceBundle#clearCache-ClassLoader}}

## 参见

- {{Jref java.util.ResourceBundle#containsKey}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ResourceBundle#getBaseBundleName}} —— 同类的方法，放在一起看更清楚
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员