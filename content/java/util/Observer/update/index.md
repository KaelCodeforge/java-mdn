---
title: update()
compat: java.util.Observer#update
---

# update()

当被观察的对象发生变化时，`Observable` 会调用观察者的 `update` 方法，把这次变化通知给观察者。

`update` 是 `Observer` 的唯一方法，也是它的函数式方法。应用调用 `Observable` 对象的 `notifyObservers` 方法，让该对象的全部观察者都收到变化通知；每个已注册观察者的 `update` 会被调用一次。传入的 `Observable` 就是发生变化的对象本身，传入的 `argument` 就是 `notifyObservers` 调用方给出的附加参数。

```java
public abstract void update(java.util.Observable value, Object argument)
```

`Observer` 已被官方标记为废弃，新代码不建议再基于这套观察者机制设计事件通知。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>发生变化的可观察对象本身，也就是调用 <code>notifyObservers</code> 的那个 <code>Observable</code>。</dd>
<dt><code>argument</code></dt>
<dd>调用 <code>notifyObservers</code> 时传入的附加参数；无参重载 <code>notifyObservers()</code> 传入的是 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- 实现方不能主动触发这个方法，它只会由 `Observable` 在变更标记已置位时通过 `notifyObservers` 调用。
- 如果被观察对象没有处于「已变更」状态（未调用 `setChanged()`），`notifyObservers` 不发出通知，`update` 也不会被调用。
- `update` 声明为 `abstract`，实现 `Observer` 的类必须给出具体实现；由于接口只有一个抽象方法，也可以用 lambda 或方法引用实现。
- 多个观察者收到通知的顺序未作规定，不要依赖注册顺序。

## 示例

**用 lambda 实现 `update`，观察两个参数**

<!-- doctest java/util/Observer/ObserverBasics.java#update-basic -->
```java
Counter source = new Counter();
final Object[] seen = new Object[2];
Observer lambda = (observable, argument) -> {
    seen[0] = observable;
    seen[1] = argument;
};
source.addObserver(lambda);
source.increment();
source.notifyObservers("changed");
System.out.println("第一个参数就是被观察对象 -> " + (seen[0] == source));
// => 第一个参数就是被观察对象 -> true
System.out.println("第二个参数是 notifyObservers 传入的值 -> " + seen[1]);
// => 第二个参数是 notifyObservers 传入的值 -> changed
```
<!-- /doctest -->

**无参 `notifyObservers` 传入的附加参数是 `null`**

<!-- doctest java/util/Observer/ObserverBasics.java#update-no-arg -->
```java
Counter noArgSource = new Counter();
Recorder noArgRecorder = new Recorder("noArg");
noArgSource.addObserver(noArgRecorder);
noArgSource.increment();
noArgSource.notifyObservers();
System.out.println("无参 notifyObservers 时收到的参数 -> " + noArgRecorder.log);
// => 无参 notifyObservers 时收到的参数 -> [null]
```
<!-- /doctest -->

**未置位变更标记时 `update` 不会被调用**

<!-- doctest java/util/Observer/ObserverBasics.java#update-unchanged -->
```java
Counter unchanged = new Counter();
Recorder quiet = new Recorder("quiet");
unchanged.addObserver(quiet);
unchanged.notifyObservers("不会被送达");
System.out.println("未调用 setChanged 时通知，日志为空 -> [" + quiet.log + "]");
// => 未调用 setChanged 时通知，日志为空 -> []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Observer#update}}

## 参见

- [`Observer`](../index.md)：这个类型的全部成员
- {{Jref java.util.Observable#notifyObservers}}：触发本方法的通知入口
- {{Jref java.util.Observable#setChanged}}：通知前必须置位的变更标记
- {{Jref java.util.Observable#addObserver}}：注册观察者
- [`Observable`](../../Observable/index.md)：被观察对象
