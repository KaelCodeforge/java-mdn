---
title: deleteObserver()
compat: java.util.Observable#deleteObserver
---

# deleteObserver()

```java
public void deleteObserver(java.util.Observer value)
```

## 描述

> **已废弃**：`Observable` 与 `Observer` 已废弃，本成员随之废弃，新代码不应再使用。

`Observable` 的 `deleteObserver` 从本对象的观察者集合中删除一个观察者；之后的通知不会再发给它。

匹配依据是观察者的 `equals` 方法。向该方法传入 `null` 不会产生任何效果，也不会抛出异常；删除一个本来就没有注册过的观察者同样只是无操作。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要删除的观察者；可以为 <code>null</code>，此时不做任何事。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**删除已注册、未注册的观察者与 null**

<!-- doctest java/util/Observable/ObservableOps.java#delete-observer -->
```java
Counter deleteCounter = new Counter();
Recorder observer = new Recorder("o");
deleteCounter.addObserver(observer);
deleteCounter.deleteObserver(observer);
System.out.println("删除已注册的观察者后: " + deleteCounter.countObservers());
// => 删除已注册的观察者后: 0
deleteCounter.addObserver(observer);
deleteCounter.deleteObserver(null);
System.out.println("deleteObserver(null) 无效果，仍为: " + deleteCounter.countObservers());
// => deleteObserver(null) 无效果，仍为: 1
deleteCounter.deleteObserver(new Recorder("未注册"));
System.out.println("删除未注册的观察者后: " + deleteCounter.countObservers());
// => 删除未注册的观察者后: 1
```
<!-- /doctest -->

传入 `null` 和传入未注册的观察者都不会改变观察者数量。

## 版本兼容性

{{Compat java.util.Observable#deleteObserver}}

## 参见

- {{Jref java.util.Observable#addObserver}}：注册观察者
- {{Jref java.util.Observable#deleteObservers}}：一次清空全部观察者
- {{Jref java.util.Observable#countObservers}}：查看删除后的观察者数量
- [`Observable`](../index.md)：这个类型的全部成员
