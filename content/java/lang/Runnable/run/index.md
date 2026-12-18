---
title: run()
compat: java.lang.Runnable#run
---

# run()

`Runnable` 的唯一抽象方法。当实现了 `Runnable` 接口的对象被用来创建线程时，启动该线程会导致对象的 `run` 方法在那个单独执行的线程中被调用。

```java
public abstract void run()
```

## 返回值

没有返回值。

## 说明

`run` 方法的一般约定（general contract）是：它可以执行任何操作（may take any action whatsoever）。

几个值得注意的点：

- **直接调用 `run()` 不会创建线程**：它和普通方法调用一样，在当前线程中同步执行；只有通过 `Thread.start()`（或线程池提交任务）才会在新线程中调用它。
- **`run()` 不声明受检异常**：任务里如果抛出了受检异常，必须自行 `try/catch` 处理；未受检异常会直接向外传播（在线程中执行时，会交给线程的未捕获异常处理器）。
- **`run()` 可以被多次调用**：同一个 `Runnable` 对象传给多个线程或多次 `run()`，方法体就会执行多次，任务对象中的可变状态需要自行保证线程安全。
- 通常用 lambda 或匿名类实现本方法，见 [`Runnable`](../index.md) 类页的示例。

## 示例

**直接调用：在当前线程执行**

<!-- doctest java/lang/Runnable/RunnableRun.java#run-direct -->
```java
Countdown countdown = new Countdown(3);
countdown.run();
System.out.println(countdown.output);
// => 倒计时 3
// => 倒计时 2
// => 倒计时 1
// => 任务完成，线程 -> main
```
<!-- /doctest -->

**放入 `Thread`：在子线程执行**

<!-- doctest java/lang/Runnable/RunnableRun.java#run-in-new-thread -->
```java
Countdown countdownTask = new Countdown(2);
Runnable runnable = countdownTask;
Thread thread = new Thread(runnable, "countdown-thread");
thread.start();
thread.join();
System.out.println(countdownTask.output);
// => 倒计时 2
// => 倒计时 1
// => 任务完成，线程 -> countdown-thread
```
<!-- /doctest -->

**lambda 实现**

<!-- doctest java/lang/Runnable/RunnableRun.java#run-lambda -->
```java
int[] runs = {0};
Runnable r = () -> runs[0]++;
r.run();
System.out.println("无参、无返回值的方法体执行次数 -> " + runs[0]);
// => 无参、无返回值的方法体执行次数 -> 1
System.out.println("run 的返回类型是 void");
// => run 的返回类型是 void
```
<!-- /doctest -->

**抛出未受检异常**

<!-- doctest java/lang/Runnable/RunnableRun.java#run-exception -->
```java
Runnable bad = () -> {
    throw new IllegalArgumentException("任务参数非法");
};
try {
    bad.run();
} catch (IllegalArgumentException e) {
    System.out.println("run 抛出未受检异常 -> " + e.getClass().getSimpleName());
// => run 抛出未受检异常 -> IllegalArgumentException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 任务参数非法
}
```
<!-- /doctest -->

**同一实例多次执行**

<!-- doctest java/lang/Runnable/RunnableRun.java#run-multiple-times -->
```java
int[] counted = {0};
Runnable reusable = () -> counted[0]++;
reusable.run();
reusable.run();
System.out.println("同一个 Runnable 被调用次数 -> " + counted[0]);
// => 同一个 Runnable 被调用次数 -> 2
```
<!-- /doctest -->

**确认运行在线程中**

<!-- doctest java/lang/Runnable/RunnableRun.java#run-thread-identity -->
```java
final Thread caller = Thread.currentThread();
Thread newThread = new Thread(new Runnable() {
    public void run() {
        System.out.println("运行在独立线程中 -> " + (Thread.currentThread() != caller));
// => 运行在独立线程中 -> true
        System.out.println("当前线程名 -> " + Thread.currentThread().getName());
// => 当前线程名 -> custom-name
    }
}, "custom-name");
newThread.start();
newThread.join();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runnable#run}}

## 参见

- [`Runnable`](../index.md) —— 这个类型的全部成员
- [`Thread`](../../Thread/index.md) —— 启动线程时调用 `run`
- {{Jref java.lang.Thread#run}} —— `Thread` 自身的 `run` 方法
