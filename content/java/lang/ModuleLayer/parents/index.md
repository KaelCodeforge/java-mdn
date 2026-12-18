---
title: parents()
compat: java.lang.ModuleLayer#parents
---

# parents()

```java
public List<ModuleLayer> parents()
```

## 描述

`ModuleLayer` 的 **`parents`** 方法返回本层的父层列表：一个按搜索顺序排列的不可修改 `List<ModuleLayer>`。查找模块和类加载器时，父层就按这个顺序依次搜索。

空层没有父层，返回空列表；用实例方法（如 {{Jref java.lang.ModuleLayer#defineModulesWithOneLoader-Configuration-ClassLoader}}）创建的层只有一个父层，就是调用该方法的层；静态建层方法可以指定多个父层。

## 返回值

返回一个可能为空的不可修改 `List<ModuleLayer>`，修改返回的列表会抛 `UnsupportedOperationException`。

## 示例

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#parents -->
```java
ModuleLayer emptyParents = ModuleLayer.empty();
System.out.println("空层的父层数: " + emptyParents.parents().size());
// => 空层的父层数: 0
ModuleLayer bootParents = ModuleLayer.boot();
System.out.println("boot 层的父层是空层: " + (bootParents.parents().get(0) == emptyParents));
// => boot 层的父层是空层: true
Configuration parentsCf = bootParents.configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
ModuleLayer parentsLayer = bootParents.defineModulesWithOneLoader(parentsCf, ClassLoader.getSystemClassLoader());
System.out.println("新层只有 boot 一个父层: " + (parentsLayer.parents().size() == 1 && parentsLayer.parents().get(0) == bootParents));
// => 新层只有 boot 一个父层: true
try {
    parentsLayer.parents().add(bootParents);
} catch (UnsupportedOperationException e) {
    System.out.println("返回列表不可修改: " + e.getClass().getSimpleName());
// => 返回列表不可修改: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ModuleLayer#parents}}

## 参见

- {{Jref java.lang.ModuleLayer#empty}} —— 没有父层的空层
- {{Jref java.lang.ModuleLayer#findModule}} —— 按搜索顺序在父层中查找
- {{Jref java.lang.ModuleLayer#modules}} —— 本层自己的模块
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员
