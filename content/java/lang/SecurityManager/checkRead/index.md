---
title: checkRead()
compat: java.lang.SecurityManager#checkRead
generated: true
---

# checkRead()

`SecurityManager` 的 `checkRead` 是实例方法，接收 1 个参数，共 3 个重载。

```java
public void checkRead(java.io.FileDescriptor fd)
public void checkRead(String file)
public void checkRead(String file, Object context)
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to read from the specified file descriptor. This method calls checkPermission with the RuntimePermission("readFileDescriptor") permission. If you override this method, then you should make a call to super.checkRead at the point the overridden method would normally throw an exception

> 其余重载：Throws a SecurityException if the calling thread is not allowed to read the file specified by the string argument. This method calls checkPermission with the FilePermission(file,"read") permission. If you override this method, then you should make a call to super.checkRead at the point the overridde…

> 其余重载：Throws a SecurityException if the specified security context is not allowed to read the file specified by the string argument. The context must be a security context returned by a previous call to getSecurityContext. If context is an instance of AccessControlContext then the AccessControlContext.che…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>fd</code></dt>
<dd>the system-dependent file descriptor</dd>
<dt><code>file</code></dt>
<dd>the system-dependent file name</dd>
<dt><code>context</code></dt>
<dd>a system-dependent security context</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkRead-FileDescriptor, java.lang.SecurityManager#checkRead-String, java.lang.SecurityManager#checkRead-String-Object}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员