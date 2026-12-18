---
title: getDescriptor()
compat: java.lang.Module#getDescriptor
---

# getDescriptor()

```java
public ModuleDescriptor getDescriptor()
```

## 描述

`Module` 的 **`getDescriptor()`** 返回这个模块的模块描述符 `ModuleDescriptor`；未命名模块没有描述符，返回 `null`。

命名模块的描述符描述模块名、版本、依赖（`requires`）、导出（`exports`）、开放（`opens`）、服务提供与使用（`provides` / `uses`）等静态信息，在模块创建时确定。自动模块的描述符 `isAutomatic()` 为 `true`，开放模块的描述符 `isOpen()` 为 `true`。未命名模块没有模块声明，所以没有描述符。

## 返回值

返回 `ModuleDescriptor`。命名模块（包括自动模块）返回非 `null` 的描述符；未命名模块返回 `null`。

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#getDescriptor -->
```java
Module unnamed5 = ModuleJob051Queries.class.getModule();
Module base5 = Object.class.getModule();
ModuleDescriptor descriptor = base5.getDescriptor();
System.out.println("未命名模块 getDescriptor: " + unnamed5.getDescriptor());
// => 未命名模块 getDescriptor: null
System.out.println("java.base 描述符名: " + descriptor.name());
// => java.base 描述符名: java.base
System.out.println("java.base 是开放模块: " + descriptor.isOpen());
// => java.base 是开放模块: false
System.out.println("java.base 是自动模块: " + descriptor.isAutomatic());
// => java.base 是自动模块: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#getDescriptor}}

## 参见

- {{Jref java.lang.Module#isNamed}} —— 判断是否有名字
- {{Jref java.lang.Module#getLayer}} —— 模块所在的模块层
- [`Module`](../index.md) —— 这个类型的全部成员
