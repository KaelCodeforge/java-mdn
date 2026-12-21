---
title: equals()
compat: java.util.PropertyPermission#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`equals()` 检查两个 `PropertyPermission` 是否相等：要求参数也是一个 `PropertyPermission`，并且与本对象具有相同的属性名和相同的动作集合。

比较依据是属性名和动作掩码，因此动作串的大小写与书写顺序不影响判断：`"read,write"` 与 `"write,read"` 两个权限彼此相等。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>用来与本对象比较是否相等的对象。</dd>
</dl>

## 返回值

返回 `boolean`。当 `object` 是 `PropertyPermission`，且属性名相同、动作集合相同时返回 `true`；以下情况返回 `false`：

- `object` 为 `null`；
- `object` 不是 `PropertyPermission`（包括其他类型的权限）；
- 属性名不同；
- 动作集合不同（例如一个只有 `read`，另一个有 `read,write`）。

与自身比较总是返回 `true`。

## 示例

<!-- doctest java/util/PropertyPermission/PropertyPermissionJob083.java#equals-basic -->
```java
PropertyPermission a = new PropertyPermission("java.home", "read");
PropertyPermission b = new PropertyPermission("java.home", "READ");
PropertyPermission c = new PropertyPermission("java.home", "read,write");
PropertyPermission d = new PropertyPermission("user.home", "read");
System.out.println("同类同权限: " + a.equals(b));
// => 同类同权限: true
System.out.println("动作不同: " + a.equals(c));
// => 动作不同: false
System.out.println("名字不同: " + a.equals(d));
// => 名字不同: false
System.out.println("与自身: " + a.equals(a));
// => 与自身: true
System.out.println("与 null: " + a.equals(null));
// => 与 null: false
System.out.println("与不同类: " + a.equals("java.home"));
// => 与不同类: false
PropertyPermission order1 = new PropertyPermission("os.name", "read,write");
PropertyPermission order2 = new PropertyPermission("os.name", "write,read");
System.out.println("动作顺序不同但集合相同: " + order1.equals(order2));
// => 动作顺序不同但集合相同: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.PropertyPermission#equals}}

## 参见

- {{Jref java.util.PropertyPermission#hashCode}}：与 `equals` 配套的哈希码约定
- {{Jref java.util.PropertyPermission#getActions}}：动作集合的规范化字符串
- {{Jref java.util.PropertyPermission#implies}}：判断覆盖关系而不是相等
- [`PropertyPermission`](../index.md) —— 这个类型的全部成员
