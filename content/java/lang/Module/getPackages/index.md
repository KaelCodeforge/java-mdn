---
title: getPackages()
compat: java.lang.Module#getPackages
generated: true
---

# getPackages()

`Module` 的 `getPackages` 是实例方法，不接收参数，返回 `Set<String>`。

```java
public Set<String> getPackages()
```

> 规范原文：Returns the set of package names for the packages in this module. For named modules, the returned set contains an element for each package in the module. For unnamed modules, the returned set contains an element for each package that defined in the unnamed module

## 返回值

the set of the package names of the packages in this module

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#getPackages}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addOpens}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员