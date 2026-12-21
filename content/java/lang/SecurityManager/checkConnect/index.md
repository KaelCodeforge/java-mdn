---
title: checkConnect()
compat: java.lang.SecurityManager#checkConnect
---

# checkConnect()

```java
public void checkConnect(String host, int port)
public void checkConnect(String host, int port, Object context)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkConnect`** 检查调用线程（或指定安全上下文）是否有权打开到指定主机和端口的套接字连接；不允许时抛出 `SecurityException`。共有两个重载：

- `checkConnect(String host, int port)`：检查调用线程；端口为 `-1` 表示只解析主机名。
- `checkConnect(String host, int port, Object context)`：按 `context` 所代表的安全上下文检查。

## 参数

<dl class="api-list">
<dt><code>host</code></dt>
<dd>要连接的主机名或地址；不能为 <code>null</code>。</dd>
<dt><code>port</code></dt>
<dd>要连接的协议端口号；<code>-1</code> 表示调用方只想解析该主机名、确定 IP 地址。</dd>
<dt><code>context</code></dt>
<dd>安全上下文，必须是此前调用 <code>getSecurityContext</code> 返回的对象（通常是 <code>AccessControlContext</code>）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程或指定上下文没有连接权限 | `SecurityException` |
| `context` 不是 `AccessControlContext` 的实例（例如 `null`） | `SecurityException` |
| `host` 为 `null` | `NullPointerException` |

两参重载的默认实现：端口不等于 `-1` 时调用 `checkPermission` 传入 `SocketPermission(host + ":" + port, "connect")`；端口等于 `-1` 时传入 `SocketPermission(host, "resolve")`。`host` 中含冒号且未加方括号的 IPv6 地址会被自动加上 `[` `]`。

三参重载的默认实现先把检查转给 `checkPermission(permission, context)`：`context` 是 `AccessControlContext` 时调用它的 `checkPermission`，否则直接抛 `SecurityException`；端口规则与两参重载相同。

覆写时应在原本要抛异常的路径上调用 `super.checkConnect`。

## 示例

普通连接、仅解析主机名与 `null` 主机：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkConnect-basic -->
```java
SecurityManager connectSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.net.SocketPermission" "example.com:80" "connect,resolve")
    }
};
connectSm.checkConnect("example.com", 80);
connectSm.checkConnect("example.com", -1);
try {
    connectSm.checkConnect(null, 80);
} catch (NullPointerException ex) {
    System.out.println("host 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => checkPermission 收到 -> ("java.net.SocketPermission" "example.com" "resolve")
// => host 为 null -> java.lang.NullPointerException - host can't be null
}
```
<!-- /doctest -->

三参重载按安全上下文检查：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkConnect-context -->
```java
SecurityManager connectCtxSm = new SecurityManager();
try {
    connectCtxSm.checkConnect("example.com", 80, new Object());
} catch (SecurityException ex) {
    System.out.println("context 不是 AccessControlContext -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => context 不是 AccessControlContext -> java.lang.SecurityException - null
}
Object context = connectCtxSm.getSecurityContext();
System.out.println("getSecurityContext() 返回 -> " + context.getClass().getName());
// => getSecurityContext() 返回 -> java.security.AccessControlContext
try {
    connectCtxSm.checkConnect("example.com", 80, context);
} catch (SecurityException ex) {
    System.out.println("按 context 检查 -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 按 context 检查 -> java.security.AccessControlException - access denied ("java.net.SocketPermission" "example.com:80" "connect,resolve")
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkConnect-String-int, java.lang.SecurityManager#checkConnect-String-int-Object}}

## 参见

- {{Jref java.lang.SecurityManager#getSecurityContext}}：拿到可用于三参重载的上下文
- {{Jref java.lang.SecurityManager#checkPermission-Permission-Object}}：按上下文执行检查
- {{Jref java.lang.SecurityManager#checkAccept}}：检查接受入站连接
- {{Jref java.lang.SecurityManager#checkListen}}：检查监听本地端口
- [`SecurityManager`](../index.md)：这个类型的全部成员
