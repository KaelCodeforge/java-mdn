---
title: getName()
compat: java.lang.Package#getName
generated: true
---

# getName()

`Package` 的 `getName` 是实例方法，不接收参数，返回 `String`。

```java
public String getName()
```

> 规范原文：Package objects contain version information about the implementation and specification of a Java package. This versioning information is retrieved and made available by the ClassLoader instance that loaded the class(es). Typically, it is stored in the manifest that is distributed with the classes. The set of classes that make up the package may implement a particular specification and if so the sp…

## 返回值

返回 `String`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Package#getName}}

## 参见

- {{Jref java.lang.Package#getAnnotation}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Package#getAnnotations}} —— 同类的方法，放在一起看更清楚
- [`Package`](../index.md) —— 这个类型的全部成员