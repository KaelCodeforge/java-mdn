---
title: getImplementationVersion()
compat: java.lang.Package#getImplementationVersion
---

# getImplementationVersion()

```java
public String getImplementationVersion()
```

## 描述

返回这个包的**实现版本**（implementation version）。它是该实现的供应商随意指定的字符串，运行环境不规定也不期望任何特定语法；因此它只适合与**同一个供应商、同一个包**的其他版本字符串做相等比较，不要按数字大小去比较。信息通常来自清单里的 `Implementation-Version` 属性。

## 返回值

返回 `String`：已知时是供应商给出的实现版本字符串；如果类加载器创建包时没有带上该属性，则返回 `null`。它没有固定格式，既可能是 `1.2.3` 这种点分数字，也可能是带构建信息的长串，取值取决清单内容。

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getImplementationVersion-basic -->
```java
Package impl2 = manifestPackage("2.3", false);
System.out.println("清单里的实现版本: " + impl2.getImplementationVersion());
// => 清单里的实现版本: 9.9.9
System.out.println("没有清单的包: " + annotatedPackage().getImplementationVersion());
// => 没有清单的包: null
```
<!-- /doctest -->

带清单的包原样返回 `Implementation-Version` 的值；没有清单信息的包返回 `null`。

## 版本兼容性

{{Compat java.lang.Package#getImplementationVersion}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getImplementationTitle}} —— 实现标题
- {{Jref java.lang.Package#getImplementationVendor}} —— 实现供应商
- {{Jref java.lang.Package#getSpecificationVersion}} —— 有格式约定、可比较大小的规范版本
