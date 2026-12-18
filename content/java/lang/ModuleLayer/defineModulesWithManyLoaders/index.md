---
title: defineModulesWithManyLoaders()
compat: java.lang.ModuleLayer#defineModulesWithManyLoaders
---

# defineModulesWithManyLoaders()

```java
public ModuleLayer defineModulesWithManyLoaders(java.lang.module.Configuration configuration, ClassLoader parentLoader)
public static ModuleLayer.Controller defineModulesWithManyLoaders(java.lang.module.Configuration configuration, java.util.List<java.lang.ModuleLayer> parentLayers, ClassLoader parentLoader)
```

## 描述

`ModuleLayer` 的 **`defineModulesWithManyLoaders`** 把给定 `Configuration` 里的模块定义到 Java 虚拟机，并为**每个模块各创建一个 `ClassLoader`**，把这些模块分别定义到各自的类加载器里；每个新建类加载器的父加载器都是传入的 `parentLoader`。

两个重载的关系：实例重载以当前层为唯一的父层，等价于 `ModuleLayer.defineModulesWithManyLoaders(configuration, List.of(thisLayer), parentLoader).layer()`；静态重载可以指定多个父层，并返回 `ModuleLayer.Controller`。

这些类加载器从模块装载类时实现**直接委托**：`loadClass` 根据类的包名把它映射到模块，再委托给拥有该模块的类加载器，找不到就抛 `ClassNotFoundException`；类不属于任何模块时委托给父加载器。查找资源（`getResource`、`getResources` 等）时，先在类加载器所对应的模块里查找，再搜索父加载器。

## 参数

<dl class="api-list">
<dt><code>configuration</code></dt>
<dd>新层的 <code>Configuration</code>，其中的模块将被定义到虚拟机。</dd>
<dt><code>parentLoader</code></dt>
<dd>本方法创建的每个类加载器的父加载器；传 <code>null</code> 表示引导类加载器。</dd>
<dt><code>parentLayers</code></dt>
<dd>静态重载的父层列表，按搜索顺序排列。给定配置的父配置必须与这些层的配置按相同的数量和顺序对应，否则抛 <code>IllegalArgumentException</code>。实例重载隐含 <code>List.of(thisLayer)</code>。</dd>
</dl>

## 返回值

- 实例重载返回新建的 `ModuleLayer`，它的父层就是调用该方法的层。
- 静态重载返回一个 `ModuleLayer.Controller`，用来控制新建的层。

返回的都是新创建的对象，不是原对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 给定配置的父配置与父层列表不匹配（数量、内容或顺序不对）；实例重载还要求配置只有一个父配置，且该父配置正是本层的配置 | `IllegalArgumentException` |
| 配置含名为 `java.base` 的模块，或某个模块含名为 `java` 或以 `java.` 开头的包 | `LayerInstantiationException` |

## 示例

**实例重载：每个模块各自一个加载器**

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#defineModulesWithManyLoaders-instance -->
```java
Configuration manyCf = ModuleLayer.boot().configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd", "jdk.internal.vm.ci"));
ModuleLayer manyLayer = ModuleLayer.boot().defineModulesWithManyLoaders(manyCf, ClassLoader.getSystemClassLoader());
System.out.println("层内模块: " + manyLayer.modules().stream().map(Module::getName).sorted().toList());
// => 层内模块: [jdk.internal.vm.ci, jdk.jcmd]
System.out.println("每个模块各自的加载器: " + (manyLayer.findLoader("jdk.jcmd") != manyLayer.findLoader("jdk.internal.vm.ci")));
// => 每个模块各自的加载器: true
System.out.println("加载器父级是系统加载器: " + (manyLayer.findLoader("jdk.jcmd").getParent() == ClassLoader.getSystemClassLoader()));
// => 加载器父级是系统加载器: true
```
<!-- /doctest -->

**静态重载：返回 Controller 与父配置不匹配**

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#defineModulesWithManyLoaders-static -->
```java
Configuration manyStaticCf = ModuleLayer.boot().configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
ModuleLayer.Controller manyController = ModuleLayer.defineModulesWithManyLoaders(
        manyStaticCf, List.of(ModuleLayer.boot()), ClassLoader.getSystemClassLoader());
System.out.println("静态重载返回 Controller: " + (manyController.layer().findModule("jdk.jcmd").isPresent()));
// => 静态重载返回 Controller: true
try {
    ModuleLayer.empty().defineModulesWithManyLoaders(manyStaticCf, null);
} catch (IllegalArgumentException e) {
    System.out.println("父配置不匹配: " + e.getClass().getSimpleName() + " - " + e.getMessage());
// => 父配置不匹配: IllegalArgumentException - Parent of configuration != configuration of this Layer
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ModuleLayer#defineModulesWithManyLoaders-Configuration-ClassLoader, java.lang.ModuleLayer#defineModulesWithManyLoaders-Configuration-List-ClassLoader}}

## 参见

- {{Jref java.lang.ModuleLayer#defineModulesWithOneLoader-Configuration-List-ClassLoader}} —— 所有模块共用一个类加载器
- {{Jref java.lang.ModuleLayer#defineModules-Configuration-List-String-ClassLoader}} —— 自定义模块到加载器的映射
- {{Jref java.lang.ModuleLayer#findLoader}} —— 查询某个模块被定义到哪个加载器
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员
