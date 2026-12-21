---
title: wait()
compat: java.lang.Object#wait
---

# wait()

```java
public final void wait() throws InterruptedException

public final void wait(long timeoutMillis) throws InterruptedException

public final void wait(long timeoutMillis, int nanoseconds) throws InterruptedException
```

## 描述

让当前线程在这个对象的监视器上**释放锁并等待**，直到被 `notify` / `notifyAll` 唤醒、被中断或（带超时的版本）超时。无参的 `wait()` 行为与 `wait(0)` 完全相同。三个重载的差别只在等多久：

**通用规则**

- **必须持有这个对象的锁**：在 `synchronized(obj)` 里才能调 `obj.wait()`，否则抛 `IllegalMonitorStateException`。每个重载都只能由当前持有此对象监视器的线程调用；`notify` 方法描述了线程可以成为监视器持有者的方式。
- **进入 `wait` 就释放锁，并且只释放此对象的锁**：别的线程可以拿到锁干活，`wait` 醒来时要**重新竞争**才继续。`wait` 把当前线程放入此对象的等待集时，只解锁此对象；当前线程可能同步持有的任何其他对象在等待期间仍然保持锁定。
- **醒来后同步状态恢复原样**：线程从等待集中移除并重新参与线程调度，重新获得此对象的监视器控制权后，它对此对象的所有同步声明都恢复到调用 `wait` 时的状态，然后从 `wait` 返回。
- **被中断会抛异常**：如果当前线程在等待通知之前或等待期间被任何线程中断，则抛出 `InterruptedException`。该异常要等到此对象的锁状态按上述方式恢复之后才会抛出；抛出时，当前线程的*中断状态*会被清除。
- **醒来要重新检查条件**：`wait` 可能**虚假唤醒**（没人 notify 也醒），所以条件必须写进 `while` 循环，醒了再查一遍：

```java
synchronized (lock) {
    while (!条件成立) {          // 永远是 while，不是 if
        lock.wait();
    }
    // 条件成立，干活
}
```

**不持锁就调用**

不持有这个对象的锁就调用 `wait()`，会直接抛 `IllegalMonitorStateException`。

**日常代码别直接用它**

`wait` / `notify` 是监视器模型的底层原语，正确使用要同时处理好锁、条件、虚假唤醒和中断。`java.util.concurrent` 里的 `BlockingQueue`、`Condition`、`CountDownLatch` 封装了同一套能力，出错的余地小得多。

### Object.wait()

<span id="wait-void"></span>

```java
public final void wait() throws InterruptedException
```

无限期等待，只能被 `notify` / `notifyAll` 或中断唤醒。示例里用的就是它。

### Object.wait(long timeoutMillis)

<span id="wait-long"></span>

```java
public final void wait(long timeoutMillis) throws InterruptedException
```

让当前线程等待，直到另一个线程为此对象调用 `notify()` 或 `notifyAll()`，或者经过指定的时间。

当前线程（记为 T）把自己放入此对象的等待集，并放弃对此对象的所有同步声明；线程 T 因线程调度目的被禁用并休眠，直到发生以下四件事之一：

- 其他某个线程为此对象调用 `notify` 方法，且线程 T 碰巧被任意选为要唤醒的线程；
- 其他某个线程为此对象调用 `notifyAll` 方法；
- 其他某个线程中断线程 T；
- 指定的实际时间大约已经过去。但如果 `timeout` 为零，则不考虑实际时间，线程只是等待直到被通知。

线程 T 随后从等待集中移除并重新启用线程调度，按通常方式与其他线程竞争同步此对象的权利；获得控制权后，它对此对象的所有同步声明恢复到调用 `wait` 前的状态，然后从 `wait` 返回。因此返回时，对象和线程 T 的同步状态与调用 `wait` 时完全相同。

线程也可能在没有被通知、没有中断、也没有超时的情况下醒来，这称为*虚假唤醒*（spurious wakeup）。虽然实践中很少发生，但应用必须通过测试本应导致线程唤醒的条件、并在条件不满足时继续等待来防范它——也就是始终在循环中等待。

最多等 `timeoutMillis` 毫秒，没人唤醒也会自己回来——所以醒来**必须**重新检查条件，不能默认「醒了就是被通知了」。`timeoutMillis` 为 `0` 表示无限期；负数抛 `IllegalArgumentException`。

### Object.wait(long timeoutMillis, int nanoseconds)

<span id="wait-long-int"></span>

```java
public final void wait(long timeoutMillis, int nanoseconds) throws InterruptedException
```

