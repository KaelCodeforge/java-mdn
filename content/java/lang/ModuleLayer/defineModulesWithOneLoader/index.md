---
title: defineModulesWithOneLoader()
compat: java.lang.ModuleLayer#defineModulesWithOneLoader
generated: true
---

# defineModulesWithOneLoader()

`ModuleLayer` 的 `defineModulesWithOneLoader` 是实例方法，共 2 个重载。

```java
public ModuleLayer defineModulesWithOneLoader(java.lang.module.Configuration cf, ClassLoader parentLoader)
public static ModuleLayer.Controller defineModulesWithOneLoader(java.lang.module.Configuration cf, java.util.List<java.lang.ModuleLayer> parentLayers, ClassLoader parentLoader)
```

> 规范原文：Creates a new module layer, with this layer as its parent, by defining the modules in the given Configuration to the Java virtual machine. This method creates one class loader and defines all modules to that class loader. The parent of each class loader is the given parent class loader. This method works exactly as specified by the static #defineModulesWithOneLoader(Configuration,List,ClassLoader)…

> 其余重载：Creates a new module layer by defining the modules in the given Configuration to the Java virtual machine. This method creates one class loader and defines all modules to that class loader. The class loader created by this method implements direct delegation when loading classes from modules. If the…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>cf</code></dt>
<dd>The configuration for the layer</dd>
<dt><code>parentLoader</code></dt>
<dd>The parent class loader for the class loader created by this method; may be null for the b…</dd>
<dt><code>parentLayers</code></dt>
<dd>The list of parent layers in search order</dd>
</dl>

## 返回值

- The newly created layer
- A controller that controls the newly created layer

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If the given configuration has more than one parent or the parent of t… | `IllegalArgumentException` |
| If the layer cannot be created for any of the reasons specified by the… | `LayerInstantiationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ModuleLayer#defineModulesWithOneLoader-Configuration-ClassLoader, java.lang.ModuleLayer#defineModulesWithOneLoader-Configuration-List-ClassLoader}}

## 参见

- {{Jref java.lang.ModuleLayer#boot}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ModuleLayer#configuration}} —— 同类的方法，放在一起看更清楚
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员