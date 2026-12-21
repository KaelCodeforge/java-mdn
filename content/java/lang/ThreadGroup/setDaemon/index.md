---
title: setDaemon()
compat: java.lang.ThreadGroup#setDaemon
---

# setDaemon()

```java
public final void setDaemon(boolean daemon)
```

## 描述

> **已废弃**：该成员已废弃，新代码不应再使用。

`setDaemon(boolean)` 修改本线程组的守护状态。方法先调用本组的 `checkAccess()`，启用安全管理器且没有 `modifyThreadGroup` 权限时会抛 `SecurityException`。

守护线程组会在它的最后一个线程停止、或最后一个子组销毁时自动销毁，不需要显式调用 `destroy()`。状态修改后只影响本组；已经创建的子组保持各自原来的状态。

## 参数

<dl class="api-list">
<dt><code>daemon</code></dt>
<dd><code>true</code> 表示把本组标记为守护线程组；<code>false</code> 表示标记为普通线程组。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程没有修改本线程组的权限 | `SecurityException` |

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#setDaemon-basic -->
```java
ThreadGroup daemonSet = new ThreadGroup("daemon-set");
System.out.println("默认 -> " + daemonSet.isDaemon());
// => 默认 -> false
daemonSet.setDaemon(true);
System.out.println("setDaemon(true) -> " + daemonSet.isDaemon());
// => setDaemon(true) -> true
ThreadGroup daemonChild = new ThreadGroup(daemonSet, "daemon-child");
System.out.println("之后创建的子组继承 -> " + daemonChild.isDaemon());
// => 之后创建的子组继承 -> true
daemonSet.setDaemon(false);
System.out.println("setDaemon(false) -> " + daemonSet.isDaemon());
// => setDaemon(false) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#setDaemon}}

## 参见

- {{Jref java.lang.ThreadGroup#isDaemon}}：查询当前守护状态
- {{Jref java.lang.ThreadGroup#destroy}}：手动销毁线程组
- {{Jref java.lang.ThreadGroup#checkAccess}}：修改前执行的权限检查
- [`ThreadGroup`](../index.md)：这个类型的全部成员
