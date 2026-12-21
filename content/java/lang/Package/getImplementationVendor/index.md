---
title: getImplementationVendor()
compat: java.lang.Package#getImplementationVendor
---

# getImplementationVendor()

```java
public String getImplementationVendor()
```

## 描述

返回提供这份实现的**组织、供应商或公司名称**。它对应清单里的 `Implementation-Vendor` 属性，和实现标题、实现版本一起标识具体的实现。

## 返回值

返回 `String`：已知时是提供实现的供应商名称；如果类加载器创建包时没有带上该属性，则返回 `null`。信息内容由供应商决定，可能和 `getSpecificationVendor()`（规范的所有者）不同，也可能相同。

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getImplementationVendor-basic -->
```java
Package impl3 = manifestPackage("2.3", false);
System.out.println("清单里的实现供应商: " + impl3.getImplementationVendor());
// => 清单里的实现供应商: 演示厂商
System.out.println("没有清单的包: " + annotatedPackage().getImplementationVendor());
// => 没有清单的包: null
```
<!-- /doctest -->

带清单的包返回清单里的 `Implementation-Vendor`；没有清单信息的包返回 `null`。

## 版本兼容性

{{Compat java.lang.Package#getImplementationVendor}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getImplementationTitle}} —— 实现标题
- {{Jref java.lang.Package#getImplementationVersion}} —— 实现版本
- {{Jref java.lang.Package#getSpecificationVendor}} —— 规范供应商
