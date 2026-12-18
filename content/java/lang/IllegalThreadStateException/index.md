---
title: IllegalThreadStateException
compat: java.lang.IllegalThreadStateException
---

# IllegalThreadStateException

**`IllegalThreadStateException`** 表示线程当前的状态不允许执行所请求的操作，例如对一个已经启动过的线程再次调用 `start`。

```java
public class IllegalThreadStateException extends IllegalArgumentException
```

## 描述

当线程不处于执行所请求操作所需的状态时抛出 `IllegalThreadStateException`。javadoc 举的例子是 `Thread` 的 `suspend` 与 `resume` 方法：对已经结束的线程，或者尚未启动的线程调用这些方法，线程状态就不适合该操作。类似地，一个 `Thread` 对象只能启动一次：`start()` 的约定写明「绝不能启动一个线程超过一次」，已经启动过的线程（即使它已经运行结束进入 TERMINATED 状态）再次调用 `start()` 也会抛出这个异常。

**它是 `IllegalArgumentException` 的子类。** 继承链是 `IllegalThreadStateException` → `IllegalArgumentException` → `RuntimeException` → `Exception` → `Throwable`，属于非受检异常，不需要在方法签名里声明 `throws`。需要统一处理「参数非法」时，可以用 `catch (IllegalArgumentException e)` 接住它。

**它表示调用时机或线程生命周期状态不对，而不是参数值不对。** 遇到它时应检查线程生命周期：是否重复调用了 `start()`，是否对已经终止的线程调用了只允许在存活期间调用的方法。线程结束后无法原地重启，需要重新创建一个 `Thread` 对象。

**与其他线程相关异常的区别：**

| 异常 | 触发条件 |
|---|---|
| `IllegalThreadStateException` | 线程当前生命周期状态不允许该操作，如重复 `start()` |
| `IllegalMonitorStateException` | 未持有对象监视器就调用 `wait` / `notify` / `notifyAll` |
| `InterruptedException` | 线程在 `wait`、`sleep`、`join` 等等待期间被中断，受检异常 |

**构造对象。** 它有两个构造器：无参构造器和 `IllegalThreadStateException(String)`，详见 [`IllegalThreadStateException(...)`](constructors/)。

## 示例

**重复调用 `start()`**

<!-- doctest java/lang/IllegalThreadStateException/IllegalThreadStateExceptionBasics.java#thread-start-twice -->
```java
Thread thread = new Thread(new Runnable() {
    public void run() {
        System.out.println("线程体执行完毕");
// => 线程体执行完毕
    }
});
thread.start();
try {
    thread.join();
} catch (InterruptedException e) {
    System.out.println("被中断 -> " + e.getClass().getName());
// => 线程已结束 -> true
}
System.out.println("线程已结束 -> " + (thread.getState() == Thread.State.TERMINATED));
// => 已结束的线程再次 start -> java.lang.IllegalThreadStateException
try {
    thread.start();
} catch (IllegalThreadStateException e) {
    System.out.println("已结束的线程再次 start -> " + e.getClass().getName());
// => 是 IllegalArgumentException -> true
    System.out.println("是 IllegalArgumentException -> " + (e instanceof IllegalArgumentException));
}
```
<!-- /doctest -->

**按 `IllegalArgumentException` 捕获**

<!-- doctest java/lang/IllegalThreadStateException/IllegalThreadStateExceptionBasics.java#caught-as-illegal-argument -->
```java
try {
    throw new IllegalThreadStateException("线程当前状态不允许该操作");
} catch (IllegalArgumentException e) {
    System.out.println("按 IllegalArgumentException 捕获 -> " + e.getClass().getSimpleName());
// => 按 IllegalArgumentException 捕获 -> IllegalThreadStateException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 线程当前状态不允许该操作
}
```
<!-- /doctest -->

{{Members java.lang.IllegalThreadStateException}}

## 版本兼容性

{{Compat java.lang.IllegalThreadStateException}}

{{MemberCompat java.lang.IllegalThreadStateException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`IllegalArgumentException`](../IllegalArgumentException/index.md) —— 直接父类
- [`IllegalMonitorStateException`](../IllegalMonitorStateException/index.md) —— 未持有监视器就调用 `wait` / `notify`
- {{Jref java.lang.Thread#start}} —— 一个线程只能启动一次，重复调用抛本异常
- {{Jref java.lang.Thread#join}} —— 等待线程结束，再检查其状态
