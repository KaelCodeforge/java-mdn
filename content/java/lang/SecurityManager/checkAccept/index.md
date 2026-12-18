---
title: checkAccept()
compat: java.lang.SecurityManager#checkAccept
---

# checkAccept()

```java
public void checkAccept(String host, int port)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkAccept(String host, int port)`** 检查调用线程是否有权接受来自指定主机和端口的套接字连接；没有权限时抛出 `SecurityException`。`ServerSocket.accept` 会在当前安全管理器上调用它。默认实现把检查委托给 `checkPermission`，传入 `SocketPermission(host + ":" + port, "accept")`。

## 参数

<dl class="api-list">
<dt><code>host</code></dt>
<dd>套接字连接的主机名或地址；不能为 <code>null</code>。IPv6 字面量在构造权限时会被方括号包起来。</dd>
<dt><code>port</code></dt>
<dd>套接字连接的端口号。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有接受该地址连接的权限 | `SecurityException` |
| `host` 为 `null` | `NullPointerException` |

覆写此方法时，应在原本要抛异常的路径上调用 `super.checkAccept`。示例通过匿名子类覆写 `checkPermission` 记录默认实现转交的权限。

## 示例

默认实现转交的 `accept` 权限：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkAccept-basic -->
```java
SecurityManager acceptSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.net.SocketPermission" "example.com:8080" "accept,resolve")
// => checkPermission 收到 -> ("java.net.SocketPermission" "[::1]:8080" "accept,resolve")
    }
};
acceptSm.checkAccept("example.com", 8080);
acceptSm.checkAccept("::1", 8080);
```
<!-- /doctest -->

`host` 为 `null`：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkAccept-exception -->
```java
SecurityManager acceptExSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => host 为 null -> java.lang.NullPointerException - host can't be null
    }
};
try {
    acceptExSm.checkAccept(null, 8080);
} catch (NullPointerException ex) {
    System.out.println("host 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkAccept}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#checkConnect-String-int}}：检查主动发起连接
- {{Jref java.lang.SecurityManager#checkListen}}：检查监听本地端口
- [`SecurityManager`](../index.md)：这个类型的全部成员
