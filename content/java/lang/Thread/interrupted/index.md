---
title: interrupted()
compat: java.lang.Thread#interrupted
---

# interrupted()

```java
public static boolean interrupted()
```

## 描述

测试当前线程是否已被中断，并在读取后**清除**它的中断状态。换言之，连续调用两次时第二次一定返回 `false`，除非在第一次清除之后、第二次检查之前当前线程又被中断了一次。

静态方法，作用于当前正在执行的线程，而不是某个指定的线程对象。

## 返回值

当前线程在调用前处于中断状态时返回 `true`，否则返回 `false`。无论返回 `true` 还是 `false`，调用之后当前线程的中断状态都会被清除。

如果某次中断因为线程当时尚未存活而被忽略，本方法会返回 `false`。

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#interrupted-clears -->
```java
Thread.currentThread().interrupt();
System.out.println("第一次 interrupted() -> " + Thread.interrupted());
// => 第一次 interrupted() -> true
System.out.println("第二次 interrupted() -> " + Thread.interrupted());
// => 第二次 interrupted() -> false
final boolean[] childResult = new boolean[2];
Thread child = new Thread(() -> {
    Thread.currentThread().interrupt();
    childResult[0] = Thread.interrupted();
    childResult[1] = Thread.interrupted();
}, "self-interrupt");
child.start();
child.join();
System.out.println("子线程连续两次 interrupted() -> " + childResult[0] + ", " + childResult[1]);
// => 子线程连续两次 interrupted() -> true, false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#interrupted}}

## 参见

- {{Jref java.lang.Thread#isInterrupted}}：读取中断状态但不清除
- {{Jref java.lang.Thread#interrupt}}：设置中断状态
- [`Thread`](../index.md)：这个类型的全部成员
