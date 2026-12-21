---
title: newPermissionCollection()
compat: java.util.PropertyPermission#newPermissionCollection
---

# newPermissionCollection()

```java
public PermissionCollection newPermissionCollection()
```

## 描述

`newPermissionCollection()` 返回一个新的 `PermissionCollection` 对象，专门用来存放 `PropertyPermission` 权限。

返回的集合支持按名字的通配规则与动作子集做蕴含检查：向集合中加入若干 `PropertyPermission` 后，调用集合自身的 `implies` 即可判断某个权限是否被其中某一项覆盖。

## 返回值

返回 `PermissionCollection`，一个适合存放 `PropertyPermission` 的新集合。每次调用都会返回一个新的、独立的集合实例，不会共享已经加入的权限。

## 示例

<!-- doctest java/util/PropertyPermission/PropertyPermissionJob083.java#newPermissionCollection-basic -->
```java
PropertyPermission source = new PropertyPermission("java.*", "read,write");
PermissionCollection collection = source.newPermissionCollection();
System.out.println("集合类型: " + collection.getClass().getSimpleName());
// => 集合类型: PropertyPermissionCollection
PropertyPermission javaHomeRead = new PropertyPermission("java.home", "read");
collection.add(javaHomeRead);
System.out.println("加入后 implies(java.home read): " + collection.implies(javaHomeRead));
// => 加入后 implies(java.home read): true
System.out.println("未加入的 user.home: " + collection.implies(new PropertyPermission("user.home", "read")));
// => 未加入的 user.home: false
PermissionCollection another = source.newPermissionCollection();
System.out.println("每次返回新实例: " + (another != collection));
// => 每次返回新实例: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.PropertyPermission#newPermissionCollection}}

## 参见

- {{Jref java.util.PropertyPermission#implies}}：单个权限之间的蕴含判断
- {{Jref java.util.PropertyPermission#PropertyPermission}}：构造要放入集合的权限
- [`PropertyPermission`](../index.md) —— 这个类型的全部成员
