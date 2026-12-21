---
title: getLayer()
compat: java.lang.Module#getLayer
---

# getLayer()

```java
public ModuleLayer getLayer()
```

## 描述

`Module` 的 **`getLayer()`** 返回包含这个模块的模块层（`ModuleLayer`）；模块不在任何层里时返回 `null`。

模块层只包含命名模块，因此在未命名模块上调用总是返回 `null`。动态模块（例如 `java.lang.reflect.Proxy` 在运行时生成的模块）也是命名模块，它可能在某个层里，也可能不在。引导层里的 `java.base` 返回 `ModuleLayer.boot()`。

## 返回值

返回 `ModuleLayer`。包含这个模块的模块层；未命名模块以及不在任何模块层中的模块返回 `null`。

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#getLayer -->
```java
Module unnamed6 = ModuleJob051Queries.class.getModule();
Module base6 = Object.class.getModule();
System.out.println("未命名模块 getLayer: " + unnamed6.getLayer());
// => 未命名模块 getLayer: null
System.out.println("java.base 在引导层: " + (base6.getLayer() == ModuleLayer.boot()));
// => java.base 在引导层: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#getLayer}}

## 参见

- [`ModuleLayer`](../../ModuleLayer/) —— 模块层，提供 `findModule`、`modules` 等操作
- {{Jref java.lang.Module#getDescriptor}} —— 模块描述符
- [`Module`](../index.md) —— 这个类型的全部成员
