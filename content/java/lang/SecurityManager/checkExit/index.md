---
title: checkExit()
compat: java.lang.SecurityManager#checkExit
generated: true
---

# checkExit()

`SecurityManager` 的 `checkExit` 是实例方法，接收 1 个参数。

```java
public void checkExit(int status)
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to cause the Java Virtual Machine to halt with the specified status code. This method is invoked for the current security manager by the exit method of class Runtime. A status of 0 indicates success; other values indicate various errors. This method calls checkPermission with the RuntimePermission("exitVM."+status) permission. If you…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>status</code></dt>
<dd>the exit status</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkExit}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员