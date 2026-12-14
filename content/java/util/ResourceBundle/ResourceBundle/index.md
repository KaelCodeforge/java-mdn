---
title: ResourceBundle(...)
compat: java.util.ResourceBundle#ResourceBundle
generated: true
---

# ResourceBundle(...)

`ResourceBundle` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public ResourceBundle()
```

> 规范原文：Resource bundles contain locale-specific objects. When your program needs a locale-specific resource, a String for example, your program can load it from the resource bundle that is appropriate for the current user's locale. In this way, you can write program code that is largely independent of the user's locale isolating most, if not all, of the locale-specific information in resource bundles. Th…

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ResourceBundle#ResourceBundle}}

## 参见

- {{Jref java.util.ResourceBundle#clearCache}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ResourceBundle#containsKey}} —— 同类的方法，放在一起看更清楚
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员