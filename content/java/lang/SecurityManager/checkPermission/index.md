---
title: checkPermission()
compat: java.lang.SecurityManager#checkPermission
---

# checkPermission()

```java
public void checkPermission(java.security.Permission permission)
public void checkPermission(java.security.Permission permission, Object context)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkPermission`** 是权限判定的总入口：根据当前生效的安全策略，检查调用线程（或指定安全上下文）是否被授予某个权限；允许时静默返回，拒绝时抛出 `SecurityException`。其他 `check*` 方法最终都会把检查转交给它，因此自定义策略通常只需覆写相应的方法。两个重载是：

- `checkPermission(java.security.Permission permission)`：在当前执行线程的上下文中检查；默认实现调用 `AccessController.checkPermission(permission)`。
- `checkPermission(java.security.Permission permission, Object context)`：在指定安全上下文中检查，`context` 必须像 `getSecurityContext` 返回的那样是一个 `AccessControlContext`。

## 参数

<dl class="api-list">
<dt><code>permission</code></dt>
<dd>要检查的权限；不能为 <code>null</code>。</dd>
<dt><code>context</code></dt>
<dd>安全上下文，通常是此前调用 <code>getSecurityContext</code> 得到的 <code>AccessControlContext</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前策略拒绝该权限；默认实现抛出的是 `AccessControlException`，它是 `SecurityException` 的子类 | `SecurityException` |
| 两参重载的 `context` 不是 `AccessControlContext` 的实例（如 `null`） | `SecurityException` |
| `permission` 为 `null` | `NullPointerException` |

两参重载的默认实现：`context` 是 `AccessControlContext` 时调用它的 `checkPermission(permission)`；否则直接抛一个不带消息的 `SecurityException`。单参重载始终按当前线程的调用栈做检查；当检查需要在别的上下文（例如工作线程）里做时，用 `getSecurityContext` 先保存快照，再把快照传给两参重载。

示例中默认实现抛出的 `AccessControlException` 是 `SecurityException` 的子类；自定义子类覆写单参重载后即可拦截所有经由 `check*` 方法转交的检查。

## 示例

默认实现调用准入控制器，未授权权限抛 `AccessControlException`：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkPermission-default -->
```java
SecurityManager defaultSm = new SecurityManager();
try {
    defaultSm.checkPermission(new RuntimePermission("demo.permission"));
} catch (SecurityException ex) {
    System.out.println("默认实现检查未授权权限 -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 默认实现检查未授权权限 -> java.security.AccessControlException - access denied ("java.lang.RuntimePermission" "demo.permission")
}
try {
    defaultSm.checkPermission(null);
} catch (NullPointerException ex) {
    System.out.println("permission 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => permission 为 null -> java.lang.NullPointerException - permission can't be null
}
```
<!-- /doctest -->

覆写单参重载来记录或自定义策略：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkPermission-hook -->
```java
SecurityManager hookSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("子类拦截到 -> " + permission.getClass().getSimpleName() + " " + permission);
// => 子类拦截到 -> RuntimePermission ("java.lang.RuntimePermission" "demo.permission")
// => 子类拦截到 -> PropertyPermission ("java.util.PropertyPermission" "demo.key" "read")
    }
};
hookSm.checkPermission(new RuntimePermission("demo.permission"));
hookSm.checkPermission(new java.util.PropertyPermission("demo.key", "read"));
```
<!-- /doctest -->

两参重载要求 `context` 是 `AccessControlContext`：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkPermission-context -->
```java
SecurityManager permCtxSm = new SecurityManager();
try {
    permCtxSm.checkPermission(new RuntimePermission("demo.permission"), new Object());
} catch (SecurityException ex) {
    System.out.println("context 不是 AccessControlContext -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => context 不是 AccessControlContext -> java.lang.SecurityException - null
}
Object savedContext = permCtxSm.getSecurityContext();
try {
    permCtxSm.checkPermission(new RuntimePermission("demo.permission"), savedContext);
} catch (SecurityException ex) {
    System.out.println("按保存的 context 检查 -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 按保存的 context 检查 -> java.security.AccessControlException - access denied ("java.lang.RuntimePermission" "demo.permission")
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkPermission-Permission, java.lang.SecurityManager#checkPermission-Permission-Object}}

## 参见

- {{Jref java.lang.SecurityManager#getSecurityContext}}：取得可传给两参重载的上下文快照
- {{Jref java.lang.SecurityManager#checkConnect-String-int-Object}}：使用上下文的检查示例
- {{Jref java.lang.SecurityManager#checkRead-String-Object}}：使用上下文的检查示例
- [`SecurityManager`](../index.md)：这个类型的全部成员
