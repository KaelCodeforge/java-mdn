---
title: hashCode()
compat: java.lang.Package#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

返回**由包名计算出的哈希值**，结果与 `getName().hashCode()` 完全相同。它由包名而非包对象身份决定，因此两个名字相同的 `Package` 对象（即使来自不同的类加载器）哈希值也相等。

## 返回值

返回 `int`，等于 `getName().hashCode()`。方法从不抛异常；包名在构造 `Package` 时已经确定且非空，所以不存在空指针问题。

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#hashCode-basic -->
```java
System.out.println("等于包名的 hashCode: " + (lang.hashCode() == lang.getName().hashCode()));
// => 等于包名的 hashCode: true
System.out.println("与字符串 \"java.lang\" 的哈希相等: " + (lang.hashCode() == "java.lang".hashCode()));
// => 与字符串 "java.lang" 的哈希相等: true
Package plain2 = annotatedPackage();
System.out.println("demo.pkg 的哈希等于包名字符串的哈希: " + (plain2.hashCode() == "demo.pkg".hashCode()));
// => demo.pkg 的哈希等于包名字符串的哈希: true
```
<!-- /doctest -->

`Package` 的哈希值只取决于包名：和包名字符串本身的 `hashCode()` 一致。

## 版本兼容性

{{Compat java.lang.Package#hashCode}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getName}} —— 哈希值的来源
- {{Jref java.lang.Package#getPackage}} —— 按名字查找包的静态方法
