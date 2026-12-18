---
title: getPackages()
compat: java.lang.ClassLoader#getPackages
---

# getPackages()

```java
protected Package[] getPackages()
```

## 描述

`ClassLoader` 的 **`getPackages`** 返回由当前类加载器及其祖先加载器定义的所有 `Package` 对象。当前加载器自己的包与祖先的包按包名合并去重（同名时保留本加载器的定义）。

## 返回值

返回 `Package[]` 数组，包含当前加载器及祖先加载器定义的全部包；结果是一个新数组，不返回内部集合本身。

## 示例

**列出当前加载器定义的包**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#getPackages-basic -->
```java
DemoLoader allPkgs = new DemoLoader(null);
allPkgs.definePackagePublic("demo.one", null, null, null, null, null, null, null);
allPkgs.definePackagePublic("demo.two", null, null, null, null, null, null, null);
Package[] packages = allPkgs.getPackagesPublic();
List<String> names = new ArrayList<>();
for (Package p : packages) {
    names.add(p.getName());
}
System.out.println("包含 demo.one：" + names.contains("demo.one") + "，包含 demo.two：" + names.contains("demo.two"));
// => 包含 demo.one：true，包含 demo.two：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#getPackages}}

## 参见

- {{Jref java.lang.ClassLoader#getPackage}} —— 按名字查单个包
- {{Jref java.lang.ClassLoader#definePackage}} —— 定义新包
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
