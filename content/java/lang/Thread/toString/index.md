---
title: toString()
compat: java.lang.Thread#toString
---

# toString()

```java
public String toString()
```

## 描述

返回该线程的字符串表示，其中包含线程的名称、优先级和线程组。

## 返回值

表示该线程的 `String`，每次调用都构造一个新的字符串。正常情况下的格式为 `Thread[名称,优先级,线程组名]`，例如 `Thread[worker,5,main]`；如果线程已经终止、线程组已不可用，线程组名部分为空字符串，形如 `Thread[worker,5,]`。

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#toString-basic -->
```java
Thread toStringDemo = new Thread(() -> {}, "worker");
System.out.println("默认优先级与线程组 -> " + toStringDemo);
// => 默认优先级与线程组 -> Thread[worker,5,main]
toStringDemo.setPriority(Thread.MIN_PRIORITY);
System.out.println("调整优先级后 -> " + toStringDemo);
// => 调整优先级后 -> Thread[worker,1,main]
System.out.println("当前线程 -> " + Thread.currentThread());
// => 当前线程 -> Thread[main,5,main]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#toString}}

## 参见

- {{Jref java.lang.Thread#getName}}：字符串表示中的名称
- {{Jref java.lang.Thread#getPriority}}：字符串表示中的优先级
- {{Jref java.lang.Thread#getThreadGroup}}：字符串表示中的线程组
- [`Thread`](../index.md)：这个类型的全部成员
