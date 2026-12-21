---
title: notifyObservers()
compat: java.util.Observable#notifyObservers
---

# notifyObservers()

```java
public void notifyObservers()
public void notifyObservers(Object argument)
```

## 描述

> **已废弃**：`Observable` 与 `Observer` 已废弃，本成员随之废弃，新代码不应再使用。

`Observable` 的 `notifyObservers` 在对象处于「已变更」状态时通知所有观察者，随后清除变更标记。它有两个重载：

- `notifyObservers()`：把 `null` 作为附加参数传给观察者，相当于调用 `notifyObservers(null)`。
- `notifyObservers(Object argument)`：把调用方给出的对象原样传给观察者。

通知是否发出取决于 `hasChanged()`：如果本对象没有变更（`hasChanged()` 返回 `false`），两个重载都**什么也不做**，也不会清除任何东西。若 `hasChanged()` 为 `true`，则通知全部观察者，然后调用 `clearChanged()` 表示本对象不再处于已变更状态。

每个观察者的 `update` 方法都会被调用，接收两个参数：本可观察对象自身，以及附加参数。无参重载传入的附加参数是 `null`；带参数重载传入的就是 `arg` 本身。多个观察者收到通知的顺序未作规定，详见类说明。

## 参数

<dl class="api-list">
<dt><code>argument</code></dt>
<dd>带参数重载要随通知传给观察者的任意对象，观察者的 <code>update</code> 会在第二个参数里收到它；可以是 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参通知与变更标记**

<!-- doctest java/util/Observable/ObservableOps.java#notify-observers-no-arg -->
```java
Counter noArgCounter = new Counter();
Recorder noArgRecorder = new Recorder("recorder");
noArgCounter.addObserver(noArgRecorder);
noArgCounter.increment();
noArgCounter.clearChangedDirectly();
noArgCounter.notifyObservers();
System.out.println("未 setChanged 时通知，收到: " + noArgRecorder.log);
// => 未 setChanged 时通知，收到: 
noArgCounter.increment();
noArgCounter.notifyObservers();
System.out.println("setChanged 后无参通知，收到: " + noArgRecorder.log);
// => setChanged 后无参通知，收到: [null]
System.out.println("通知后 hasChanged: " + noArgCounter.hasChanged());
// => 通知后 hasChanged: false
```
<!-- /doctest -->

第一次通知前标记已被清除，所以观察者日志仍为空；重新 `setChanged()` 后再调用无参 `notifyObservers()`，观察者收到的附加参数是 `null`，通知完成后 `hasChanged()` 变为 `false`。

**带上附加参数通知多个观察者**

<!-- doctest java/util/Observable/ObservableOps.java#notify-observers-arg -->
```java
Counter argCounter = new Counter();
Recorder r1 = new Recorder("r1");
Recorder r2 = new Recorder("r2");
argCounter.addObserver(r1);
argCounter.addObserver(r2);
argCounter.increment();
argCounter.notifyObservers("新值=" + argCounter.value());
System.out.println("r1 收到: " + r1.log);
// => r1 收到: [新值=1]
System.out.println("r2 收到: " + r2.log);
// => r2 收到: [新值=1]
System.out.println("hasChanged 已自动清为: " + argCounter.hasChanged());
// => hasChanged 已自动清为: false
```
<!-- /doctest -->

两个观察者都收到了字符串参数，并且通知结束后标记已自动清除。

## 版本兼容性

{{Compat java.util.Observable#notifyObservers, java.util.Observable#notifyObservers-Object}}

## 参见

- {{Jref java.util.Observable#setChanged}}：通知前必须先标记对象已变更
- {{Jref java.util.Observable#hasChanged}}：决定是否发出通知的判断条件
- {{Jref java.util.Observable#clearChanged}}：通知后自动调用以复位标记
- {{Jref java.util.Observable#addObserver}}：注册接收通知的观察者
- [`Observable`](../index.md)：这个类型的全部成员
