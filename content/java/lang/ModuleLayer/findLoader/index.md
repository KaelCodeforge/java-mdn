---
title: findLoader()
compat: java.lang.ModuleLayer#findLoader
generated: true
---

# findLoader()

`ModuleLayer` 的 `findLoader` 是实例方法，接收 1 个参数，返回 `ClassLoader`。

```java
public ClassLoader findLoader(String name)
```

> 规范原文：Returns the ClassLoader for the module with the given name. If a module of the given name is not in this layer then the #parents() parent layers are searched in the manner specified by findModule

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The name of the module to find</dd>
</dl>

## 返回值

The ClassLoader that the module is defined to

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a module of the given name is not defined in this layer or any pare… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ModuleLayer#findLoader}}

## 参见

- {{Jref java.lang.ModuleLayer#boot}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ModuleLayer#configuration}} —— 同类的方法，放在一起看更清楚
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员