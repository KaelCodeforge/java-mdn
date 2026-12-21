---
title: Module
compat: java.lang.Module
---

# Module

**`Module`** 是运行期的模块对象：要么是**命名模块**（有名字，由虚拟机在定义模块图、创建模块层时构造），要么是**未命名模块**（没有名字，每个类加载器一个）。它提供模块名、描述符、类加载器、所在层、包集合，以及读取、导出、开放与服务依赖的查询和运行期调整。

## 描述

```java
public final class Module implements java.lang.reflect.AnnotatedElement
```

`Module` 表示一个运行期模块，它要么是**命名模块**（named module），要么是**未命名模块**（unnamed module），分两种：

| 种类 | 有没有名字 | 怎么来的 |
|---|---|---|
| 命名模块 | 有，如 `java.base` | 虚拟机在定义模块图、创建模块层时构造 |
| 未命名模块 | 没有 | 每个 `ClassLoader` 一个，通过 `ClassLoader.getUnnamedModule()` 获取；不属于任何命名模块的类型都属于其定义类加载器的未命名模块 |

本类方法的参数和返回值里的**包名**，都是《Java 语言规范》6.5.3 节定义的完全限定名，例如 `"java.lang"`。除非另行说明，向本类的方法传入 `null` 参数都会抛 `NullPointerException`。

### 如何取得 Module

每个类都归属于一个模块：`Class.getModule()` 返回它所在的 `Module`。也可以用 {{Jref java.lang.ModuleLayer#findModule}} 在模块层里按名字查找命名模块。引导层里的 `java.base` 对应 `Object.class.getModule()`。

<!-- doctest java/lang/Module/ModuleJob051Queries.java#class-overview -->
```java
Module unnamed = ModuleJob051Queries.class.getModule();
Module base = Object.class.getModule();
System.out.println("当前类所在的模块 isNamed: " + unnamed.isNamed());
// => 当前类所在的模块 isNamed: false
System.out.println("Object 所在的模块名: " + base.getName());
// => Object 所在的模块名: java.base
System.out.println("Module 实现了 AnnotatedElement: " + (base instanceof AnnotatedElement));
// => Module 实现了 AnnotatedElement: true
System.out.println("java.lang 在 java.base 里: " + base.getPackages().contains("java.lang"));
// => java.lang 在 java.base 里: true
```
<!-- /doctest -->

### 查询模块信息

| 方法 | 返回什么 |
|---|---|
| {{Jref java.lang.Module#isNamed}} | 是否为命名模块 |
| {{Jref java.lang.Module#getName}} | 模块名；未命名模块返回 `null` |
| {{Jref java.lang.Module#getDescriptor}} | 模块描述符 `ModuleDescriptor`；未命名模块返回 `null` |
| {{Jref java.lang.Module#getLayer}} | 所在模块层 `ModuleLayer`；未命名模块或不在层里时返回 `null` |
| {{Jref java.lang.Module#getClassLoader}} | 类加载器；引导类加载器用 `null` 表示 |
| {{Jref java.lang.Module#getPackages}} | 模块里的包名集合 |
| {{Jref java.lang.Module#toString}} | `"module " + 模块名` 或 `"unnamed module @" + 标识` |

### 读取、导出、开放与服务依赖

模块之间的关系可以查询：

| 方法 | 判断什么 |
|---|---|
| {{Jref java.lang.Module#canRead}} | 本模块是否读取给定模块 |
| {{Jref java.lang.Module#isExported-String}} / {{Jref java.lang.Module#isExported-String-Module}} | 本模块是否（无条件或至少对某模块）导出某个包 |
| {{Jref java.lang.Module#isOpen-String}} / {{Jref java.lang.Module#isOpen-String-Module}} | 本模块是否（无条件或至少对某模块）开放某个包 |
| {{Jref java.lang.Module#canUse}} | 本模块是否依赖某个服务类型 |

也可以在运行期**调整**这些关系：

| 方法 | 作用 |
|---|---|
| {{Jref java.lang.Module#addReads}} | 让本模块读取给定模块 |
| {{Jref java.lang.Module#addExports}} | 把本模块的包导出给给定模块 |
| {{Jref java.lang.Module#addOpens}} | 把本模块的包开放给给定模块 |
| {{Jref java.lang.Module#addUses}} | 增加对某个服务类型的依赖 |

这些 `add*` 方法只能在**调用方模块就是本模块**时修改命名模块，否则抛 `IllegalCallerException`；在未命名模块上调用是空操作，并返回模块本身。它们通常由框架或模块层控制器（`ModuleLayer.Controller`）调用，而不是普通业务代码。

### 注解、资源与本机访问

`Module` 实现了 `java.lang.reflect.AnnotatedElement`：{{Jref java.lang.Module#getAnnotation}}、{{Jref java.lang.Module#getAnnotations}}、{{Jref java.lang.Module#getDeclaredAnnotations}} 读取的是模块声明（`module-info`）上的**声明注解**，在未命名模块上分别返回 `null` 或空数组。

{{Jref java.lang.Module#getResourceAsStream}} 从本模块读取资源，并遵守命名模块的资源封装规则；{{Jref java.lang.Module#isNativeAccessEnabled}} 反映本模块是否被允许访问受限方法（需要本机访问权限的方法）。

{{Members java.lang.Module}}

## 版本兼容性

下面的表列出 `Module` 自身及其全部成员的兼容情况：

{{Compat java.lang.Module}}

{{MemberCompat java.lang.Module}}

## 参见

- [`ModuleLayer`](../ModuleLayer/index.md) —— 包含命名模块的模块层
- [`ClassLoader`](../ClassLoader/index.md) —— 每个类加载器有一个未命名模块
- [`IllegalCallerException`](../IllegalCallerException/index.md) —— 非本模块调用 `add*` 方法时抛出的异常
- [`java.lang`](../index.md) —— 本包全部类型
