---
title: IllegalMonitorStateException
compat: java.lang.IllegalMonitorStateException
---

# IllegalMonitorStateException

**`IllegalMonitorStateException`** 表示线程在没有持有对象监视器（内置锁）的情况下，调用了该对象的 `wait` 或通知其他等待线程的方法。

```java
public class IllegalMonitorStateException extends RuntimeException
```

## 描述

`IllegalMonitorStateException` 在以下情况抛出：线程试图在一个对象的监视器上等待，或者通知其他正在该对象监视器上等待的线程，但没有拥有指定的监视器。javadoc 列出的相关方法都在 `Object` 上：`wait()`、`wait(long)`、`wait(long, int)`、`notify()`、`notifyAll()`。

**为什么需要持有监视器。** 每个对象都关联一个内置监视器（intrinsic lock），`synchronized` 语句或 `synchronized` 方法负责获取与释放它。`wait`、`notify`、`notifyAll` 要求当前线程已经持有目标对象的监视器：`wait` 会在等待前释放该监视器，被唤醒后重新获取它；`notify` / `notifyAll` 则要求先持有监视器才能唤醒等待者。没有持有监视器就调用，会立刻抛出 `IllegalMonitorStateException`，线程不会等待，也不会释放任何锁。

**最常见的三种写错方式：**

1. 在 `synchronized` 块或同步方法之外直接调用 `wait` / `notify` / `notifyAll`。
2. **锁错了对象**：例如在 `synchronized (a)` 里调用 `b.wait()`；或者实例同步方法里锁的是 `this`，却对别的对象调用 `wait()`；静态同步方法默认锁的是 `Class` 对象而不是实例。
3. 使用 `ReentrantLock` 等显式锁时误调用了 `Object.wait()` / `Object.notifyAll()`：显式锁配套的是 `Condition` 的 `await()` / `signal()` / `signalAll()`，而不是对象监视器方法。

**它与其他异常的区别：**

- `IllegalMonitorStateException` 继承自 `RuntimeException`，是非受检异常，表示调用 `wait` / `notify` 前没有正确加锁的编程错误。
- `InterruptedException` 是 `wait` 等待期间线程被中断时抛出的受检异常，两者含义完全不同。
- `IllegalStateException` 表示对象状态不允许当前操作，与是否持有监视器无关。

**正确写法。** 调用 `wait` 必须放在以同一个对象作为锁的 `synchronized` 块里，并且用 `while` 循环重新检查等待条件，防止虚假唤醒：

```java
synchronized (lock) {
    while (!ready) {
        lock.wait();
    }
    // 条件满足，且重新持有 lock 的监视器
}
```

**构造对象。** 它有两个构造器：无参构造器和 `IllegalMonitorStateException(String)`，详见 [`IllegalMonitorStateException(...)`](constructors/)。

## 示例

**未持有监视器直接 `wait`**

<!-- doctest java/lang/IllegalMonitorStateException/IllegalMonitorStateExceptionBasics.java#wait-without-lock -->
```java
Object lock = new Object();
try {
    lock.wait();
} catch (IllegalMonitorStateException e) {
    System.out.println("未持有监视器直接 wait -> " + e.getClass().getName());
// => 未持有监视器直接 wait -> java.lang.IllegalMonitorStateException
} catch (InterruptedException e) {
    System.out.println("被中断 -> " + e.getClass().getName());
}
```
<!-- /doctest -->

**未持有监视器直接 `notify`**

<!-- doctest java/lang/IllegalMonitorStateException/IllegalMonitorStateExceptionBasics.java#notify-without-lock -->
```java
Object lock2 = new Object();
try {
    lock2.notify();
} catch (IllegalMonitorStateException e) {
    System.out.println("未持有监视器直接 notify -> " + e.getClass().getName());
// => 未持有监视器直接 notify -> java.lang.IllegalMonitorStateException
}
```
<!-- /doctest -->

**锁错了对象**

<!-- doctest java/lang/IllegalMonitorStateException/IllegalMonitorStateExceptionBasics.java#wrong-monitor -->
```java
Object a = new Object();
Object b = new Object();
try {
    synchronized (a) {
        b.wait(10);
    }
} catch (IllegalMonitorStateException e) {
    System.out.println("锁的是 a 却等 b -> " + e.getClass().getSimpleName());
// => 锁的是 a 却等 b -> IllegalMonitorStateException
} catch (InterruptedException e) {
    System.out.println("被中断 -> " + e.getClass().getSimpleName());
}
```
<!-- /doctest -->

**持有同一个对象的监视器时正常调用**

<!-- doctest java/lang/IllegalMonitorStateException/IllegalMonitorStateExceptionBasics.java#with-lock -->
```java
Object lock3 = new Object();
synchronized (lock3) {
    lock3.notifyAll();
    System.out.println("持有监视器调用 notifyAll -> 正常返回");
// => 持有监视器调用 notifyAll -> 正常返回
}
```
<!-- /doctest -->

{{Members java.lang.IllegalMonitorStateException}}

## 版本兼容性

{{Compat java.lang.IllegalMonitorStateException}}

{{MemberCompat java.lang.IllegalMonitorStateException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类
- {{Jref java.lang.Object#wait}} —— 等待，必须在持有该对象监视器的同步块中调用
- {{Jref java.lang.Object#notifyAll}} —— 唤醒等待者，同样必须先持有监视器
- [`InterruptedException`](../InterruptedException/index.md) —— `wait` 期间线程被中断时抛出的受检异常
