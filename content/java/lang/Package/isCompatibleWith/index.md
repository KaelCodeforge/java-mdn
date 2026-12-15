---
title: isCompatibleWith()
compat: java.lang.Package#isCompatibleWith
generated: true
---

# isCompatibleWith()

`Package` 的 `isCompatibleWith` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean isCompatibleWith(String desired)
```

> 规范原文：Compare this package's specification version with a desired version. It returns true if this packages specification version number is greater than or equal to the desired version number. Version numbers are compared by sequentially comparing corresponding components of the desired and specification strings. Each component is converted as a decimal integer and the values compared. If the specificat…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>desired</code></dt>
<dd>the version string of the desired version</dd>
</dl>

## 返回值

true if this package's version number is greater than or equal to the desired version number

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Package#isCompatibleWith}}

## 参见

- {{Jref java.lang.Package#getAnnotation}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Package#getAnnotations}} —— 同类的方法，放在一起看更清楚
- [`Package`](../index.md) —— 这个类型的全部成员