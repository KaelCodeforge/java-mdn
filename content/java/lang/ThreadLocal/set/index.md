---
title: set()
compat: java.lang.ThreadLocal#set
---

# set()

```java
public void set(T value)
```

## 描述

把当前线程在这个线程局部变量里的副本设置为指定值。其他线程的副本保持不变。

大多数子类不需要重写这个方法，只需依靠 {{Jref java.lang.ThreadLocal#initialValue}} 来设置初始值。如果在某线程第一次 `get` 之前先调用了 `set`，该线程就已经有了值，之后 `get` 不会再触发 `initialValue`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要存入当前线程这份副本的值。值本身可以是 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/ThreadLocal/ThreadLocalBasics.java#set -->
```java
AtomicInteger supplierCalls = new AtomicInteger();
ThreadLocal<String> holder = ThreadLocal.withInitial(() -> {
    supplierCalls.incrementAndGet();
    return "默认值";
});
holder.set("主线程写入");
System.out.println("主线程: " + holder.get() + "，初始化器调用 " + supplierCalls.get() + " 次");
// => 主线程: 主线程写入，初始化器调用 0 次
runThread("set-worker", () -> {
    System.out.println("子线程未 set 前: " + holder.get());
// => 子线程未 set 前: 默认值
    holder.set("子线程写入");
    System.out.println("子线程 set 后: " + holder.get());
// => 子线程 set 后: 子线程写入
});
System.out.println("主线程未受影响: " + holder.get());
// => 主线程未受影响: 主线程写入
holder.set(null);
System.out.println("set(null) 后 get: " + holder.get());
// => set(null) 后 get: null
```
<!-- /doctest -->

主线程先 `set` 再 `get`，拿到的是 `主线程写入`，`withInitial` 的初始化器一次也没被调用；子线程未设置前首次 `get` 才触发初始化得到 `默认值`，随后子线程 `set("子线程写入")` 只改变自己的副本。主线程读到的始终是 `主线程写入`；调用 `set(null)` 后 `get` 返回 `null`。

## 版本兼容性

{{Compat java.lang.ThreadLocal#set}}

## 参见

- {{Jref java.lang.ThreadLocal#get}} —— 读取当前线程的值
- {{Jref java.lang.ThreadLocal#initialValue}} —— 首次读取时的默认值来源
- {{Jref java.lang.ThreadLocal#remove}} —— 清除当前线程的值
- [`ThreadLocal`](../index.md) —— 这个类型的全部成员
