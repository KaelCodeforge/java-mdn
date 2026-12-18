---
title: hashCode()
compat: java.util.PropertyPermission#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`hashCode()` 返回本对象的哈希码。使用的哈希码就是权限名字的哈希码，即 `getName().hashCode()`，其中 `getName` 来自父类 `Permission`。

由于只看名字，属性名相同但动作不同的两个权限哈希码相同；这与 `equals` 的约定一致：相等的对象（名字与动作都相同）必然具有相同的哈希码。

## 返回值

返回 `int`，等于 `getName().hashCode()`。

## 示例

<!-- doctest java/util/PropertyPermission/PropertyPermissionJob083.java#hashCode-name -->
```java
PropertyPermission r = new PropertyPermission("java.home", "read");
PropertyPermission w = new PropertyPermission("java.home", "write");
System.out.println("hashCode 等于 getName().hashCode(): " + (r.hashCode() == "java.home".hashCode()));
// => hashCode 等于 getName().hashCode(): true
System.out.println("同名不同动作哈希相同: " + (r.hashCode() == w.hashCode()));
// => 同名不同动作哈希相同: true
System.out.println("但 equals 为 false: " + r.equals(w));
// => 但 equals 为 false: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.PropertyPermission#hashCode}}

## 参见

- {{Jref java.util.PropertyPermission#equals}}：相等性只看名字和动作集合
- {{Jref java.util.PropertyPermission#getActions}}：动作的规范化字符串
- [`PropertyPermission`](../index.md) —— 这个类型的全部成员
