---
title: addUses()
compat: java.lang.Module#addUses
generated: true
---

# addUses()

`Module` 的 `addUses` 是实例方法，接收 1 个参数，返回 `Module`。

```java
public Module addUses(Class<?> service)
```

> 规范原文：If the caller's module is this module then update this module to add a service dependence on the given service type. This method is intended for use by frameworks that invoke java.util.ServiceLoader ServiceLoader on behalf of other modules or where the framework is passed a reference to the service type by other code. This method is a no-op when invoked on an unnamed module or an automatic module.…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>service</code></dt>
<dd>The service type</dd>
</dl>

## 返回值

this module

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If this is a named module and the caller's module is not this module | `IllegalCallerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#addUses}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addOpens}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员