---
title: waitFor()
compat: java.lang.Process#waitFor
---

# waitFor()

```java
public abstract int waitFor()
public boolean waitFor(long timeout, java.util.concurrent.TimeUnit unit)
```

## 描述

等待子进程结束：无参重载一直阻塞到进程终止并返回退出值；带超时的重载最多等待指定时间，返回进程是否已退出。

**`waitFor()`**：如有必要，让当前线程等待，直到这个 `Process` 对象代表的进程已经终止。如果子进程已经终止，本方法立即返回；如果尚未终止，调用线程会被阻塞直到子进程退出。返回值是子进程的退出值，按约定 `0` 表示正常终止。

**`waitFor(long, TimeUnit)`**：如有必要，让当前线程等待，直到进程终止或指定的等待时间过去。如果子进程已经终止，立即返回 `true`；如果进程尚未终止且超时值小于等于 0，立即返回 `false`。这个方法的默认实现通过轮询 `exitValue()` 判断进程是否终止，具体实现被强烈建议用更高效的方式重写。注意读取子进程输出时，边读边等待或先读完输出再调用 `waitFor()`，否则子进程可能因输出缓冲区写满而不退出，导致死锁。

## 参数

<dl class="api-list">
<dt><code>timeout</code></dt>
<dd>最多等待的时间。小于等于 0 且进程尚未结束时立即返回 <code>false</code>。只用于带超时的重载。</dd>
<dt><code>unit</code></dt>
<dd><code>timeout</code> 的时间单位，不能为 <code>null</code>。只用于带超时的重载。</dd>
</dl>

## 返回值

- `waitFor()` 返回 `int`：子进程的退出值，按约定 `0` 表示正常终止；对已经结束的进程调用会立即返回其退出值。
- `waitFor(long, TimeUnit)` 返回 `boolean`：子进程在等待时间内退出返回 `true`；等待时间耗尽仍未退出返回 `false`。已结束的进程立即返回 `true`，未结束且 `timeout <= 0` 时立即返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 等待时当前线程被中断（两个重载） | `InterruptedException` |
| 带超时的重载中 `unit` 为 `null` | `NullPointerException` |

## 示例

**无参重载**

<!-- doctest java/lang/Process/ProcessJob072.java#waitFor -->
```java
Process exitCode = new ProcessBuilder("/bin/sh", "-c", "exit 3").start();
int waited = exitCode.waitFor();
System.out.println("waitFor() 返回子进程退出值: " + waited);
// => waitFor() 返回子进程退出值: 3
Process already = new ProcessBuilder("/bin/echo", "x").start();
already.waitFor();
System.out.println("已结束的进程再调 waitFor() 立即返回: " + already.waitFor());
// => 已结束的进程再调 waitFor() 立即返回: 0
```
<!-- /doctest -->

**带超时的重载**

<!-- doctest java/lang/Process/ProcessJob072.java#waitFor-timeout -->
```java
Process slow = new ProcessBuilder("/bin/sleep", "30").start();
long begin = System.nanoTime();
boolean exitedInTime = slow.waitFor(200, TimeUnit.MILLISECONDS);
long elapsedMillis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - begin);
System.out.println("超时前没结束返回: " + exitedInTime);
// => 超时前没结束返回: false
System.out.println("大约等满了 200 毫秒: " + (elapsedMillis >= 180));
// => 大约等满了 200 毫秒: true
slow.destroyForcibly();
boolean exitedAfterKill = slow.waitFor(5, TimeUnit.SECONDS);
System.out.println("强杀后在超时内结束返回: " + exitedAfterKill);
// => 强杀后在超时内结束返回: true
Process timeoutZero = new ProcessBuilder("/bin/sleep", "30").start();
try {
    System.out.println("未结束且超时 <= 0 立即返回: " + timeoutZero.waitFor(0, TimeUnit.MILLISECONDS));
// => 未结束且超时 <= 0 立即返回: false
} finally {
    timeoutZero.destroyForcibly();
    timeoutZero.waitFor();
}
Process done = new ProcessBuilder("/bin/echo", "x").start();
done.waitFor();
System.out.println("已结束的进程立即返回 true: " + done.waitFor(1, TimeUnit.SECONDS));
// => 已结束的进程立即返回 true: true
Process nullUnit = new ProcessBuilder("/bin/sleep", "30").start();
try {
    nullUnit.waitFor(1, null);
} catch (NullPointerException ex) {
    System.out.println("未结束的进程传入 unit 为 null -> " + ex.getClass().getSimpleName());
// => 未结束的进程传入 unit 为 null -> NullPointerException
} finally {
    nullUnit.destroyForcibly();
    nullUnit.waitFor();
}
Process interrupted = new ProcessBuilder("/bin/sleep", "30").start();
try {
    Thread.currentThread().interrupt();
    interrupted.waitFor(5, TimeUnit.SECONDS);
} catch (InterruptedException ex) {
    System.out.println("等待时被中断 -> " + ex.getClass().getSimpleName());
// => 等待时被中断 -> InterruptedException
} finally {
    interrupted.destroyForcibly();
    interrupted.waitFor();
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Process#waitFor, java.lang.Process#waitFor-long-TimeUnit}}

## 参见

- {{Jref java.lang.Process#exitValue}}：不等待，直接查退出值（未结束会抛异常）
- {{Jref java.lang.Process#isAlive}}：只判断进程是否还在运行
- {{Jref java.lang.Process#destroyForcibly}}：超时后强制终止，可链式调用 `waitFor()`
- [`Process`](../index.md)：这个类型的全部成员
