---
title: notifyAll()
compat: java.lang.Object#notifyAll
---

# notifyAll()

```java
public final native void notifyAll()
```

## 描述

唤醒**所有**在这个对象的监视器上 `wait` 的线程。与 `notify` 一样要求当前线程持有该对象的锁。

多个等待者时，`notifyAll` 让它们全部醒来重新竞争，不会漏掉任何「本该被选中」的线程：

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Object/ObjectWait.java#notify-all -->
```java
final Object lock4 = new Object();
final AtomicInteger ready = new AtomicInteger();
final AtomicInteger woke = new AtomicInteger();
List<Thread> waiters = new ArrayList<Thread>();
for (int i = 0; i < 3; i++) {
    Thread t = new Thread(new Runnable() {
        public void run() {
            synchronized (lock4) {
                ready.incrementAndGet();
                try { lock4.wait(); } catch (InterruptedException e) { }
                woke.incrementAndGet();
            }
        }
    });
    t.start();
    waiters.add(t);
}
while (ready.get() < 3) Thread.yield();
synchronized (lock4) {
    System.out.println("三个线程都在 wait，用 notifyAll 一次唤醒全部");
// => 三个线程都在 wait，用 notifyAll 一次唤醒全部
    lock4.notifyAll();
}
for (Thread t : waiters) {
    t.join();
}
System.out.println("醒过来的线程数：" + woke.get());
// => 醒过来的线程数：3
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Object#notifyAll}}

## 参见

- [notify](../notify/) —— 只唤醒一个的版本，选择权交给 JVM
- [wait](../wait/) —— 等待的一侧
