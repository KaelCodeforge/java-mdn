---
title: Timer(...)
compat: java.util.Timer#constructors
---

# Timer(...)

```java
public Timer()
public Timer(String name)
public Timer(String name, boolean isDaemon)
public Timer(boolean isDaemon)
```

## 描述

`Timer` 的构造器重载组：每个构造器都会创建并启动一个后台定时器线程，可以选择线程名称以及是否把它设为守护线程。

- 不指定名称时，线程名由实现自动生成；
- 不指定 `isDaemon` 时，关联线程**不是**守护线程，可能阻止应用退出；
- 守护线程适用于那些在应用运行期间必须持续执行、但不应当延长应用寿命的周期性「维护活动」。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>关联线程的名称。为 <code>null</code> 时抛 <code>NullPointerException</code>。</dd>
<dt><code>isDaemon</code></dt>
<dd>为 <code>true</code> 时关联线程作为守护线程运行。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `name` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Timer/TimerBasics.java#constructors-basic -->
```java
final Timer named = new Timer("ctor-demo-named");
Thread namedThread = findThread("ctor-demo-named");
System.out.println("Timer(String) 关联线程名 -> " + (namedThread != null));
// => Timer(String) 关联线程名 -> true
System.out.println("默认不是守护线程 -> " + (namedThread != null && !namedThread.isDaemon()));
// => 默认不是守护线程 -> true
named.cancel();

final Timer daemon = new Timer("ctor-demo-daemon", true);
Thread daemonThread = findThread("ctor-demo-daemon");
System.out.println("Timer(String, boolean) 是守护线程 -> " + (daemonThread != null && daemonThread.isDaemon()));
// => Timer(String, boolean) 是守护线程 -> true
daemon.cancel();

final Timer defaultTimer = new Timer();
final CountDownLatch defaultLatch = new CountDownLatch(1);
defaultTimer.schedule(new TimerTask() {
    public void run() {
        defaultLatch.countDown();
    }
}, 10);
System.out.println("Timer() 创建后可以正常调度 -> " + defaultLatch.await(2, TimeUnit.SECONDS));
// => Timer() 创建后可以正常调度 -> true
defaultTimer.cancel();

final Timer daemonOnly = new Timer(true);
final CountDownLatch daemonLatch = new CountDownLatch(1);
daemonOnly.schedule(new TimerTask() {
    public void run() {
        daemonLatch.countDown();
    }
}, 10);
System.out.println("Timer(boolean) 创建后可以正常调度 -> " + daemonLatch.await(2, TimeUnit.SECONDS));
// => Timer(boolean) 创建后可以正常调度 -> true
daemonOnly.cancel();

try {
    new Timer(null);
} catch (NullPointerException ex) {
    System.out.println("Timer((String) null) -> " + ex.getClass().getSimpleName());
// => Timer((String) null) -> NullPointerException
}
try {
    new Timer(null, true);
} catch (NullPointerException ex) {
    System.out.println("Timer(null, true) -> " + ex.getClass().getSimpleName());
// => Timer(null, true) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Timer#Timer, java.util.Timer#Timer-String, java.util.Timer#Timer-String-boolean, java.util.Timer#Timer-boolean}}

## 参见

- {{Jref java.util.Timer#cancel}} —— 终止定时器并丢弃待执行任务
- {{Jref java.util.Timer#purge}} —— 清理已取消的任务
- [`Timer`](../index.md) —— 这个类型的全部成员
