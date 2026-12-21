---
title: getSpecificationVersion()
compat: java.lang.Package#getSpecificationVersion
---

# getSpecificationVersion()

```java
public String getSpecificationVersion()
```

## 描述

返回本包所实现的**规范的版本号**。这个字符串必须是由点号分隔的非负十进制整数序列（允许前导零，例如 `2.0`、`1.2.3`），比较版本字符串时从最高位开始逐段按数值比较。信息通常来自清单的 `Specification-Version` 属性。

## 返回值

返回 `String`：已知时是规范版本号；如果类加载器创建包时没有带上该属性，则返回 `null`。拿到它可以交给 `isCompatibleWith(String)` 判断是否满足某个期望版本。

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getSpecificationVersion-basic -->
```java
Package withSpec2 = manifestPackage("2.3", false);
System.out.println("清单里的规范版本: " + withSpec2.getSpecificationVersion());
// => 清单里的规范版本: 2.3
System.out.println("没有清单的包: " + annotatedPackage().getSpecificationVersion());
// => 没有清单的包: null
```
<!-- /doctest -->

带清单的包返回清单里 `Specification-Version` 的值；没有清单信息的包返回 `null`。

## 版本兼容性

{{Compat java.lang.Package#getSpecificationVersion}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#isCompatibleWith}} —— 用这个版本号与期望版本比较
- {{Jref java.lang.Package#getSpecificationTitle}} —— 规范标题
- {{Jref java.lang.Package#getSpecificationVendor}} —— 规范供应商
