---
title: isSealed()
compat: java.lang.Package#isSealed
generated: true
---

# isSealed()

`Package` 的 `isSealed` 是实例方法，不接收参数，返回 `boolean`，共 2 个重载。

```java
public boolean isSealed()
public boolean isSealed(java.net.URL url)
```

> 规范原文：Returns true if this package is sealed

> 其余重载：Returns true if this package is sealed with respect to the specified code source url

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>url</code></dt>
<dd>the code source url</dd>
</dl>

## 返回值

- true if the package is sealed, false otherwise
- true if this package is sealed with respect to url

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Package#isSealed, java.lang.Package#isSealed-URL}}

## 参见

- {{Jref java.lang.Package#getAnnotation}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Package#getAnnotations}} —— 同类的方法，放在一起看更清楚
- [`Package`](../index.md) —— 这个类型的全部成员