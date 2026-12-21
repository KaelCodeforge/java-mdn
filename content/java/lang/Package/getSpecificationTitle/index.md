---
title: getSpecificationTitle()
compat: java.lang.Package#getSpecificationTitle
---

# getSpecificationTitle()

```java
public String getSpecificationTitle()
```

## 描述

返回本包所实现的**规范的标题**（specification title）。规范标题、规范版本号和规范供应商一起标识这个包遵循的是哪一份规范；这些信息通常取自类加载时随类分发的清单（manifest）里的 `Specification-Title` 属性。

## 返回值

返回 `String`：已知时是规范标题；如果类加载器创建这个 `Package` 时没有带上该属性（例如从没有清单的普通目录加载的类），则返回 `null`。它和 `getImplementationTitle()` 描述的不是一回事：前者是“实现了哪份规范”，后者是“由哪个实现提供”。

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getSpecificationTitle-basic -->
```java
Package withSpec = manifestPackage("2.3", false);
System.out.println("清单里的规范标题: " + withSpec.getSpecificationTitle());
// => 清单里的规范标题: 演示规范
System.out.println("没有清单的包: " + annotatedPackage().getSpecificationTitle());
// => 没有清单的包: null
```
<!-- /doctest -->

带清单的包会返回清单里 `Specification-Title` 的值；没有清单信息的包返回 `null`。

## 版本兼容性

{{Compat java.lang.Package#getSpecificationTitle}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getSpecificationVersion}} —— 规范的版本号
- {{Jref java.lang.Package#getSpecificationVendor}} —— 维护规范的组织
- {{Jref java.lang.Package#getImplementationTitle}} —— 本实现的标题
