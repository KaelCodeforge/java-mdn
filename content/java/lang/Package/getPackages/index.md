---
title: getPackages()
compat: java.lang.Package#getPackages
generated: true
---

# getPackages()

`Package` 的 `getPackages` 是静态方法，不接收参数，返回 `Package[]`。

```java
public static Package[] getPackages()
```

> 规范原文：Get all the packages currently known for the caller's ClassLoader instance. Those packages correspond to classes loaded via or accessible by name to that ClassLoader instance. If the caller's ClassLoader instance is the bootstrap ClassLoader instance, which may be represented by null in some implementations, only packages corresponding to classes loaded by the bootstrap ClassLoader instance will b…

## 返回值

a new array of packages known to the callers ClassLoader instance. An zero length array is returned if none are known

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Package#getPackages}}

## 参见

- {{Jref java.lang.Package#getAnnotation}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Package#getAnnotations}} —— 同类的方法，放在一起看更清楚
- [`Package`](../index.md) —— 这个类型的全部成员