---
title: holdsLock()
compat: java.lang.Thread#holdsLock
---

# holdsLock()

```java
public static boolean holdsLock(Object object)
```

## 描述

当且仅当当前正在执行的线程持有指定对象的监视器锁（monitor lock，即 `synchronized` 取得的锁）时返回 `true`。它常用于断言当前线程已经持有某个锁，例如 `assert Thread.holdsLock(obj);`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要检测锁所有权的对象。</dd>
</dl>

## 返回值

如果当前线程持有 `object` 的监视器锁，返回 `true`；否则返回 `false`。检测的对象是调用本方法的线程，而不是某个特定的线程对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `object` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#holdsLock-basic -->
```java
Object lock = new Object();
System.out.println("加锁前 -> " + Thread.holdsLock(lock));
// => 加锁前 -> false
synchronized (lock) {
    System.out.println("synchronized 块内 -> " + Thread.holdsLock(lock));
// => synchronized 块内 -> true
}
System.out.println("释放后 -> " + Thread.holdsLock(lock));
// => 释放后 -> false
try {
    Thread.holdsLock(null);
} catch (NullPointerException ex) {
    System.out.println("holdsLock(null) -> " + ex.getClass().getName());
// => holdsLock(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#holdsLock}}

## 参见

- {{Jref java.lang.Thread#currentThread}}：被检测的是它持有的锁
- [`Thread`](../index.md)：这个类型的全部成员
