---
title: handleKeySet()
compat: java.util.ResourceBundle#handleKeySet
generated: true
---

# handleKeySet()

`ResourceBundle` 的 `handleKeySet` 是实例方法，不接收参数，返回 `Set<String>`。

```java
protected Set<String> handleKeySet()
```

> 规范原文：Returns a Set of the keys contained only in this ResourceBundle. The default implementation returns a Set of the keys returned by the getKeys method except for the ones for which the #handleGetObject(String) handleGetObject method returns null. Once the Set has been created, the value is kept in this ResourceBundle in order to avoid producing the same Set in subsequent calls. Subclasses can overri…

## 返回值

a Set of the keys contained only in this ResourceBundle

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ResourceBundle#handleKeySet}}

## 参见

- {{Jref java.util.ResourceBundle#clearCache}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ResourceBundle#containsKey}} —— 同类的方法，放在一起看更清楚
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员