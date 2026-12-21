---
title: getImplementationTitle()
compat: java.lang.Package#getImplementationTitle
---

# getImplementationTitle()

```java
public String getImplementationTitle()
```

## 描述

返回这个包的**实现标题**（implementation title），即提供这份实现的软件或运行环境的名称。实现标题、实现版本和实现供应商一起标识具体的实现，内容由供应商自行决定，通常来自清单里的 `Implementation-Title` 属性。

## 返回值

返回 `String`：已知时是实现标题；如果类加载器创建包时没有带上该属性，则返回 `null`。与 `getSpecificationTitle()` 不同，它描述的是具体实现而不是它所遵循的规范。

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getImplementationTitle-basic -->
```java
Package impl = manifestPackage("2.3", false);
System.out.println("清单里的实现标题: " + impl.getImplementationTitle());
// => 清单里的实现标题: 演示实现
System.out.println("没有清单的包: " + annotatedPackage().getImplementationTitle());
// => 没有清单的包: null
```
<!-- /doctest -->

带清单的包返回清单里的 `Implementation-Title`；没有清单信息的包返回 `null`。

## 版本兼容性

{{Compat java.lang.Package#getImplementationTitle}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getImplementationVersion}} —— 实现版本
- {{Jref java.lang.Package#getImplementationVendor}} —— 实现供应商
- {{Jref java.lang.Package#getSpecificationTitle}} —— 所实现规范的标题
