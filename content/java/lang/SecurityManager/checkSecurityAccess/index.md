---
title: checkSecurityAccess()
compat: java.lang.SecurityManager#checkSecurityAccess
---

# checkSecurityAccess()

```java
public void checkSecurityAccess(String target)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkSecurityAccess(String target)`** 判断指定目标名的安全权限（`SecurityPermission`）应被授予还是拒绝：允许时静默返回，拒绝时抛出 `SecurityException`。实现会为给定目标名创建一个 `SecurityPermission` 对象，并把它交给 `checkPermission`。可用的目标名见 `java.security.SecurityPermission` 的文档。

## 参数

<dl class="api-list">
<dt><code>target</code></dt>
<dd><code>SecurityPermission</code> 的目标名；不能为 <code>null</code>，也不能是空字符串。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有所请求的安全权限 | `SecurityException` |
| `target` 为 `null` | `NullPointerException` |
| `target` 为空字符串 | `IllegalArgumentException` |

覆写此方法时，应在原本要抛异常的路径上调用 `super.checkSecurityAccess`。

## 示例

转交的 `SecurityPermission`，以及空串和 `null` 目标名：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkSecurityAccess-basic -->
```java
SecurityManager securitySm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.security.SecurityPermission" "getPolicy")
    }
};
securitySm.checkSecurityAccess("getPolicy");
try {
    securitySm.checkSecurityAccess("");
} catch (IllegalArgumentException ex) {
    System.out.println("target 为空串 -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => target 为空串 -> java.lang.IllegalArgumentException - name can't be empty
}
try {
    securitySm.checkSecurityAccess(null);
} catch (NullPointerException ex) {
    System.out.println("target 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => target 为 null -> java.lang.NullPointerException - name can't be null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkSecurityAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#checkPropertiesAccess}}：另一项以权限对象做检查的方法
- [`SecurityManager`](../index.md)：这个类型的全部成员
