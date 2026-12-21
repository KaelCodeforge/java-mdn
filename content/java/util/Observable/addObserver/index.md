---
title: addObserver()
compat: java.util.Observable#addObserver
---

# addObserver()

```java
public void addObserver(java.util.Observer value)
```

## 描述

> **已废弃**：`Observable` 与 `Observer` 已废弃，本成员随之废弃，新代码不应再使用。

`Observable` 的 `addObserver` 把一个观察者加入本对象的观察者集合，前提是集合中还没有与它相同的观察者。

判断是否是「同一个观察者」依据的是观察者的 `equals` 方法：已经存在一个与参数 `equals` 返回 `true` 的观察者时，不会重复添加。多个观察者收到通知的顺序未作规定，详见类说明。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要加入的观察者，必须实现 <code>Observer</code> 接口。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 参数 `value` 为 `null` | `NullPointerException` |

## 示例

**注册观察者、重复注册与 null**

<!-- doctest java/util/Observable/ObservableOps.java#add-observer -->
```java
Counter addCounter = new Counter();
Recorder firstObserver = new Recorder("first");
Recorder secondObserver = new Recorder("second");
addCounter.addObserver(firstObserver);
addCounter.addObserver(secondObserver);
System.out.println("添加两个后观察者数: " + addCounter.countObservers());
// => 添加两个后观察者数: 2
addCounter.addObserver(firstObserver);
System.out.println("重复添加同一实例后仍为: " + addCounter.countObservers());
// => 重复添加同一实例后仍为: 2
try {
    addCounter.addObserver(null);
} catch (NullPointerException e) {
    System.out.println("addObserver(null) 抛 " + e.getClass().getSimpleName());
// => addObserver(null) 抛 NullPointerException
}
```
<!-- /doctest -->

同一个实例再加一次不会让计数变成 `3`，仍是 `2`；传入 `null` 直接抛出 `NullPointerException`。

## 版本兼容性

{{Compat java.util.Observable#addObserver}}

## 参见

- {{Jref java.util.Observable#deleteObserver}}：删除一个观察者
- {{Jref java.util.Observable#countObservers}}：查看当前观察者数量
- [`Observable`](../index.md)：这个类型的全部成员
