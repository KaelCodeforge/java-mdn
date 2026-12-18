---
title: getListener()
compat: java.util.EventListenerProxy#getListener
---

# getListener()

```java
public T getListener()
```

## 描述

返回与这个代理关联的监听器，也就是构造代理时传入、由父类保存的那个对象。

## 返回值

返回被包装的监听器，类型为 `T`（即该代理声明的监听器类型参数）。每次调用返回的都是构造时传入的同一个引用，不会新建代理或副本；调用方需要先确认拿到的是不是目标类型的监听器，再直接使用它。

## 示例

取回监听器并与构造时传入的对象比较身份，再直接调用监听器上的方法。

<!-- doctest java/util/EventListenerProxy/EventListenerProxyBasics.java#getListener-basic -->
```java
final GreetingListener getTarget = new GreetingListener() {
    public String greet(String who) {
        return "世界，" + who;
    }
};
GreetingListenerProxy p = new GreetingListenerProxy("zh", getTarget);
GreetingListener got = p.getListener();
System.out.println("返回构造时传入的同一引用: " + (got == getTarget));
// => 返回构造时传入的同一引用: true
System.out.println("多次调用返回同一个对象: " + (p.getListener() == p.getListener()));
// => 多次调用返回同一个对象: true
System.out.println("直接用取出的监听器工作: " + got.greet("读者"));
// => 直接用取出的监听器工作: 世界，读者
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EventListenerProxy#getListener}}

## 参见

- {{Jref java.util.EventListenerProxy#EventListenerProxy}} —— 同类的构造器，放在一起看更清楚
- [`EventListenerProxy`](../index.md) —— 这个类型的全部成员
