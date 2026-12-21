---
title: getSpecificationVendor()
compat: java.lang.Package#getSpecificationVendor
---

# getSpecificationVendor()

```java
public String getSpecificationVendor()
```

## 描述

返回**拥有并维护本包所实现规范的组织、供应商或公司名称**。它对应清单里的 `Specification-Vendor` 属性，和规范标题、规范版本号一起构成完整的规范标识。

## 返回值

返回 `String`：已知时是规范供应商的名称；如果类加载器创建包时没有带上该属性，则返回 `null`。它标识的是规范的制定方，不一定与 `getImplementationVendor()`（具体实现的提供方）相同。

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getSpecificationVendor-basic -->
```java
Package withSpec3 = manifestPackage("2.3", false);
System.out.println("清单里的规范供应商: " + withSpec3.getSpecificationVendor());
// => 清单里的规范供应商: 演示组织
System.out.println("没有清单的包: " + annotatedPackage().getSpecificationVendor());
// => 没有清单的包: null
```
<!-- /doctest -->

带清单的包返回清单里的 `Specification-Vendor`；没有清单信息的包返回 `null`。

## 版本兼容性

{{Compat java.lang.Package#getSpecificationVendor}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getSpecificationTitle}} —— 规范标题
- {{Jref java.lang.Package#getSpecificationVersion}} —— 规范版本
- {{Jref java.lang.Package#getImplementationVendor}} —— 实现方的名称
