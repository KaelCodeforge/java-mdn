---
title: getClassLoader()
compat: java.lang.Module#getClassLoader
---

# getClassLoader()

```java
public ClassLoader getClassLoader()
```

## 描述

`Module` 的 **`getClassLoader()`** 返回这个模块的类加载器。

命名模块在定义时绑定到某个类加载器；由引导类加载器加载的模块（例如 `java.base`）用 `null` 表示。未命名模块的类加载器就是它所属的那个 `ClassLoader`，即调用 `ClassLoader.getUnnamedModule()` 的那个加载器。

## 返回值

返回 `ClassLoader`。引导类加载器对应的模块（如 `java.base`）返回 `null`。

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#getClassLoader -->
```java
Module unnamed8 = ModuleJob051Queries.class.getModule();
Module base8 = Object.class.getModule();
System.out.println("java.base 的类加载器（引导加载器用 null 表示）: " + base8.getClassLoader());
// => java.base 的类加载器（引导加载器用 null 表示）: null
System.out.println("未命名模块的类加载器就是定义该类的加载器: "
        + (unnamed8.getClassLoader() == ModuleJob051Queries.class.getClassLoader()));
// => 未命名模块的类加载器就是定义该类的加载器: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#getClassLoader}}

## 参见

- [`ClassLoader`](../../ClassLoader/) —— 每个类加载器都有一个未命名模块
- {{Jref java.lang.Module#getDescriptor}} —— 模块描述符
- [`Module`](../index.md) —— 这个类型的全部成员
