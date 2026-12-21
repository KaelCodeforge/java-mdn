---
title: defineModulesWithOneLoader()
compat: java.lang.ModuleLayer#defineModulesWithOneLoader
---

# defineModulesWithOneLoader()

```java
public ModuleLayer defineModulesWithOneLoader(java.lang.module.Configuration configuration, ClassLoader parentLoader)
public static ModuleLayer.Controller defineModulesWithOneLoader(java.lang.module.Configuration configuration, java.util.List<java.lang.ModuleLayer> parentLayers, ClassLoader parentLoader)
```

## 描述

`ModuleLayer` 的 **`defineModulesWithOneLoader`** 把给定 `Configuration` 里的模块定义到 Java 虚拟机，并**只创建一个 `ClassLoader`**，把配置里的所有模块都定义到这个类加载器；它的父加载器是传入的 `parentLoader`。

两个重载的关系：实例重载以当前层为唯一的父层，等价于 `ModuleLayer.defineModulesWithOneLoader(configuration, List.of(thisLayer), parentLoader).layer()`；静态重载可以指定多个父层，并返回 `ModuleLayer.Controller`。

这个类加载器从模块装载类时实现**直接委托**：`loadClass` 用类的包名把它映射到模块，可能是本层（因此定义在同一个类加载器里）的模块，也可能是父层里向本层模块导出的包；随后把加载委托给拥有该模块的类加载器，找不到则抛 `ClassNotFoundException`。类不属于任何模块时委托给父加载器。查找资源（`getResource`、`getResources` 等）时，先在本层所有模块里查找，再搜索父加载器。

把所有模块放进同一个类加载器可能因以下原因失败：

- **包重叠**（overlapping packages）：配置里有两个或更多模块包含同一个包。
- **委托分裂**（split delegation）：要让这个类加载器加载某个包里的类，它需要委托给不止一个类加载器。

此外，配置含名为 `java.base` 的模块，或某个模块含名为 `java` 或以 `java.` 开头的包时，也无法建层。

## 参数

<dl class="api-list">
<dt><code>configuration</code></dt>
<dd>新层的 <code>Configuration</code>，其中的模块将被定义到虚拟机。</dd>
<dt><code>parentLoader</code></dt>
<dd>本方法创建的类加载器的父加载器；传 <code>null</code> 表示引导类加载器。</dd>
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
| 由于上面列出的包重叠、委托分裂、含 `java.base` 模块或 `java`、`java.*` 包等原因，无法把所有模块定义到同一个类加载器 | `LayerInstantiationException` |

## 示例

**实例重载：所有模块共用一个加载器**

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#defineModulesWithOneLoader-instance -->
```java
Configuration oneCf = ModuleLayer.boot().configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd", "jdk.internal.vm.ci"));
ModuleLayer oneLayer = ModuleLayer.boot().defineModulesWithOneLoader(oneCf, ClassLoader.getSystemClassLoader());
System.out.println("层内模块: " + oneLayer.modules().stream().map(Module::getName).sorted().toList());
// => 层内模块: [jdk.internal.vm.ci, jdk.jcmd]
System.out.println("所有模块共用一个加载器: " + (oneLayer.findLoader("jdk.jcmd") == oneLayer.findLoader("jdk.internal.vm.ci")));
// => 所有模块共用一个加载器: true
System.out.println("加载器父级是系统加载器: " + (oneLayer.findLoader("jdk.jcmd").getParent() == ClassLoader.getSystemClassLoader()));
// => 加载器父级是系统加载器: true
```
<!-- /doctest -->

**静态重载：返回 Controller 与父配置不匹配**

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#defineModulesWithOneLoader-static -->
```java
Configuration oneStaticCf = ModuleLayer.boot().configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
ModuleLayer.Controller oneController = ModuleLayer.defineModulesWithOneLoader(
        oneStaticCf, List.of(ModuleLayer.boot()), ClassLoader.getSystemClassLoader());
System.out.println("静态重载返回 Controller: " + (oneController.layer().findModule("jdk.jcmd").isPresent()));
// => 静态重载返回 Controller: true
try {
    ModuleLayer.empty().defineModulesWithOneLoader(oneStaticCf, null);
} catch (IllegalArgumentException e) {
    System.out.println("父配置不匹配: " + e.getClass().getSimpleName() + " - " + e.getMessage());
// => 父配置不匹配: IllegalArgumentException - Parent of configuration != configuration of this Layer
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ModuleLayer#defineModulesWithOneLoader-Configuration-ClassLoader, java.lang.ModuleLayer#defineModulesWithOneLoader-Configuration-List-ClassLoader}}

## 参见

- {{Jref java.lang.ModuleLayer#defineModulesWithManyLoaders-Configuration-List-ClassLoader}} —— 每个模块各自一个类加载器
- {{Jref java.lang.ModuleLayer#defineModules-Configuration-List-String-ClassLoader}} —— 自定义模块到加载器的映射
- {{Jref java.lang.ModuleLayer#findLoader}} —— 查询某个模块被定义到哪个加载器
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员
