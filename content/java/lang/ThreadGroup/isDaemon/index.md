---
title: isDaemon()
compat: java.lang.ThreadGroup#isDaemon
---

# isDaemon()

```java
public final boolean isDaemon()
```

## 描述

> **已废弃**：该成员已废弃，新代码不应再使用。

`isDaemon()` 测试本线程组是否为守护线程组。守护线程组会在它的最后一个线程停止、或最后一个子组销毁时自动销毁。

新创建的线程组继承父组的 daemon 状态，可以用 {{Jref java.lang.ThreadGroup#setDaemon}} 修改。

## 返回值

`boolean`：本线程组是守护线程组时返回 `true`，否则返回 `false`。普通新组默认是 `false`。

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#isDaemon-basic -->
```java
ThreadGroup daemonGroup = new ThreadGroup("daemon-check");
System.out.println("默认 -> " + daemonGroup.isDaemon());
// => 默认 -> false
daemonGroup.setDaemon(true);
System.out.println("setDaemon(true) 后 -> " + daemonGroup.isDaemon());
// => setDaemon(true) 后 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#isDaemon}}

## 参见

- {{Jref java.lang.ThreadGroup#setDaemon}}：修改守护状态
- {{Jref java.lang.ThreadGroup#destroy}}：手动销毁线程组
- [`ThreadGroup`](../index.md)：这个类型的全部成员
