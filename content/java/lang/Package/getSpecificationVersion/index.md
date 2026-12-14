---
title: getSpecificationVersion()
compat: java.lang.Package#getSpecificationVersion
generated: true
---

# getSpecificationVersion()

`Package` 的 `getSpecificationVersion` 是实例方法，不接收参数，返回 `String`。

```java
public String getSpecificationVersion()
```

> 规范原文：Returns the version number of the specification that this package implements. This version string must be a sequence of nonnegative decimal integers separated by "."'s and may have leading zeros. When version strings are compared the most significant numbers are compared

## 返回值

the specification version, null is returned if it is not known

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Package#getSpecificationVersion}}

## 参见

- {{Jref java.lang.Package#getAnnotation}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Package#getAnnotations}} —— 同类的方法，放在一起看更清楚
- [`Package`](../index.md) —— 这个类型的全部成员