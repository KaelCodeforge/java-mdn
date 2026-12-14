---
title: getName()
compat: java.lang.Class#getName
generated: true
---

# getName()

`Class` 的 `getName` 是实例方法，不接收参数，返回 `String`。

```java
public String getName()
```

> 规范原文：Returns the name of the entity (class, interface, array class, primitive type, or void) represented by this Class object, as a String. If this class object represents a reference type that is not an array type then the binary name of the class is returned, as specified by &lt;cite&gt;The Java Language Specification&lt;/cite&gt;. If this class object represents a primitive type or void, then the na…

## 返回值

the name of the class or interface represented by this object

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getName}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员