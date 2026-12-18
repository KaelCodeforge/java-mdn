---
title: EventListenerProxy(...)
compat: java.util.EventListenerProxy#EventListenerProxy
---

# EventListenerProxy(...)

```java
public EventListenerProxy(T listener)
```

## 描述

为指定的监听器创建一个包装代理，把监听器引用保存到代理对象中，供子类附加自己的参数。

## 参数

<dl class="api-list">
<dt><code>listener</code></dt>
<dd>被包装的监听器对象。代理只保存它的引用，不复制也不克隆；之后可通过 <code>getListener()</code> 取回。</dd>
</dl>

## 返回值

没有返回值。

## 示例

通过子类构造器调用 `super(listener)`，验证代理确实持有传入的那个监听器对象。

<!-- doctest java/util/EventListenerProxy/EventListenerProxyBasics.java#EventListenerProxy-ctor -->
```java
final GreetingListener ctorTarget = new GreetingListener() {
    public String greet(String who) {
        return "Hello, " + who;
    }
};
EventListenerProxy<GreetingListener> proxy = new GreetingListenerProxy("en", ctorTarget);
System.out.println("构造后 getListener() 是传入的监听器: " + (proxy.getListener() == ctorTarget));
// => 构造后 getListener() 是传入的监听器: true
System.out.println("附加参数: " + ((GreetingListenerProxy) proxy).getLanguage());
// => 附加参数: en
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EventListenerProxy#EventListenerProxy}}

## 参见

- {{Jref java.util.EventListenerProxy#getListener}} —— 同类的方法，放在一起看更清楚
- [`EventListenerProxy`](../index.md) —— 这个类型的全部成员
