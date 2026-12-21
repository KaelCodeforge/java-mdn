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

让当前线程在这个对象的监视器上**释放锁并等待**，直到被 `notify` / `notifyAll` 唤醒、被中断或（带超时的版本）超时。三个重载的差别只在等多久：

**通用规则**

- **必须持有这个对象的锁**：在 `synchronized(obj)` 里才能调 `obj.wait()`，否则抛 `IllegalMonitorStateException`。
- **进入 `wait` 就释放锁**：别的线程可以拿到锁干活，`wait` 醒来时要**重新竞争**才继续。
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

最多等 `timeoutMillis` 毫秒，没人唤醒也会自己回来——所以醒来**必须**重新检查条件，不能默认「醒了就是被通知了」。

`timeoutMillis` 为 `0` 表示无限期；负数抛 `IllegalArgumentException`。

### Object.wait(long timeoutMillis, int nanoseconds)

<span id="wait-long-int"></span>

```java
public final void wait(long timeoutMillis, int nanoseconds) throws InterruptedException
```

带纳秒补充的超时：实际等待时间约为 `timeoutMillis + nanoseconds`（`nanoseconds` 在 `[0, 999999]` 之外抛 `IllegalArgumentException`）。粒度上很少有系统能精确到纳秒，JVM 只保证**至少**等满要求的时间。

## 返回值

没有返回值。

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
