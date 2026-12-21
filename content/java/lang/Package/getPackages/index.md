---
title: getPackages()
compat: java.lang.Package#getPackages
---

# getPackages()

```java
public static Package[] getPackages()
```

## 描述

返回**调用方类加载器当前已知的全部包**。这些包对应经由该加载器加载、或者能按名字被它访问到的类。如果调用方的类加载器是引导类加载器（某些实现里用 `null` 表示），则只返回由引导类加载器加载的类所对应的包。

## 返回值

返回一个**新建的** `Package` 数组：每次调用都创建新数组，修改它不会影响下一次调用的结果；如果一个包也不知道，返回长度为 0 的数组（不会是 `null`）。数组只包含调用方类加载器自己的包，别的类加载器定义的包不在其中。

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getPackages-basic -->
```java
Package[] packages = Package.getPackages();
boolean hasLang = false;
boolean hasDemo = false;
for (Package p : packages) {
    if ("java.lang".equals(p.getName())) {
        hasLang = true;
    }
    if ("demo.pkg".equals(p.getName())) {
        hasDemo = true;
    }
}
System.out.println("数组非空: " + (packages.length > 0));
// => 数组非空: true
System.out.println("包含 java.lang: " + hasLang);
// => 包含 java.lang: true
System.out.println("包含别的类加载器的 demo.pkg: " + hasDemo);
// => 包含别的类加载器的 demo.pkg: false
System.out.println("每次调用返回新数组: " + (Package.getPackages() != Package.getPackages()));
// => 每次调用返回新数组: true
```
<!-- /doctest -->

当前类加载器能看到运行时自身的包（包括 `java.lang`），但看不到由另一个自定义类加载器定义的 `demo.pkg`；每次调用得到的都是新数组。

## 版本兼容性

{{Compat java.lang.Package#getPackages}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getPackage}} —— 按名字找单个包
- {{Jref java.lang.Package#getName}} —— 遍历数组时取出每个包的名称
