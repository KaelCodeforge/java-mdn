---
title: getSigners()
compat: java.lang.Class#getSigners
---

# getSigners()

```java
public Object[] getSigners()
```

## 描述

返回这个类的**签名者**（signers）。

它用于查看类的代码来源是否经过签名：当一个类从签名的 JAR 等归档里加载时，类加载器会把验证签名的证书链关联到类上，签名者数组里的元素就是这些签名者对象（通常是证书）。由普通类路径目录加载的未签名类、以及基本类型和 `void`，都没有签名者。

## 返回值

返回签名者数组；没有签名者时返回 `null`，不会返回长度为 0 的数组。特别地，表示基本类型或 `void` 的 `Class` 对象一定返回 `null`。

## 示例

**未签名类与基本类型的签名者**

<!-- doctest java/lang/Class/ClassResourceAccess.java#getSigners -->
```java
System.out.println("未签名的应用类返回：" + ClassResourceAccess.class.getSigners());
// => 未签名的应用类返回：null
System.out.println("基本类型返回：" + int.class.getSigners());
// => 基本类型返回：null
System.out.println("void 返回：" + void.class.getSigners());
// => void 返回：null
System.out.println("数组类型返回：" + String[].class.getSigners());
// => 数组类型返回：null
```
<!-- /doctest -->

从类路径加载、未签名的应用类没有签名者，返回 `null`；基本类型、`void` 和数组类型同样返回 `null`。

## 版本兼容性

{{Compat java.lang.Class#getSigners}}

## 参见

- {{Jref java.lang.Class#getProtectionDomain}} —— 代码源、权限与签名信息的完整安全上下文
- {{Jref java.lang.Class#getClassLoader}} —— 加载这个类的类加载器
- [`Class`](../index.md) —— 这个类型的全部成员
