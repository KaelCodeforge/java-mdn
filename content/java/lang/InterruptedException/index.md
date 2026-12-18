---
title: InterruptedException
compat: java.lang.InterruptedException
---

# InterruptedException

**`InterruptedException`** 表示线程正在等待、睡眠或处于其他被占用的状态时被中断了，中断可以发生在活动开始之前，也可以发生在活动进行之中。

```java
public class InterruptedException extends Exception
```

## 描述

当线程在等待、睡眠或忙于其他事情时被 `interrupt()` 中断，相关方法会抛出 `InterruptedException`。它是受检异常（继承自 `Exception`），调用可能抛出它的方法时，要么用 `try` / `catch` 处理，要么在方法签名上声明 `throws InterruptedException`。

**中断与中断状态。** `Thread.interrupt()` 不会强行停止线程，而是给目标线程设置中断标志，并唤醒它正在阻塞等待的操作。对于 `Thread.sleep`、`Object.wait`、`Thread.join` 这类可中断的阻塞方法，JDK 的约定是：

- 发现线程已被中断时，方法抛出 `InterruptedException`；
- 抛出异常的同时**清除**中断状态，所以捕获异常后 `Thread.currentThread().isInterrupted()` 返回 `false`。如果捕获后仍然希望上层知道线程被中断过，应当再次调用 `Thread.currentThread().interrupt()` 把标志补回去，或者直接把异常继续向上抛出。

**主动检查中断。** 有时方法本身不阻塞，但希望在进入耗时操作前响应中断。javadoc 给出了标准的写法：用 `Thread.interrupted()` 测试并清除当前线程的中断状态，如果已被中断就立即抛出 `InterruptedException`。

```java
if (Thread.interrupted())  // 读取中断状态并清除它
    throw new InterruptedException();
```

**常见抛出点。** `Thread.sleep`、`Object.wait`、`Thread.join`、`Thread` 上可中断的等待方法，以及 `java.util.concurrent` 里支持中断的阻塞方法；`Future.get`、`BlockingQueue.take` 等等待操作也会在等待期间被中断时抛出它（具体看各方法的文档）。它们背后的共同约定就是：响应中断、抛出这个异常、清除中断状态。

**怎么处理。** 最常见的策略有两种：一是就地恢复中断状态（捕获后重新 `interrupt()`）或直接向上抛出，把中断交给上层；二是在明确知道当前操作可以取消时，做必要的清理后结束当前任务。不要既不处理也不恢复中断状态就让异常消失，那样会让上层失去取消信号。

**构造对象。** 它有两个构造器：无参构造器创建一个没有详细消息的实例，`InterruptedException(String)` 保存详细消息，详见 [`InterruptedException(...)`](constructors/index.md)。

## 示例

**睡眠时被中断**

<!-- doctest java/lang/InterruptedException/InterruptedExceptionBasics.java#sleep-interrupted -->
```java
Thread.currentThread().interrupt();
try {
    Thread.sleep(1000);
} catch (InterruptedException e) {
    System.out.println("sleep 被中断 -> " + e.getClass().getName());
// => sleep 被中断 -> java.lang.InterruptedException
    System.out.println("是 Exception -> " + (e instanceof Exception));
// => 是 Exception -> true
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> sleep interrupted
}
```
<!-- /doctest -->

第一次调用 `Thread.sleep` 前先把自己标记为已中断：阻塞方法发现中断标志后立即抛出 `InterruptedException`，不会真的睡满一秒。

**抛出后中断状态被清除**

<!-- doctest java/lang/InterruptedException/InterruptedExceptionBasics.java#interrupted-flag-cleared -->
```java
System.out.println("捕获后 isInterrupted() -> " + Thread.currentThread().isInterrupted());
// => 捕获后 isInterrupted() -> false
System.out.println("Thread.interrupted() -> " + Thread.interrupted());
// => Thread.interrupted() -> false
Thread.currentThread().interrupt();
if (Thread.interrupted()) {
    System.out.println("Thread.interrupted() 读到中断并清除了标志 -> 可以抛 InterruptedException");
// => Thread.interrupted() 读到中断并清除了标志 -> 可以抛 InterruptedException
}
```
<!-- /doctest -->

**等待时被中断**

<!-- doctest java/lang/InterruptedException/InterruptedExceptionBasics.java#wait-interrupted -->
```java
Object lock = new Object();
Thread.currentThread().interrupt();
try {
    synchronized (lock) {
        lock.wait();
    }
} catch (InterruptedException e) {
    System.out.println("wait 被中断 -> " + e.getClass().getSimpleName());
// => wait 被中断 -> InterruptedException
    System.out.println("捕获后再次 isInterrupted() -> " + Thread.currentThread().isInterrupted());
// => 捕获后再次 isInterrupted() -> false
}
```
<!-- /doctest -->

{{Members java.lang.InterruptedException}}

## 版本兼容性

{{Compat java.lang.InterruptedException}}

{{MemberCompat java.lang.InterruptedException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Exception`](../Exception/index.md) —— 直接父类，受检异常的基类
- [`Thread`](../Thread/index.md) —— 提供 `sleep`、`interrupt`、`join` 等线程操作
- {{Jref java.lang.Thread#interrupt}} —— 设置线程的中断标志并唤醒阻塞操作
- {{Jref java.lang.Thread#sleep}} —— 睡眠期间被中断会抛出本异常
- {{Jref java.lang.Object#wait}} —— 等待通知期间被中断会抛出本异常
- [`InterruptedException(...)`](constructors/index.md) —— 两个构造器
