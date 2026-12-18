---
title: resume()
compat: java.lang.Thread#resume
---

# resume()

```java
public final void resume()
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

恢复一个此前被 `suspend` 挂起的线程。首先无参调用该线程的 `checkAccess`，这可能抛出 `SecurityException`；如果线程存活且处于挂起状态，它会被恢复并允许继续执行。

本方法已废弃，它只为同样已废弃的 `suspend` 而存在：挂起线程时如果目标线程正持有某个锁，其他线程将无法访问该资源；而负责恢复它的线程如果在调用 `resume` 之前试图获取这个锁，就会发生死锁。新代码不应使用 `suspend`/`resume` 组合，改用标志变量或 `interrupt` 让线程有序地暂停或退出。

对没有被挂起的线程（例如尚未启动的线程）调用 `resume` 不会产生副作用。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程无权修改该线程 | `SecurityException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#resume-basic -->
```java
Thread resumeDemo = new Thread(() -> {}, "resume-demo");
resumeDemo.resume();
resumeDemo.start();
resumeDemo.join();
System.out.println("对未挂起的线程调用 resume 无副作用 -> " + !resumeDemo.isAlive());
// => 对未挂起的线程调用 resume 无副作用 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#resume}}

## 参见

- {{Jref java.lang.Thread#suspend}}：挂起线程（同样已废弃）
- {{Jref java.lang.Thread#interrupt}}：推荐的替代协作方式
- [`Thread`](../index.md)：这个类型的全部成员
