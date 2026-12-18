---
title: Runnable
compat: java.lang.Runnable
---

# Runnable

**`Runnable`** 是「可由线程执行的任务」接口：实现类必须定义一个无参的 `run()` 方法，线程启动后会调用它。它是函数式接口，可以直接用 lambda 表示。

```java
public interface Runnable
```

## 描述

`Runnable` 接口应当由这样的类实现：它的实例意图被某个线程执行。这个类必须定义一个不带参数、名为 `run` 的方法。

这个接口为希望在自己处于活动状态时执行代码的对象提供了一个通用协议。例如，`Thread` 类本身就实现了 `Runnable`。「处于活动状态」简单来说就是线程已经被启动、且尚未停止。

此外，`Runnable` 还提供了一种让类不必继承 `Thread` 也能被线程执行的方式：实现了 `Runnable` 的类可以实例化一个 `Thread` 对象并把自身作为 target 传给 `Thread` 构造器，从而在不继承 `Thread` 的前提下运行。在大多数情况下，如果你只打算覆写 `run()` 方法、不需要覆写 `Thread` 的其它方法，就应该使用 `Runnable`。这一点很重要：除非程序员打算修改或增强一个类的基本行为，否则不应当继承该类。

**和 `Thread` 子类的关系。** 传统写法有二：继承 `Thread` 并覆写 `run()`，或者实现 `Runnable` 再把任务交给 `Thread`。推荐后者，因为 Java 只有单继承，继承 `Thread` 会占用唯一的继承槽位；把「任务做什么」和「用什么线程执行」分开，任务还能复用于线程池等执行器。

**和 `Callable` 的对比。** `Runnable` 的 `run` 没有返回值，也不能声明受检异常；如果需要返回结果或抛出受检异常，应使用 `java.util.concurrent.Callable<V>`，它的 `call()` 返回 `V` 并声明 `throws Exception`。

**怎么用。** 可以直接调用 `runnable.run()` 在当前线程同步执行任务；也可以 `new Thread(runnable).start()` 让它在另一个线程执行。由于 `Runnable` 是函数式接口，`Runnable r = () -> System.out.println("hi");` 是常见写法。`run()` 的具体约定见 [`run()`](./run/index.md)。

## 示例

**lambda 写法与直接调用**

<!-- doctest java/lang/Runnable/RunnableBasics.java#lambda-run -->
```java
int[] lambdaRuns = {0};
Runnable lambda = () -> lambdaRuns[0]++;
lambda.run();
System.out.println("lambda 任务在 run() 中执行 -> " + (lambdaRuns[0] == 1));
// => lambda 任务在 run() 中执行 -> true
```
<!-- /doctest -->

**交给 `Thread` 在子线程执行**

<!-- doctest java/lang/Runnable/RunnableBasics.java#thread-with-runnable -->
```java
GreetingTask workerTask = new GreetingTask("Runnable");
Thread worker = new Thread(workerTask, "worker-thread");
worker.start();
worker.join();
System.out.println(workerTask.output);
// => Hello, Runnable（线程: worker-thread）
```
<!-- /doctest -->

**实现 `Runnable` 而不继承 `Thread`**

<!-- doctest java/lang/Runnable/RunnableBasics.java#implement-without-extending-thread -->
```java
GreetingTask task = new GreetingTask("直接调用");
task.run();
System.out.println(task.output);
// => Hello, 直接调用（线程: main）
System.out.println("GreetingTask 是 Thread 子类 -> " + ((Object) task instanceof Thread));
// => GreetingTask 是 Thread 子类 -> false
System.out.println("GreetingTask 实现了 Runnable -> " + (task instanceof Runnable));
// => GreetingTask 实现了 Runnable -> true
```
<!-- /doctest -->

**函数式接口：只有一个抽象方法**

<!-- doctest java/lang/Runnable/RunnableBasics.java#is-functional-interface -->
```java
System.out.println("Runnable 是接口 -> " + Runnable.class.isInterface());
// => Runnable 是接口 -> true
System.out.println("只有一个抽象方法 run -> "
        + (Runnable.class.getMethods().length == 1
        && "run".equals(Runnable.class.getMethods()[0].getName())));
// => 只有一个抽象方法 run -> true
```
<!-- /doctest -->

**`run` 中抛出的未受检异常直接向外传播**

<!-- doctest java/lang/Runnable/RunnableBasics.java#exception-in-run -->
```java
Runnable failing = () -> {
    throw new IllegalStateException("run 内部失败");
};
try {
    failing.run();
} catch (RuntimeException e) {
    System.out.println("直接调用 run 时异常向外传播 -> " + e.getClass().getSimpleName());
// => 直接调用 run 时异常向外传播 -> IllegalStateException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> run 内部失败
}
```
<!-- /doctest -->

**同一个任务可以复用并共享状态**

<!-- doctest java/lang/Runnable/RunnableBasics.java#shared-state -->
```java
int[] counter = {0};
Runnable increment = () -> counter[0]++;
increment.run();
increment.run();
increment.run();
System.out.println("执行三次后的计数 -> " + counter[0]);
// => 执行三次后的计数 -> 3
```
<!-- /doctest -->

{{Members java.lang.Runnable}}

## 版本兼容性

{{Compat java.lang.Runnable}}

{{MemberCompat java.lang.Runnable}}

## 参见

- [`run()`](./run/index.md) —— 唯一的抽象方法
- [`Thread`](../Thread/index.md) —— 实现 `Runnable`、负责启动线程的类
- [`ThreadLocal`](../ThreadLocal/index.md) —— 线程局部变量
- [`java.lang`](../index.md) —— 本包全部类型
