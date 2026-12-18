---
title: defineModules()
compat: java.lang.ModuleLayer#defineModules
generated: true
---

# defineModules()

`ModuleLayer` 的 `defineModules` 是静态方法，共 2 个重载。

```java
public static ModuleLayer.Controller defineModules(java.lang.module.Configuration value, java.util.List<java.lang.ModuleLayer> list, java.util.function.Function<java.lang.String, java.lang.ClassLoader> function)
public ModuleLayer defineModules(java.lang.module.Configuration value, java.util.function.Function<java.lang.String, java.lang.ClassLoader> function)
```

> 规范原文：Creates a new module layer by defining the modules in the given Configuration to the Java virtual machine. The given function maps each module in the configuration, by name, to a class loader. Creating the layer informs the Java virtual machine about the classes that may be loaded so that the Java virtual machine knows which module that each class is a member of. The class loader delegation implem…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>The configuration for the layer</dd>
<dt><code>list</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>function</code></dt>
<dd>The list of parent layers in search order</dd>
</dl>

## 返回值

A controller that controls the newly created layer

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If the parent(s) of the given configuration do not match the configura… | `IllegalArgumentException` |
| If creating the layer fails for any of the reasons listed above | `LayerInstantiationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ModuleLayer#defineModules-Configuration-List-String-ClassLoader, java.lang.ModuleLayer#defineModules-Configuration-String-ClassLoader}}

## 参见

- {{Jref java.lang.ModuleLayer#boot}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ModuleLayer#configuration}} —— 同类的方法，放在一起看更清楚
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员