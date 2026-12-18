---
title: toString()
compat: java.lang.Package#toString
---

# toString()

```java
public String toString()
```

## 描述

返回这个包的字符串表示，格式固定为 `"package "` 加上包名；如果该包定义了**规范标题**（specification title），再追加 `", "` 和标题；如果定义了**规范版本**，再追加 `", version "` 和版本号。

- 规范标题为 `null` 或空串时省略标题部分；
- 规范版本为 `null` 或空串时省略版本部分；
- 实现标题、实现版本、供应商都不参与拼接。

所以一个没有清单信息的包（例如普通目录里加载的类），`toString()` 就只有 `"package 包名"`。

## 返回值

返回 `String`，一定以 `"package "` 开头，后面紧跟 `getName()` 的结果；有规范信息时依次附加标题和版本号。

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#toString-basic -->
```java
Package plain = annotatedPackage();
System.out.println("没有规范信息时: " + plain.toString());
// => 没有规范信息时: package demo.pkg
System.out.println("以 \"package \" + 包名开头: " + lang.toString().startsWith("package " + lang.getName()));
// => 以 "package " + 包名开头: true
System.out.println("已知规范标题时附加标题: " + lang.toString().contains(lang.getSpecificationTitle()));
// => 已知规范标题时附加标题: true
System.out.println("已知规范版本时附加版本号: " + lang.toString().contains(lang.getSpecificationVersion()));
// => 已知规范版本时附加版本号: true
```
<!-- /doctest -->

没有清单时只输出 `package` 加包名；有规范信息的包（如运行时自身的包）会在后面依次附加标题和版本号。

## 版本兼容性

{{Compat java.lang.Package#toString}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getName}} —— 只取包名本身
- {{Jref java.lang.Package#getSpecificationTitle}} —— `toString()` 中标题部分的来源
- {{Jref java.lang.Package#getSpecificationVersion}} —— `toString()` 中版本部分的来源
