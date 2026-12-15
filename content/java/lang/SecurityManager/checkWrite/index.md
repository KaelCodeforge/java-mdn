---
title: checkWrite()
compat: java.lang.SecurityManager#checkWrite
generated: true
---

# checkWrite()

`SecurityManager` 的 `checkWrite` 是实例方法，接收 1 个参数，共 2 个重载。

```java
public void checkWrite(java.io.FileDescriptor fileDescriptor)
public void checkWrite(String file)
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to write to the specified file descriptor. This method calls checkPermission with the RuntimePermission("writeFileDescriptor") permission. If you override this method, then you should make a call to super.checkWrite at the point the overridden method would normally throw an exception

> 其余重载：Throws a SecurityException if the calling thread is not allowed to write to the file specified by the string argument. This method calls checkPermission with the FilePermission(file,"write") permission. If you override this method, then you should make a call to super.checkWrite at the point the ove…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>fileDescriptor</code></dt>
<dd>the system-dependent file descriptor</dd>
<dt><code>file</code></dt>
<dd>the system-dependent filename</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkWrite-FileDescriptor, java.lang.SecurityManager#checkWrite-String}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员