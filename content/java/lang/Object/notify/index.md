---
title: notify()
compat: java.lang.Object#notify
---

# notify()

```java
public final native void notify()
```

## 描述

唤醒**一个**在这个对象的监视器上 `wait` 的线程（选哪个由 JVM 决定，不保证先后）。必须在 `synchronized(this 对象)` 里调用，否则抛 `IllegalMonitorStateException`。

`notify` 只负责「发信号」，被唤醒的线程要**重新竞争锁**才能从 `wait` 返回。下面的握手展示了完整顺序：`wait` 释放锁 → 主线程拿到锁 `notify` → 醒来的线程重新拿到锁：

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Object/ObjectWait.java#wait-notify -->
```java
final Object lock2 = new Object();
final List<String> log = Collections.synchronizedList(new ArrayList<String>());
Thread waiter = new Thread(new Runnable() {
    public void run() {
        synchronized (lock2) {
            log.add("waiter: 拿到锁，进入 wait，锁随之释放");
            try { lock2.wait(); } catch (InterruptedException e) { }
            log.add("waiter: 被 notify 唤醒，重新拿到锁");
        }
    }
});
waiter.start();
while (waiter.getState() != Thread.State.WAITING) Thread.yield();
synchronized (lock2) {
    log.add("main: 拿到锁，notify");
    lock2.notify();
}
waiter.join();
for (String line : log) {
    System.out.println(line);
// => waiter: 拿到锁，进入 wait，锁随之释放
// => main: 拿到锁，notify
// => waiter: 被 notify 唤醒，重新拿到锁
}
```
<!-- /doctest -->

`notify` 是 `notifyAll` 的「优化」，但省下的只是唤醒开销——醒了的线程照样要竞争锁，抢不到照样回去等。**拿不准就用 [notifyAll](../notifyAll/)**。

## 版本兼容性

{{Compat java.lang.Object#notify}}

## 参见

- [notifyAll](../notifyAll/) —— 唤醒全部等待者
- [wait](../wait/) —— 配对的原语，`notify` 唤醒的对象
