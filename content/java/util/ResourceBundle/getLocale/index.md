---
title: getLocale()
compat: java.util.ResourceBundle#getLocale
generated: true
---

# getLocale()

`ResourceBundle` 的 `getLocale` 是实例方法，不接收参数，返回 `Locale`。

```java
public Locale getLocale()
```

> 规范原文：Returns the locale of this resource bundle. This method can be used after a call to getBundle() to determine whether the resource bundle returned really corresponds to the requested locale or is a fallback

## 返回值

the locale of this resource bundle

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ResourceBundle#getLocale}}

## 参见

- {{Jref java.util.ResourceBundle#clearCache}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ResourceBundle#containsKey}} —— 同类的方法，放在一起看更清楚
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员