---
title: configuration()
compat: java.lang.ModuleLayer#configuration
---

# configuration()

```java
public Configuration configuration()
```

## 描述

`ModuleLayer` 的 **`configuration`** 方法返回创建本层时使用的 `Configuration`，也就是这个层的模块图：它记录了层里解析出的模块，以及这些模块之间的可读性关系。

配置只描述模块解析结果，不包含类加载器映射；模块与类加载器的对应关系要看层本身（如 {{Jref java.lang.ModuleLayer#findLoader}}）。创建子层时，父配置就是通过 `parent.configuration()` 拿到的。

## 返回值

返回本层的 `Configuration`，每次调用都返回同一个对象。空层的配置是 `Configuration.empty()`。新建的层保存的是创建时传入的那个配置对象本身（`layer.configuration() == cf`）。

## 示例

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#configuration -->
```java
ModuleLayer bootConfigLayer = ModuleLayer.boot();
System.out.println("boot 的配置重复获取不变: " + (bootConfigLayer.configuration() == bootConfigLayer.configuration()));
// => boot 的配置重复获取不变: true
System.out.println("配置里有 java.base: " + bootConfigLayer.configuration().findModule("java.base").isPresent());
// => 配置里有 java.base: true
Configuration cf = bootConfigLayer.configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
ModuleLayer layer = bootConfigLayer.defineModulesWithOneLoader(cf, ClassLoader.getSystemClassLoader());
System.out.println("新层的 configuration() 就是创建时的配置: " + (layer.configuration() == cf));
// => 新层的 configuration() 就是创建时的配置: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ModuleLayer#configuration}}

## 参见

- {{Jref java.lang.ModuleLayer#boot}} —— 引导层及其配置
- {{Jref java.lang.ModuleLayer#defineModules-Configuration-List-String-ClassLoader}} —— 用配置创建新层
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员
