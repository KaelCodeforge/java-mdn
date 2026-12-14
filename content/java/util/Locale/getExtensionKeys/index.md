---
title: getExtensionKeys()
compat: java.util.Locale#getExtensionKeys
generated: true
---

# getExtensionKeys()

`Locale` 的 `getExtensionKeys` 是实例方法，不接收参数，返回 `Set<Character>`。

```java
public Set<Character> getExtensionKeys()
```

> 规范原文：Returns the set of extension keys associated with this locale, or the empty set if it has no extensions. The returned set is unmodifiable. The keys will all be lower-case

## 返回值

The set of extension keys, or the empty set if this locale has no extensions

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getExtensionKeys}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员