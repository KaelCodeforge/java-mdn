---
title: modules()
compat: java.lang.ModuleLayer#modules
---

# modules()

```java
public Set<Module> modules()
```

## 描述

`ModuleLayer` 的 **`modules`** 方法返回本层里的模块集合：一个不可修改的 `Set<Module>`，只包含直接定义在本层的模块，不包含父层的模块。

## 返回值

返回一个可能为空的不可修改 `Set<Module>`。空层返回空集合。对返回的集合做 `add`、`clear` 等修改会抛 `UnsupportedOperationException`。父层的模块不在这个集合里，要找它们用 {{Jref java.lang.ModuleLayer#findModule}}。

## 示例

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#modules -->
```java
ModuleLayer emptyModules = ModuleLayer.empty();
System.out.println("空层的模块数: " + emptyModules.modules().size());
// => 空层的模块数: 0
ModuleLayer bootModules = ModuleLayer.boot();
System.out.println("boot 层含 java.base: " + bootModules.modules().stream().map(Module::getName).anyMatch("java.base"::equals));
// => boot 层含 java.base: true
Configuration modulesCf = bootModules.configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
ModuleLayer modulesLayer = bootModules.defineModulesWithOneLoader(modulesCf, ClassLoader.getSystemClassLoader());
System.out.println("新层的模块: " + modulesLayer.modules().stream().map(Module::getName).sorted().toList());
// => 新层的模块: [jdk.jcmd]
try {
    modulesLayer.modules().clear();
} catch (UnsupportedOperationException e) {
    System.out.println("返回集合不可修改: " + e.getClass().getSimpleName());
// => 返回集合不可修改: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ModuleLayer#modules}}

## 参见

- {{Jref java.lang.ModuleLayer#findModule}} —— 在本层和父层中按名字查找模块
- {{Jref java.lang.ModuleLayer#parents}} —— 父层列表
- {{Jref java.lang.ModuleLayer#toString}} —— 模块名拼成的层描述
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员
