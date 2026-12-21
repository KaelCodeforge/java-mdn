---
title: isNamed()
compat: java.lang.Module#isNamed
---

# isNamed()

```java
public boolean isNamed()
```

## 描述

`Module` 的 **`isNamed()`** 判断这个模块是不是命名模块：命名模块有名字，未命名模块没有。

命名模块由虚拟机在定义模块图、创建模块层时构造，名字写在模块声明里；未命名模块每个类加载器一个，没有名字。方法只判断“有没有名字”，不关心模块是否位于某个模块层中（动态模块也是命名模块，但不一定在层里）。

## 返回值

命名模块返回 `true`，未命名模块返回 `false`。

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#isNamed -->
```java
Module unnamed2 = ModuleJob051Queries.class.getModule();
Module base2 = Object.class.getModule();
System.out.println("应用类的模块 isNamed: " + unnamed2.isNamed());
// => 应用类的模块 isNamed: false
System.out.println("java.base 的 isNamed: " + base2.isNamed());
// => java.base 的 isNamed: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#isNamed}}

## 参见

- {{Jref java.lang.Module#getName}} —— 取模块名，未命名模块返回 `null`
- {{Jref java.lang.Module#getDescriptor}} —— 命名模块的模块描述符（未命名模块返回 `null`）
- [`Module`](../index.md) —— 这个类型的全部成员
