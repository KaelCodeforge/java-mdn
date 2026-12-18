---
title: RuntimePermission(...)
compat: java.lang.RuntimePermission#constructors
---

# RuntimePermission(...)

```java
public RuntimePermission(String name)
public RuntimePermission(String name, String actions)
```

## 描述

`RuntimePermission` 的构造器重载组，共 2 个重载：`RuntimePermission(String name)` 只指定名字，`RuntimePermission(String name, String actions)` 额外接收 `actions` 参数，但 `RuntimePermission` 没有动作列表，`actions` 当前未使用、应当传 `null`。

- `RuntimePermission(String name)`：创建指定名字的 `RuntimePermission`。名字是运行时权限的符号名，例如 `"exitVM"`、`"setFactory"` 等；星号可以出现在名字末尾、跟在 `.` 之后，或者单独出现，表示通配符匹配。
- `RuntimePermission(String name, String actions)`：同样创建指定名字的权限；`actions` 当前未使用，应当传 `null`。

两个构造器都会校验 `name`：为 `null` 抛 `NullPointerException`，为空字符串抛 `IllegalArgumentException`。两个构造器构造出的同名权限在 `equals` 和 `hashCode` 上一致，`getActions()` 返回空字符串 `""`。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>运行时权限的名字（目标名），例如 <code>"exitVM.*"</code>、<code>"setFactory"</code>；不能为 <code>null</code> 或空字符串。</dd>
<dt><code>actions</code></dt>
<dd>应当传 <code>null</code>。运行时权限没有动作列表，这个参数当前未使用。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `name` 为 `null` | `NullPointerException` |
| `name` 为空字符串 | `IllegalArgumentException` |

## 示例

**单参构造器**

<!-- doctest java/lang/RuntimePermission/RuntimePermissionConstructors.java#constructors-name -->
```java
RuntimePermission p = new RuntimePermission("exitVM.*");
System.out.println("getName() -> " + p.getName());
// => getName() -> exitVM.*
System.out.println("getActions() -> [" + p.getActions() + "]");
// => getActions() -> []
System.out.println("implies(exitVM.0) -> " + p.implies(new RuntimePermission("exitVM.0")));
// => implies(exitVM.0) -> true
```
<!-- /doctest -->

**双参构造器（`actions` 传 `null`）**

<!-- doctest java/lang/RuntimePermission/RuntimePermissionConstructors.java#constructors-name-actions -->
```java
RuntimePermission q = new RuntimePermission("setFactory", null);
System.out.println("getName() -> " + q.getName());
// => getName() -> setFactory
System.out.println("getActions() -> [" + q.getActions() + "]");
// => getActions() -> []
System.out.println("与单参构造器相等 -> " + q.equals(new RuntimePermission("setFactory")));
// => 与单参构造器相等 -> true
System.out.println("implies(setFactory) -> " + q.implies(new RuntimePermission("setFactory")));
// => implies(setFactory) -> true
```
<!-- /doctest -->

**`name` 为 `null`**

<!-- doctest java/lang/RuntimePermission/RuntimePermissionConstructors.java#constructors-null-name -->
```java
try {
    new RuntimePermission(null);
} catch (NullPointerException e) {
    System.out.println("单参构造器 name 为 null -> NullPointerException");
// => 单参构造器 name 为 null -> NullPointerException
}
try {
    new RuntimePermission(null, null);
} catch (NullPointerException e) {
    System.out.println("双参构造器 name 为 null -> NullPointerException");
// => 双参构造器 name 为 null -> NullPointerException
}
```
<!-- /doctest -->

**`name` 为空字符串**

<!-- doctest java/lang/RuntimePermission/RuntimePermissionConstructors.java#constructors-empty-name -->
```java
try {
    new RuntimePermission("");
} catch (IllegalArgumentException e) {
    System.out.println("单参构造器 name 为空 -> IllegalArgumentException");
// => 单参构造器 name 为空 -> IllegalArgumentException
}
try {
    new RuntimePermission("", null);
} catch (IllegalArgumentException e) {
    System.out.println("双参构造器 name 为空 -> IllegalArgumentException");
// => 双参构造器 name 为空 -> IllegalArgumentException
}
```
<!-- /doctest -->

**带通配符的名字**

<!-- doctest java/lang/RuntimePermission/RuntimePermissionConstructors.java#constructors-wildcard -->
```java
RuntimePermission wildcard = new RuntimePermission("accessClassInPackage.sun.*");
System.out.println("getName() -> " + wildcard.getName());
// => getName() -> accessClassInPackage.sun.*
System.out.println("implies(accessClassInPackage.sun.misc) -> "
        + wildcard.implies(new RuntimePermission("accessClassInPackage.sun.misc")));
// => implies(accessClassInPackage.sun.misc) -> true
System.out.println("implies(accessClassInPackage.sun) -> "
        + wildcard.implies(new RuntimePermission("accessClassInPackage.sun")));
// => implies(accessClassInPackage.sun) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.RuntimePermission#RuntimePermission-String, java.lang.RuntimePermission#RuntimePermission-String-String}}

## 参见

- [`RuntimePermission`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.SecurityManager#checkPermission}} —— 使用运行时权限做检查
- [`SecurityManager`](../../SecurityManager/index.md) —— 安全管理器
