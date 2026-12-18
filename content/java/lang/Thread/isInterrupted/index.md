---
title: isInterrupted()
compat: java.lang.Thread#isInterrupted
---

# isInterrupted()

```java
public boolean isInterrupted()
```

## 描述

测试该线程是否已被中断。与静态的 `interrupted()` 不同，本方法**不会**改变线程的中断状态，因此可以反复查询。调用本方法前后中断状态保持不变，连续调用会得到相同结果，直到中断状态被清除（例如通过 `interrupted()` 或抛出 `InterruptedException`）。

## 返回值

该线程处于中断状态时返回 `true`，否则返回 `false`。

如果某次中断因为线程当时尚未存活而被忽略，本方法同样返回 `false`。

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#isInterrupted-preserves -->
```java
Thread self = Thread.currentThread();
self.interrupt();
System.out.println("第一次 isInterrupted() -> " + self.isInterrupted());
// => 第一次 isInterrupted() -> true
System.out.println("第二次 isInterrupted() -> " + self.isInterrupted());
// => 第二次 isInterrupted() -> true
System.out.println("isInterrupted 不清除状态，interrupted() 读到的仍是 -> " + Thread.interrupted());
// => isInterrupted 不清除状态，interrupted() 读到的仍是 -> true
System.out.println("清除后再读 -> " + self.isInterrupted());
// => 清除后再读 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#isInterrupted}}

## 参见

- {{Jref java.lang.Thread#interrupted}}：读取并清除当前线程的中断状态
- {{Jref java.lang.Thread#interrupt}}：设置中断状态
- [`Thread`](../index.md)：这个类型的全部成员
