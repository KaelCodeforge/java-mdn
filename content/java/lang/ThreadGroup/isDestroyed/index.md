---
title: isDestroyed()
compat: java.lang.ThreadGroup#isDestroyed
---

# isDestroyed()

```java
public boolean isDestroyed()
```

## 描述

> **已废弃**：该成员已废弃，新代码不应再使用。

`isDestroyed()` 测试本线程组是否已经被销毁。线程组通过 {{Jref java.lang.ThreadGroup#destroy}} 显式销毁，守护线程组在最后一个线程停止或最后一个子组销毁时自动销毁。

## 返回值

`boolean`：本线程组已销毁时返回 `true`，尚未销毁时返回 `false`。刚创建的空组也是 `false`；销毁之后不会再变回 `false`。

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#isDestroyed-basic -->
```java
ThreadGroup destroyedCheck = new ThreadGroup("destroy-check");
System.out.println("销毁前 -> " + destroyedCheck.isDestroyed());
// => 销毁前 -> false
destroyedCheck.destroy();
System.out.println("destroy() 后 -> " + destroyedCheck.isDestroyed());
// => destroy() 后 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#isDestroyed}}

## 参见

- {{Jref java.lang.ThreadGroup#destroy}}：销毁线程组及其子组
- {{Jref java.lang.ThreadGroup#isDaemon}}：守护线程组会自动销毁
- [`ThreadGroup`](../index.md)：这个类型的全部成员
