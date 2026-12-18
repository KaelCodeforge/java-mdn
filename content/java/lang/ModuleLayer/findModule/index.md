---
title: findModule()
compat: java.lang.ModuleLayer#findModule
---

# findModule()

```java
public Optional<Module> findModule(String name)
```

## 描述

`ModuleLayer` 的 **`findModule`** 方法按名字查找模块：先在本层里找，找不到再搜索父层。在父层里查找等价于按搜索顺序对每个父层调用 `findModule`，直到找到模块或所有父层都搜完；在层构成的树里，这相当于深度优先搜索。

子层能找到父层的模块，反过来父层看不到子层里的模块。空层没有父层，对任何名字都返回空 `Optional`。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要查找的模块名。</dd>
</dl>

## 返回值

返回一个 `Optional<Module>`：找到时包含本层或某个父层里该名字的模块（模块的 `getLayer()` 告诉你它属于哪一层）；本层及所有父层都没有这个模块时返回 `Optional.empty()`。`name` 为 `null` 时抛 `NullPointerException`。

## 示例

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#findModule -->
```java
ModuleLayer findBoot = ModuleLayer.boot();
Module base = findBoot.findModule("java.base").get();
System.out.println("找到 java.base: " + base.getName() + "，属于 boot 层: " + (base.getLayer() == findBoot));
// => 找到 java.base: java.base，属于 boot 层: true
System.out.println("找不到时返回空 Optional: " + findBoot.findModule("no.such.module"));
// => 找不到时返回空 Optional: Optional.empty
Configuration findModuleCf = findBoot.configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
ModuleLayer findModuleLayer = findBoot.defineModulesWithOneLoader(findModuleCf, ClassLoader.getSystemClassLoader());
Module foundJcmd = findModuleLayer.findModule("jdk.jcmd").get();
System.out.println("本层的模块: " + foundJcmd.getName() + "，属于新层: " + (foundJcmd.getLayer() == findModuleLayer));
// => 本层的模块: jdk.jcmd，属于新层: true
System.out.println("父层的模块也能找到: " + (findModuleLayer.findModule("java.base").get().getLayer() == findBoot));
// => 父层的模块也能找到: true
System.out.println("boot 层找不到子层的模块: " + findBoot.findModule("jdk.jcmd"));
// => boot 层找不到子层的模块: Optional.empty
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ModuleLayer#findModule}}

## 参见

- {{Jref java.lang.ModuleLayer#modules}} —— 本层所有模块
- {{Jref java.lang.ModuleLayer#findLoader}} —— 直接取模块对应的类加载器
- {{Jref java.lang.ModuleLayer#parents}} —— 搜索顺序里的父层
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员
