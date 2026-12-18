---
title: checkMulticast()
compat: java.lang.SecurityManager#checkMulticast
---

# checkMulticast()

```java
public void checkMulticast(java.net.InetAddress multicastAddress)
public void checkMulticast(java.net.InetAddress multicastAddress, byte timeToLive)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkMulticast`** 检查调用线程是否有权使用（加入、离开、发送、接收）IP 组播；没有权限时抛出 `SecurityException`。两个重载分别是：

- `checkMulticast(java.net.InetAddress multicastAddress)`：只传组播组地址。
- `checkMulticast(java.net.InetAddress multicastAddress, byte timeToLive)`：额外带生存时间；默认实现并不使用 `timeToLive` 参数。

## 参数

<dl class="api-list">
<dt><code>multicastAddress</code></dt>
<dd>要使用的 Internet 组播组地址；不能为 <code>null</code>。</dd>
<dt><code>timeToLive</code></dt>
<dd>组播发送时使用的生存时间；默认实现实际上不使用这个参数。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有使用 IP 组播的权限 | `SecurityException` |
| 地址参数为 `null` | `NullPointerException` |

两个重载的默认实现相同：调用 `checkPermission`，传入 `SocketPermission(multicastAddress.getHostAddress(), "accept,connect")`。覆写此方法时，应在原本要抛异常的路径上调用 `super.checkMulticast`。

## 示例

两个重载转交同一权限，以及地址为 `null`：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkMulticast-basic -->
```java
SecurityManager multicastSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.net.SocketPermission" "224.0.0.1" "connect,accept,resolve")
    }
};
InetAddress multicastAddress = InetAddress.getByName("224.0.0.1");
multicastSm.checkMulticast(multicastAddress);
multicastSm.checkMulticast(multicastAddress, (byte) 1);
try {
    multicastSm.checkMulticast(null);
} catch (NullPointerException ex) {
    System.out.println("maddr 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => checkPermission 收到 -> ("java.net.SocketPermission" "224.0.0.1" "connect,accept,resolve")
// => maddr 为 null -> java.lang.NullPointerException - null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkMulticast-InetAddress, java.lang.SecurityManager#checkMulticast-InetAddress-byte}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#checkListen}}：检查监听本地端口
- [`SecurityManager`](../index.md)：这个类型的全部成员