让当前线程等待，直到另一个线程为此对象调用 `notify()` 或 `notifyAll()`，或其他线程中断当前线程，或经过一定的实际时间。它与单参数的 `wait(long)` 类似，但允许更精细地控制放弃通知前等待的时间：以纳秒计量的实际时间为 `1000000 * timeout + nanos`。在所有其他方面，该方法与单参数的 `wait(long)` 行为相同；特别地，`wait(0, 0)` 与 `wait(0)` 含义相同。超时时间为 `timeout` 毫秒加上 `nanoseconds` 纳秒，线程据此释放监视器所有权并等待通知或超时，然后等待重新获得监视器所有权并继续执行。

带纳秒补充的超时：实际等待时间约为 `timeoutMillis + nanoseconds`（`nanoseconds` 在 `[0, 999999]` 之外抛 `IllegalArgumentException`；`timeoutMillis` 为负数也抛 `IllegalArgumentException`）。粒度上很少有系统能精确到纳秒，JVM 只保证**至少**等满要求的时间。

## 参数

<dl class="api-list">
<dt><code>timeout</code></dt>
<dd>等待的最长时间，单位为毫秒（适用于带超时的重载）。</dd>
<dt><code>nanoseconds</code></dt>
<dd>额外等待的时间，单位为纳秒，取值范围为 0–999999（适用于 <code>wait(long, int)</code> 重载）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程不是此对象监视器的持有者 | `IllegalMonitorStateException` |
| `timeout` 的值为负数（带超时的重载） | `IllegalArgumentException` |
| `nanoseconds` 的值不在 0–999999 范围内（三参重载） | `IllegalArgumentException` |
| 当前线程在等待通知之前或等待期间被任何线程中断 | `InterruptedException`（抛出时清除当前线程的中断状态） |

## 示例

**不持锁就调用**

<!-- doctest java/lang/Object/ObjectWait.java#wait-illegal-monitor -->
```java
final Object lock = new Object();
boolean waitThrew = false;
try {
    lock.wait();
} catch (IllegalMonitorStateException e) {
    waitThrew = true;
}
System.out.println("不持锁就调 wait()，抛 IllegalMonitorStateException：" + waitThrew);
// => 不持锁就调 wait()，抛 IllegalMonitorStateException：true
boolean notifyThrew = false;
try {
    lock.notify();
} catch (IllegalMonitorStateException e) {
    notifyThrew = true;
}
System.out.println("不持锁就调 notify()，同样抛 IllegalMonitorStateException：" + notifyThrew);
// => 不持锁就调 notify()，同样抛 IllegalMonitorStateException：true
```
<!-- /doctest -->

**三个重载的真实签名**

无参版和纳秒版直接看签名；毫秒版用稳定事实描述（`native` 修饰在版本间有差异，这里不打印签名文本）：

<!-- doctest java/lang/Object/ObjectWait.java#wait-signature -->
```java
Method w0 = Object.class.getDeclaredMethod("wait");
Method w1 = Object.class.getDeclaredMethod("wait", long.class);
Method w2 = Object.class.getDeclaredMethod("wait", long.class, int.class);
System.out.println(w0.toGenericString());
// => public final void java.lang.Object.wait() throws java.lang.InterruptedException
System.out.println("wait(long) 的参数：" + w1.getParameterTypes()[0].getSimpleName()
        + "（毫秒），final 修饰：" + Modifier.isFinal(w1.getModifiers()));
// => wait(long) 的参数：long（毫秒），final 修饰：true
System.out.println(w2.toGenericString());
// => public final void java.lang.Object.wait(long,int) throws java.lang.InterruptedException
```
<!-- /doctest -->

**wait(long) 超时醒来**

<!-- doctest java/lang/Object/ObjectWait.java#wait-timeout -->
```java
Object lock3 = new Object();
long t0 = System.nanoTime();
synchronized (lock3) {
    lock3.wait(50);      // 最多等 50ms，没人 notify 也会自己醒来
}
long elapsed = (System.nanoTime() - t0) / 1_000_000;
System.out.println("等满了吗（40ms <= 实际耗时 < 5000ms）：" + (elapsed >= 40 && elapsed < 5000));
// => 等满了吗（40ms <= 实际耗时 < 5000ms）：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Object#wait, java.lang.Object#wait-long, java.lang.Object#wait-long-int}}

## 参见

- [notify](../notify/) / [notifyAll](../notifyAll/) —— 唤醒的另一侧
- [Thread](../../Thread/index.md) —— 线程本体的协作 API（`join` / `sleep`）
