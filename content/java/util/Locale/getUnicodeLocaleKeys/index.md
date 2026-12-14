---
title: getUnicodeLocaleKeys()
compat: java.util.Locale#getUnicodeLocaleKeys
generated: true
---

# getUnicodeLocaleKeys()

`Locale` 的 `getUnicodeLocaleKeys` 是实例方法，不接收参数，返回 `Set<String>`。

```java
public Set<String> getUnicodeLocaleKeys()
```

> 规范原文：Returns the set of Unicode locale keys defined by this locale, or the empty set if this locale has none. The returned set is immutable. Keys are all lower case

## 返回值

The set of Unicode locale keys, or the empty set if this locale has no Unicode locale keywords

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getUnicodeLocaleKeys}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员