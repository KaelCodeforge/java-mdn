---
title: MissingFormatArgumentException(...)
compat: java.util.MissingFormatArgumentException#MissingFormatArgumentException
generated: true
---

# MissingFormatArgumentException(...)

`MissingFormatArgumentException` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public MissingFormatArgumentException(String str)
```

> 规范原文：Unchecked exception thrown when there is a format specifier which does not have a corresponding argument or if an argument index refers to an argument that does not exist. Unless otherwise specified, passing a null argument to any method or constructor in this class will cause a NullPointerException to be thrown

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.MissingFormatArgumentException#MissingFormatArgumentException}}

## 参见

- {{Jref java.util.MissingFormatArgumentException#getFormatSpecifier}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.MissingFormatArgumentException#getMessage}} —— 同类的方法，放在一起看更清楚
- [`MissingFormatArgumentException`](../index.md) —— 这个类型的全部成员