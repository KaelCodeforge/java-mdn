---
title: getName()
compat: java.lang.Module#getName
---

# getName()

```java
public String getName()
```

## 描述

`Module` 的 **`getName()`** 返回模块名；未命名模块没有名字，返回 `null`。

命名模块的名字来自模块声明，例如 `Object.class.getModule().getName()` 是 `"java.base"`。未命名模块没有名字：每个 `ClassLoader` 都有一个未命名模块（通过 `ClassLoader.getUnnamedModule()` 获取），不属于任何命名模块的类型都属于其定义类加载器的未命名模块。要判断是命名模块还是未命名模块，可以用 {{Jref java.lang.Module#isNamed}}。

## 返回值

返回模块名（`String`）。命名模块返回它的名字；未命名模块返回 `null`，不会返回空字符串。

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#getName -->
```java
Module unnamed3 = ModuleJob051Queries.class.getModule();
Module base3 = Object.class.getModule();
System.out.println("未命名模块 getName: " + unnamed3.getName());
// => 未命名模块 getName: null
System.out.println("java.base getName: " + base3.getName());
// => java.base getName: java.base
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#getName}}

## 参见

- {{Jref java.lang.Module#isNamed}} —— 判断是否为命名模块
- {{Jref java.lang.Module#toString}} —— 模块的字符串表示
- [`Module`](../index.md) —— 这个类型的全部成员
