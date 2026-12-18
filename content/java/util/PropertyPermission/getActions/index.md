---
title: getActions()
compat: java.util.PropertyPermission#getActions
---

# getActions()

```java
public String getActions()
```

## 描述

`getActions()` 返回动作的「规范字符串表示」：只包含本权限实际拥有的动作，并始终按 `read`、`write` 的固定顺序排列。

例如，同时允许读取和写入的 `PropertyPermission`，调用 `getActions` 会返回 `"read,write"`；即使构造时传入的是 `"write,read"`，结果也一样。动作名一律小写。

## 返回值

返回 `String`，本权限的动作的规范字符串表示：

- 只有读取权限时为 `"read"`；
- 只有写入权限时为 `"write"`；
- 同时拥有两种权限时为 `"read,write"`。

## 示例

<!-- doctest java/util/PropertyPermission/PropertyPermissionJob083.java#getActions-canonical -->
```java
PropertyPermission write = new PropertyPermission("user.name", "write");
System.out.println("只写: " + write.getActions());
// => 只写: write
PropertyPermission read = new PropertyPermission("user.name", "read");
System.out.println("只读: " + read.getActions());
// => 只读: read
PropertyPermission both = new PropertyPermission("user.name", "write,read");
System.out.println("读写: " + both.getActions());
// => 读写: read,write
PropertyPermission upper = new PropertyPermission("user.name", "WRITE,READ");
System.out.println("大写输入: " + upper.getActions());
// => 大写输入: read,write
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.PropertyPermission#getActions}}

## 参见

- {{Jref java.util.PropertyPermission#PropertyPermission}}：构造时传入的 `actions` 字符串
- {{Jref java.util.PropertyPermission#implies}}：按动作子集判断覆盖关系
- [`PropertyPermission`](../index.md) —— 这个类型的全部成员
