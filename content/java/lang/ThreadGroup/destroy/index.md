---
title: destroy()
compat: java.lang.ThreadGroup#destroy
---

# destroy()

```java
public final void destroy()
```

## 描述

> **已废弃**：该成员已废弃，新代码不应再使用。

`destroy()` 销毁本线程组及其所有子组。调用前本组必须为空，即组内曾经存在的线程都已经停止；否则抛 `IllegalThreadStateException`。

方法先调用本组的 `checkAccess()`，然后把所有子组一并销毁，把本组标记为已销毁并从父组中移除。销毁后 {{Jref java.lang.ThreadGroup#isDestroyed}} 返回 `true`；对已经销毁的组再次调用 `destroy()` 同样会抛 `IllegalThreadStateException`。守护线程组在最后一个线程停止或最后一个子组销毁时也会自动销毁。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 线程组里还有活动线程，或该线程组已经被销毁 | `IllegalThreadStateException` |
| 当前线程没有修改本线程组的权限 | `SecurityException` |

## 示例

**销毁父组会连带销毁所有子组**

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#destroy-basic -->
```java
ThreadGroup destroyParent = new ThreadGroup("destroy-parent");
ThreadGroup destroyChild = new ThreadGroup(destroyParent, "destroy-child");
destroyParent.destroy();
System.out.println("parent.isDestroyed() -> " + destroyParent.isDestroyed());
// => parent.isDestroyed() -> true
System.out.println("child.isDestroyed() -> " + destroyChild.isDestroyed());
// => child.isDestroyed() -> true
```
<!-- /doctest -->

**组内还有线程时 destroy() 抛异常，线程结束后才能销毁**

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#destroy-nonempty -->
```java
ThreadGroup busy = new ThreadGroup("busy");
Thread busyThread = new Thread(busy, () -> {
    try {
        Thread.sleep(60000);
    } catch (InterruptedException e) {
        // 被主线程 interrupt 后退出
    }
}, "busy-thread");
busyThread.start();
try {
    busy.destroy();
} catch (IllegalThreadStateException e) {
    System.out.println("组内还有线程时 destroy() 抛 -> " + e.getClass().getName());
// => 组内还有线程时 destroy() 抛 -> java.lang.IllegalThreadStateException
}
busyThread.interrupt();
busyThread.join();
busy.destroy();
System.out.println("线程结束后再 destroy() -> " + busy.isDestroyed());
// => 线程结束后再 destroy() -> true
```
<!-- /doctest -->

**重复销毁抛异常**

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#destroy-twice -->
```java
ThreadGroup twice = new ThreadGroup("destroy-twice");
twice.destroy();
try {
    twice.destroy();
} catch (IllegalThreadStateException e) {
    System.out.println("重复 destroy() 抛 -> " + e.getClass().getName());
// => 重复 destroy() 抛 -> java.lang.IllegalThreadStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#destroy}}

## 参见

- {{Jref java.lang.ThreadGroup#isDestroyed}}：判断线程组是否已销毁
- {{Jref java.lang.ThreadGroup#checkAccess}}：销毁前执行的权限检查
- {{Jref java.lang.ThreadGroup#setDaemon}}：设置自动销毁的守护线程组
- [`ThreadGroup`](../index.md)：这个类型的全部成员
