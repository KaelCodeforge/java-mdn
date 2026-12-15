---
title: checkDelete()
compat: java.lang.SecurityManager#checkDelete
generated: true
---

# checkDelete()

`SecurityManager` 的 `checkDelete` 是实例方法，接收 1 个参数。

```java
public void checkDelete(String file)
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to delete the specified file. This method is invoked for the current security manager by the delete method of class File. This method calls checkPermission with the FilePermission(file,"delete") permission. If you override this method, then you should make a call to super.checkDelete at the point the overridden method would normally t…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>file</code></dt>
<dd>the system-dependent filename</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkDelete}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员