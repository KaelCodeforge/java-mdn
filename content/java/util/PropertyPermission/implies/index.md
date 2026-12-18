---
title: implies()
compat: java.util.PropertyPermission#implies
---

# implies()

```java
public boolean implies(java.security.Permission permission)
```

## 描述

`implies()` 检查本 `PropertyPermission` 是否「蕴含」指定的权限。更具体地说，只有同时满足以下三个条件才返回 `true`：

- `permission` 是 `PropertyPermission` 的实例；
- `permission` 的动作是本对象动作的子集；
- `permission` 的名字被本对象的名字蕴含（例如 `"java.*"` 蕴含 `"java.home"`）。

名字的蕴含遵循通配规则：`"*"` 蕴含任意属性名；`"java.*"` 蕴含 `"java.home"`、`"java.util.*"` 等以 `"java."` 开头的名字，但不蕴含不带点的父名 `"java"`，也不蕴含 `"javax.home"`；不带通配符的名字不能蕴含带通配符的名字。动作按位比较，`read,write` 蕴含 `read`，反过来不成立。

## 参数

<dl class="api-list">
<dt><code>permission</code></dt>
<dd>要检查是否被本权限蕴含的权限。</dd>
</dl>

## 返回值

返回 `boolean`。指定的权限被本对象蕴含时返回 `true`，否则返回 `false`。`permission` 为 `null` 或不是 `PropertyPermission`（例如其他类型的权限）时返回 `false`，不会抛出异常。

## 示例

**动作子集判断**

<!-- doctest java/util/PropertyPermission/PropertyPermissionJob083.java#implies-actions -->
```java
PropertyPermission rw = new PropertyPermission("java.home", "read,write");
PropertyPermission r = new PropertyPermission("java.home", "read");
PropertyPermission w = new PropertyPermission("java.home", "write");
System.out.println("read,write 蕴含 read: " + rw.implies(r));
// => read,write 蕴含 read: true
System.out.println("read 不蕴含 write: " + r.implies(w));
// => read 不蕴含 write: false
System.out.println("read 蕴含 read: " + r.implies(r));
// => read 蕴含 read: true
System.out.println("非 PropertyPermission 返回 false: " + rw.implies(new RuntimePermission("exitVM")));
// => 非 PropertyPermission 返回 false: false
```
<!-- /doctest -->

**通配符名字判断**

<!-- doctest java/util/PropertyPermission/PropertyPermissionJob083.java#implies-wildcard -->
```java
PropertyPermission all = new PropertyPermission("*", "read");
PropertyPermission javaWildcard = new PropertyPermission("java.*", "read");
PropertyPermission javaHome = new PropertyPermission("java.home", "read");
PropertyPermission javaUtil = new PropertyPermission("java.util.*", "read");
PropertyPermission javaxHome = new PropertyPermission("javax.home", "read");
System.out.println("\"*\" 蕴含 java.home: " + all.implies(javaHome));
// => "*" 蕴含 java.home: true
System.out.println("\"java.*\" 蕴含 java.home: " + javaWildcard.implies(javaHome));
// => "java.*" 蕴含 java.home: true
System.out.println("\"java.*\" 蕴含 java.util.*: " + javaWildcard.implies(javaUtil));
// => "java.*" 蕴含 java.util.*: true
System.out.println("\"java.*\" 不蕴含 javax.home: " + javaWildcard.implies(javaxHome));
// => "java.*" 不蕴含 javax.home: false
System.out.println("\"java.home\" 不蕴含通配符 \"java.*\": " + javaHome.implies(javaWildcard));
// => "java.home" 不蕴含通配符 "java.*": false
System.out.println("\"java.*\" 不蕴含 \"java\": " + javaWildcard.implies(new PropertyPermission("java", "read")));
// => "java.*" 不蕴含 "java": false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.PropertyPermission#implies}}

## 参见

- {{Jref java.util.PropertyPermission#equals}}：判断两个权限是否完全相同
- {{Jref java.util.PropertyPermission#getActions}}：查看权限包含的动作
- {{Jref java.util.PropertyPermission#newPermissionCollection}}：存放多个权限并做蕴含检查的集合
- [`PropertyPermission`](../index.md) —— 这个类型的全部成员
