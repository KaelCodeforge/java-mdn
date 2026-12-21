---
title: PropertyPermission(...)
compat: java.util.PropertyPermission#PropertyPermission
---

# PropertyPermission(...)

```java
public PropertyPermission(String name, String actions)
```

## 描述

`PropertyPermission(...)` 构造器创建一个系统属性权限：`name` 指定系统属性的名字（可以带 `*` 通配符），`actions` 指定授予的 `read`、`write` 动作。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>系统属性的名字，例如 <code>"java.home"</code>、<code>"os.name"</code>；可以是末尾带 <code>.</code> 的通配符（如 <code>"java.*"</code>）或单独的 <code>"*"</code>。不能为 <code>null</code> 或空字符串。</dd>
<dt><code>actions</code></dt>
<dd>授予的动作列表，以逗号分隔的关键字，合法值为 <code>"read"</code> 与 <code>"write"</code>，不区分大小写。至少包含一个合法动作。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `name` 为 `null` | `NullPointerException` |
| `name` 为空字符串 | `IllegalArgumentException` |
| `actions` 为 `null`、空字符串或包含 `read`、`write` 之外的关键字 | `IllegalArgumentException` |

## 示例

**合法的权限**

<!-- doctest java/util/PropertyPermission/PropertyPermissionJob083.java#PropertyPermission-constructor -->
```java
PropertyPermission read = new PropertyPermission("java.home", "read");
System.out.println("name=" + read.getName() + ", actions=" + read.getActions());
// => name=java.home, actions=read
PropertyPermission rw = new PropertyPermission("os.name", "READ, Write");
System.out.println("大小写与顺序无关: " + rw.getActions());
// => 大小写与顺序无关: read,write
PropertyPermission wildcard = new PropertyPermission("java.*", "read,write");
System.out.println("通配符名字: " + wildcard.getName() + " -> " + wildcard.getActions());
// => 通配符名字: java.* -> read,write
```
<!-- /doctest -->

动作关键字不区分大小写，书写顺序也不影响解析结果，`getActions` 会给出规范化的 `"read,write"`。

**非法参数**

<!-- doctest java/util/PropertyPermission/PropertyPermissionJob083.java#PropertyPermission-constructor-errors -->
```java
try {
    new PropertyPermission(null, "read");
} catch (NullPointerException e) {
    System.out.println("name 为 null: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => name 为 null: NullPointerException: name can't be null
}
try {
    new PropertyPermission("", "read");
} catch (IllegalArgumentException e) {
    System.out.println("name 为空: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => name 为空: IllegalArgumentException: name can't be empty
}
try {
    new PropertyPermission("java.home", "execute");
} catch (IllegalArgumentException e) {
    System.out.println("actions 非法: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => actions 非法: IllegalArgumentException: invalid permission: execute
}
try {
    new PropertyPermission("java.home", "");
} catch (IllegalArgumentException e) {
    System.out.println("actions 为空: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => actions 为空: IllegalArgumentException: invalid actions mask
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.PropertyPermission#PropertyPermission}}

## 参见

- {{Jref java.util.PropertyPermission#getActions}}：查看规范化后的动作串
- {{Jref java.util.PropertyPermission#implies}}：用构造出的权限判断覆盖关系
- [`PropertyPermission`](../index.md) —— 这个类型的全部成员
