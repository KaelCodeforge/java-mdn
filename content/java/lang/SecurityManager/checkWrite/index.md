---
title: checkWrite()
compat: java.lang.SecurityManager#checkWrite
---

# checkWrite()

```java
public void checkWrite(java.io.FileDescriptor fileDescriptor)
public void checkWrite(String file)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager.checkWrite` 有两个重载，分别检查调用线程是否有权向文件描述符或指定路径的文件写入。允许时安静返回，无权时抛出 `SecurityException`。文件相关的 I/O 方法在真正执行写入前会调用它。

- `checkWrite(FileDescriptor)` 调用 `checkPermission(new RuntimePermission("writeFileDescriptor"))`。
- `checkWrite(String)` 调用 `checkPermission(new FilePermission(file, "write"))`。

如果子类重写了这个方法，应在原本要抛异常的位置调用对应的 `super.checkWrite(...)`，以免绕开父类的权限检查。

## 参数

<dl class="api-list">
<dt><code>fileDescriptor</code></dt>
<dd>要写入的系统相关文件描述符。方法只根据调用场景检查 <code>RuntimePermission("writeFileDescriptor")</code>，不会访问描述符本身。</dd>
<dt><code>file</code></dt>
<dd>要写入文件的系统相关路径名，作为 <code>FilePermission</code> 的目标传入。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有写该文件描述符的权限（`checkWrite(FileDescriptor)`） | `SecurityException` |
| 调用线程没有写 `file` 指定文件的权限（`checkWrite(String)`） | `SecurityException` |

## 示例

**按文件描述符检查：底层检查的是 `RuntimePermission("writeFileDescriptor")`**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#checkWrite-fd -->
```java
Probe pWriteFd = new Probe();
pWriteFd.checkWrite(new FileDescriptor());
System.out.println("checkWrite(FileDescriptor) 检查的权限: " + pWriteFd.lastPermission);
// => checkWrite(FileDescriptor) 检查的权限: RuntimePermission(writeFileDescriptor)
```
<!-- /doctest -->

**按路径检查：底层检查的是带 `write` 动作的 `FilePermission`**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#checkWrite-file -->
```java
Probe pWriteFile = new Probe();
pWriteFile.checkWrite("/tmp/out.txt");
System.out.println("checkWrite(String) 检查的权限: " + pWriteFile.lastPermission);
// => checkWrite(String) 检查的权限: FilePermission(/tmp/out.txt, write)
```
<!-- /doctest -->

**权限被拒绝：`SecurityException` 向外抛出**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#checkWrite-denied -->
```java
Probe denyWrite = new Probe();
denyWrite.denyWrite = true;
try {
    denyWrite.checkWrite("secret.txt");
} catch (SecurityException e) {
    System.out.println("拒绝写入抛出: " + e.getMessage());
// => 拒绝写入抛出: 拒绝 secret.txt
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkWrite-FileDescriptor, java.lang.SecurityManager#checkWrite-String}}

## 参见

- {{Jref java.lang.SecurityManager#checkRead-FileDescriptor}}：对应的读文件描述符检查
- {{Jref java.lang.SecurityManager#checkRead-String}}：对应的按路径读文件检查
- {{Jref java.lang.SecurityManager#checkDelete}}：检查删除文件的权限
- [`SecurityManager`](../index.md)：这个类型的全部成员
