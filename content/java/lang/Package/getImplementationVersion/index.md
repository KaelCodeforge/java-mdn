---
title: getImplementationVersion()
compat: java.lang.Package#getImplementationVersion
generated: true
---

# getImplementationVersion()

`Package` 的 `getImplementationVersion` 是实例方法，不接收参数，返回 `String`。

```java
public String getImplementationVersion()
```

> 规范原文：Return the version of this implementation. It consists of any string assigned by the vendor of this implementation and does not have any particular syntax specified or expected by the Java runtime. It may be compared for equality with other package version strings used for this implementation by this vendor for this package

## 返回值

the version of the implementation, null is returned if it is not known

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Package#getImplementationVersion}}

## 参见

- {{Jref java.lang.Package#getAnnotation}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Package#getAnnotations}} —— 同类的方法，放在一起看更清楚
- [`Package`](../index.md) —— 这个类型的全部成员