---
title: checkRead()
compat: java.lang.SecurityManager#checkRead
---

# checkRead()

```java
public void checkRead(java.io.FileDescriptor fileDescriptor)
public void checkRead(String file)
public void checkRead(String file, Object context)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkRead`** 检查调用线程（或指定安全上下文）是否有权读取指定文件或文件描述符；没有权限时抛出 `SecurityException`。共有三个重载：

- `checkRead(java.io.FileDescriptor fileDescriptor)`：检查文件描述符，默认调用 `checkPermission` 传入 `RuntimePermission("readFileDescriptor")`。
- `checkRead(String file)`：检查文件路径，默认调用 `checkPermission` 传入 `FilePermission(file, "read")`。
- `checkRead(String file, Object context)`：在指定安全上下文中检查文件路径。

## 参数

<dl class="api-list">
<dt><code>fileDescriptor</code></dt>
<dd>与系统相关的文件描述符；不能为 <code>null</code>。</dd>
<dt><code>file</code></dt>
<dd>与系统相关的文件名；不能为 <code>null</code>。</dd>
<dt><code>context</code></dt>
<dd>安全上下文，必须是此前调用 <code>getSecurityContext</code> 返回的对象（通常是 <code>AccessControlContext</code>）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程或指定上下文没有读取权限 | `SecurityException` |
| 带上下文的 `String` 重载中，`context` 不是 `AccessControlContext`（如 `null`） | `SecurityException` |
| `fileDescriptor`、`file` 为 `null` | `NullPointerException` |

带上下文的 `checkRead(String, Object)` 默认把检查转给 `checkPermission(new FilePermission(file, "read"), context)`：`context` 是 `AccessControlContext` 时调用它的 `checkPermission`，否则直接抛 `SecurityException`。覆写这些方法时，应在原本要抛异常的路径上调用 `super.checkRead`。

## 示例

文件描述符重载与 `null` 描述符：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkRead-fileDescriptor -->
```java
SecurityManager fdSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "readFileDescriptor")
    }
};
fdSm.checkRead(new FileDescriptor());
try {
    fdSm.checkRead((FileDescriptor) null);
} catch (NullPointerException ex) {
    System.out.println("fd 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => fd 为 null -> java.lang.NullPointerException - file descriptor can't be null
}
```
<!-- /doctest -->

文件路径重载与 `null` 文件名：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkRead-string -->
```java
SecurityManager readSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.io.FilePermission" "a.txt" "read")
    }
};
readSm.checkRead("a.txt");
try {
    readSm.checkRead((String) null);
} catch (NullPointerException ex) {
    System.out.println("file 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => file 为 null -> java.lang.NullPointerException - name can't be null
}
```
<!-- /doctest -->

带安全上下文的文件读取检查：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkRead-string-context -->
```java
SecurityManager readCtxSm = new SecurityManager();
try {
    readCtxSm.checkRead("a.txt", new Object());
} catch (SecurityException ex) {
    System.out.println("context 不是 AccessControlContext -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => context 不是 AccessControlContext -> java.lang.SecurityException - null
}
Object readContext = readCtxSm.getSecurityContext();
try {
    readCtxSm.checkRead("a.txt", readContext);
} catch (SecurityException ex) {
    System.out.println("按保存的 context 检查 -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 按保存的 context 检查 -> java.security.AccessControlException - access denied ("java.io.FilePermission" "a.txt" "read")
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkRead-FileDescriptor, java.lang.SecurityManager#checkRead-String, java.lang.SecurityManager#checkRead-String-Object}}

## 参见

- {{Jref java.lang.SecurityManager#checkDelete}}：检查删除文件
- {{Jref java.lang.SecurityManager#checkConnect-String-int-Object}}：另一项带上下文的检查
- {{Jref java.lang.SecurityManager#getSecurityContext}}：取得可传给带上下文重载的对象
- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- [`SecurityManager`](../index.md)：这个类型的全部成员
