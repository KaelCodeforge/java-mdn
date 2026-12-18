---
title: checkListen()
compat: java.lang.SecurityManager#checkListen
---

# checkListen()

```java
public void checkListen(int port)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkListen(int port)`** 检查调用线程是否有权在指定本地端口上等待连接请求；没有权限时抛出 `SecurityException`。默认实现调用 `checkPermission`，传入 `SocketPermission("localhost:" + port, "listen")`。

## 参数

<dl class="api-list">
<dt><code>port</code></dt>
<dd>本地端口号。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有监听该端口的权限 | `SecurityException` |

覆写此方法时，应在原本要抛异常的路径上调用 `super.checkListen`。

## 示例

默认实现转交的 `listen` 权限：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkListen-basic -->
```java
SecurityManager listenSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.net.SocketPermission" "localhost:8080" "listen,resolve")
    }
};
listenSm.checkListen(8080);
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkListen}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}}：检查接受入站连接
- {{Jref java.lang.SecurityManager#checkConnect-String-int}}：检查主动发起连接
- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- [`SecurityManager`](../index.md)：这个类型的全部成员
