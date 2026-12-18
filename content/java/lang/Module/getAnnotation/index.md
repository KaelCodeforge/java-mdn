---
title: getAnnotation()
compat: java.lang.Module#getAnnotation
generated: true
---

# getAnnotation()

`Module` 的 `getAnnotation` 是实例方法，接收 1 个参数，返回 `T`。

```java
public T getAnnotation(Class<T> type)
```

> 规范原文：This method returns null when invoked on an unnamed module. Note that any annotation returned by this method is a declaration annotation

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>type</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `T`。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#getAnnotation}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addOpens}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员