---
title: toString()
compat: java.lang.ModuleLayer#toString
---

# toString()

```java
public String toString()
```

## 描述

`ModuleLayer` 的 **`toString`** 方法返回描述这个模块层的字符串：实现上把本层模块的名字用 `", "` 连接起来。

## 返回值

返回描述本层的字符串。空层没有模块，所以返回空字符串 `""`；只有一两个模块的层返回用 `", "` 分隔的模块名字；模块较多时顺序取决于集合迭代顺序，不要依赖它做解析。这个字符串**只包含本层的模块**，不包括父层的模块。

## 示例

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#toString -->
```java
ModuleLayer emptyToString = ModuleLayer.empty();
System.out.println("空层: [" + emptyToString.toString() + "]");
// => 空层: []
Configuration toStringCf = ModuleLayer.boot().configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
ModuleLayer singleLayer = ModuleLayer.boot().defineModulesWithOneLoader(toStringCf, ClassLoader.getSystemClassLoader());
System.out.println("单模块层: " + singleLayer.toString());
// => 单模块层: jdk.jcmd
System.out.println("boot 层的描述包含 java.base: " + ModuleLayer.boot().toString().contains("java.base"));
// => boot 层的描述包含 java.base: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ModuleLayer#toString}}

## 参见

- {{Jref java.lang.ModuleLayer#modules}} —— 本层模块的集合
- {{Jref java.lang.ModuleLayer#empty}} —— `toString()` 为空串的空层
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员
