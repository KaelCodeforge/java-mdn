---
title: defineModules()
compat: java.lang.ModuleLayer#defineModules
---

# defineModules()

```java
public static ModuleLayer.Controller defineModules(java.lang.module.Configuration configuration, java.util.List<java.lang.ModuleLayer> parentLayers, java.util.function.Function<java.lang.String, java.lang.ClassLoader> classLoaderFunction)
public ModuleLayer defineModules(java.lang.module.Configuration configuration, java.util.function.Function<java.lang.String, java.lang.ClassLoader> classLoaderFunction)
```

## 描述

`ModuleLayer` 的 **`defineModules`** 把给定 `Configuration` 里的模块定义到 Java 虚拟机，是建层方法中最灵活的一个：由调用方提供“模块名到类加载器”的映射函数。创建层会告知虚拟机这些模块里可以加载哪些类，让虚拟机知道每个类属于哪个模块。

两个重载的关系：静态重载可以指定多个父层，并返回 `ModuleLayer.Controller` 以便在创建后调整层内模块；实例重载以当前层为唯一的父层，等价于 `ModuleLayer.defineModules(cf, List.of(thisLayer), clf).layer()`。

映射函数配出的类加载器必须遵守模块可读性来委托类加载；这些类加载器应当支持并行（`ClassLoader.registerAsParallelCapable()`），以免装载类时死锁。此外，用这个方法建层的代码要保证：在有人尝试加载类或资源之前，这些类加载器已经准备好从对应模块加载。

## 参数

<dl class="api-list">
<dt><code>configuration</code></dt>
<dd>新层的 <code>Configuration</code>，其中的模块将被定义到虚拟机。</dd>
<dt><code>parentLayers</code></dt>
<dd>静态重载的父层列表，按搜索顺序排列。给定配置的父配置必须与这些层的配置按相同的数量和顺序对应，否则抛 <code>IllegalArgumentException</code>。实例重载隐含 <code>List.of(thisLayer)</code>。</dd>
<dt><code>classLoaderFunction</code></dt>
<dd>模块名到类加载器的映射函数，为配置里的每个模块返回定义它的类加载器。不能返回 <code>null</code> 或平台类加载器；函数自身抛出的错误或运行时异常会原样传给本方法的调用方。</dd>
</dl>

## 返回值

- 静态重载返回一个 `ModuleLayer.Controller`，用来控制新建的层。
- 实例重载返回新建的 `ModuleLayer`，它的父层就是调用该方法的层；等价于 `ModuleLayer.defineModules(cf, List.of(thisLayer), clf).layer()`。

两个重载返回的都是新创建的层或控制器，不是原对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 给定配置的父配置与父层列表不匹配（数量、内容或顺序不对）；实例重载还要求配置只有一个父配置，且该父配置正是本层的配置 | `IllegalArgumentException` |
| 创建失败：两个或更多模块的同一包被映射到同一类加载器；模块被映射到已经定义了同名模块的类加载器；类加载器已经定义了模块中某个包下的类型；配置含名为 `java.base` 的模块或 `java`、`java.*` 包；映射函数返回 `null` 或平台类加载器 | `LayerInstantiationException` |

## 示例

**实例重载：以当前层为父层，使用自定义加载器**

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#defineModules-instance -->
```java
List<String> mapped = new ArrayList<>();
Configuration defineCf = ModuleLayer.boot().configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
ClassLoader custom = new URLClassLoader(new URL[0], ClassLoader.getSystemClassLoader());
ModuleLayer defineLayer = ModuleLayer.boot().defineModules(defineCf, name -> {
    mapped.add(name);
    return custom;
});
System.out.println("映射函数收到模块名: " + mapped.contains("jdk.jcmd"));
// => 映射函数收到模块名: true
System.out.println("模块使用的是自定义加载器: " + (defineLayer.findLoader("jdk.jcmd") == custom));
// => 模块使用的是自定义加载器: true
System.out.println("父层是 boot: " + (defineLayer.parents().get(0) == ModuleLayer.boot()));
// => 父层是 boot: true
```
<!-- /doctest -->

**静态重载：返回 Controller，以及映射函数返回 null 的失败**

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#defineModules-static -->
```java
Configuration staticCf = ModuleLayer.boot().configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
ClassLoader custom2 = new URLClassLoader(new URL[0], ClassLoader.getSystemClassLoader());
ModuleLayer.Controller defineController = ModuleLayer.defineModules(
        staticCf, List.of(ModuleLayer.boot()), name -> custom2);
System.out.println("静态重载返回 Controller: " + (defineController.layer().findLoader("jdk.jcmd") == custom2));
// => 静态重载返回 Controller: true
try {
    ModuleLayer.defineModules(staticCf, List.of(ModuleLayer.boot()), name -> null);
} catch (LayerInstantiationException e) {
    System.out.println("映射返回 null: " + e.getClass().getSimpleName() + " - " + e.getMessage());
// => 映射返回 null: LayerInstantiationException - loader can't be 'null' or the platform class loader
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ModuleLayer#defineModules-Configuration-List-String-ClassLoader, java.lang.ModuleLayer#defineModules-Configuration-String-ClassLoader}}

## 参见

- {{Jref java.lang.ModuleLayer#defineModulesWithOneLoader-Configuration-List-ClassLoader}} —— 省去映射函数：所有模块共用一个由方法创建的类加载器
- {{Jref java.lang.ModuleLayer#defineModulesWithManyLoaders-Configuration-List-ClassLoader}} —— 每个模块各用一个由方法创建的类加载器
- {{Jref java.lang.ModuleLayer#Controller}} —— 静态重载返回的控制器
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员
