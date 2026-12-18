---
title: canUse()
compat: java.lang.Module#canUse
generated: true
---

# canUse()

`Module` 的 `canUse` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean canUse(Class<?> service)
```

> 规范原文：Indicates if this module has a service dependence on the given service type. This method always returns true when invoked on an unnamed module or an automatic module

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>service</code></dt>
<dd>The service type</dd>
</dl>

## 返回值

true if this module uses service type st

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#canUse}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addOpens}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员