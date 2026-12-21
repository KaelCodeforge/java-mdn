---
title: ModuleLayer
compat: java.lang.ModuleLayer
---

# ModuleLayer

**`ModuleLayer`** 是 Java 虚拟机里的一层模块：它由一张模块图（`Configuration`）和“模块名到 `ClassLoader`”的映射创建，记录这一层包含哪些模块、每个模块由哪个类加载器加载，以及模块之间能否互相读取。

## 描述

```java
public final class ModuleLayer
```

一个模块层从 `Configuration` 里的模块图，以及把每个模块映射到 `ClassLoader` 的函数创建。创建层会告知 Java 虚拟机可以从这些模块加载哪些类，从而让虚拟机知道每个类分别属于哪个模块。

创建层时，会为配置里的每个 `ResolvedModule` 创建一个 `Module` 对象。对每个被解析为可读（`read`）的模块，对应的运行时 `Module` 会读取相应的运行时 `Module`，后者可能在同一层，也可能在某个父层（{{Jref java.lang.ModuleLayer#parents}}）。

### 三种建层方式

| 方法 | 模块与类加载器的关系 | 适用场景 |
|---|---|---|
| {{Jref java.lang.ModuleLayer#defineModulesWithOneLoader-Configuration-List-ClassLoader}} | 创建一个类加载器，所有模块都定义在它里面 | 最简单的自定义层，模块之间可以自由共享包 |
| {{Jref java.lang.ModuleLayer#defineModulesWithManyLoaders-Configuration-List-ClassLoader}} | 每个模块各创建一个类加载器 | 希望模块之间按类加载器隔离 |
| {{Jref java.lang.ModuleLayer#defineModules-Configuration-List-String-ClassLoader}} | 由调用方提供的函数决定每个模块的类加载器 | 高级场景：复用已有类加载器或自定义委托策略 |

这三种方法都有**实例**和**静态**两个变体。实例方法的接收者就是新层的父层；静态方法面向更高级的场景：可以指定多个父层，也可以拿到一个 `ModuleLayer.Controller` 来控制层里的模块（例如在创建后添加读取或导出关系）。需要拿到 `Controller` 时，使用返回 `ModuleLayer.Controller` 的静态重载，再调用它的 `layer()` 取得层本身；另一些静态重载直接返回 `ModuleLayer`。

### 引导层

Java 虚拟机至少有一个非空层：虚拟机启动时创建的**引导层**（{{Jref java.lang.ModuleLayer#boot}}）。引导层包含模块 `java.base`，而且是虚拟机里唯一一个含有 `java.base` 的层。引导层里的模块映射到引导类加载器以及虚拟机内置的其他类加载器。创建额外的层时，引导层常常就是父层。

除引导层之外还有**空层**（{{Jref java.lang.ModuleLayer#empty}}）：它没有任何模块，也没有父层，是引导层的父层。

### 导出与开放

层中的每个 `Module` 都会按其 `ModuleDescriptor` 所描述的方式导出（`isExported`）和开放（`isOpen`）包。**限定导出**（把某个包只导出给一组目标模块，而不是所有模块）在建层时按下面的规则具体化：

- 如果模块 `X` 把包导出给 `Y`，而运行时的模块 `X` 读取模块 `Y`，那么这个包就导出给模块 `Y`（`Y` 可以在同一层，也可以在父层）。
- 如果模块 `X` 把包导出给 `Y`，但运行时的模块 `X` 不读取 `Y`，就按 `findModule` 的方式在层及其父层里查找模块 `Y`：找到就把包导出给找到的那个 `Y` 实例；找不到则忽略这条限定导出。

限定开放（qualified opens）按与限定导出相同的方式处理。

### 自动模块

与创建 `Configuration` 时一样，建层时自动模块（`ModuleDescriptor.isAutomatic()` 为真的模块）会受到特殊对待：自动模块创建的运行时 `Module` 会读取虚拟机里的每一个未命名 `Module`。

### 建层的步骤

典型流程分三步：先用 `ModuleFinder` 找到模块，再用父层的配置解析出新的 `Configuration`，最后调用某个 `defineModules...` 方法把配置里的模块定义成新层：

```java
ModuleFinder finder = ModuleFinder.of(dir1, dir2, dir3);
ModuleLayer parent = ModuleLayer.boot();
Configuration cf = parent.configuration()
                         .resolve(finder, ModuleFinder.of(), Set.of("myapp"));
ClassLoader scl = ClassLoader.getSystemClassLoader();
ModuleLayer layer = parent.defineModulesWithOneLoader(cf, scl);
Class<?> c = layer.findLoader("myapp").loadClass("app.Main");
```

建层可能因为以下原因失败（抛 `LayerInstantiationException`）：多个模块包含同一个包却被映射到同一个类加载器；模块被映射到已经定义了同名模块的类加载器；类加载器已经定义过模块中某个包下的类型；配置包含名为 `java.base` 的模块，或模块含有 `java` / `java.*` 包；自定义映射返回 `null` 或平台类加载器。用 `defineModules` 创建层不一定具备原子性，失败时可能有部分模块已经定义进虚拟机。

### 空参数约定

除非另行说明，向本类的方法传入 `null` 参数都会抛 `NullPointerException`。

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#class-overview -->
```java
ModuleLayer boot = ModuleLayer.boot();
ModuleLayer empty = ModuleLayer.empty();
System.out.println("boot 层就是 ModuleLayer.boot(): " + (boot == ModuleLayer.boot()));
// => boot 层就是 ModuleLayer.boot(): true
System.out.println("java.base 在 boot 层里: " + boot.findModule("java.base").isPresent());
// => java.base 在 boot 层里: true
System.out.println("boot 层的父层是空层: " + (boot.parents().get(0) == empty));
// => boot 层的父层是空层: true
System.out.println("空层里没有模块: " + empty.modules().isEmpty());
// => 空层里没有模块: true
```
<!-- /doctest -->

{{Members java.lang.ModuleLayer}}

## 版本兼容性

下面的表逐行列出全部成员的兼容情况：

{{Compat java.lang.ModuleLayer}}

{{MemberCompat java.lang.ModuleLayer}}

## 参见

- {{Jref java.lang.ModuleLayer#boot}} —— 虚拟机启动时创建的引导层
- {{Jref java.lang.ModuleLayer#defineModulesWithOneLoader-Configuration-List-ClassLoader}} —— 单类加载器建层
- {{Jref java.lang.ModuleLayer#Controller}} —— 控制层内模块的控制器
- [Module](../Module/index.md) —— 运行时模块，层里的每个模块都是一个 `Module`
- [LayerInstantiationException](../LayerInstantiationException/index.md) —— 建层失败时抛出的异常
- [ClassLoader](../ClassLoader/index.md) —— 模块映射到的类加载器
- [`java.lang`](../index.md) —— 本包全部类型
