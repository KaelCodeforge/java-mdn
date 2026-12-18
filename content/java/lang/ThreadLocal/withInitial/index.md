---
title: withInitial()
compat: java.lang.ThreadLocal#withInitial
---

# withInitial()

```java
public static ThreadLocal<S> withInitial(java.util.function.Supplier<? extends S> supplier)
```

## 描述

创建一个线程局部变量，它的初始值由传入的 `Supplier` 决定：每个线程第一次调用 {{Jref java.lang.ThreadLocal#get}} 时调用一次 `supplier.get()`，拿到属于自己的初始值。

相比继承 `ThreadLocal` 再重写 `initialValue`，这个静态工厂方法写起来更简洁：它返回的实例内部在 `initialValue` 里委托给 supplier。supplier 是**按线程懒执行**的：没有线程读取就不会调用，每个线程各自首次读取时各调用一次。

## 参数

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>用来确定初始值的供给函数。不能为 <code>null</code>，否则抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回一个新创建的 `ThreadLocal<S>` 实例。第一次在当前线程调用它的 `get` 时，会调用 `supplier.get()` 并把结果作为该线程的初始值；之后返回这个已保存的值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的 `supplier` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/ThreadLocal/ThreadLocalBasics.java#withInitial -->
```java
AtomicInteger ids = new AtomicInteger();
ThreadLocal<Integer> threadId = ThreadLocal.withInitial(ids::incrementAndGet);
System.out.println("主线程编号: " + threadId.get() + " / " + threadId.get());
// => 主线程编号: 1 / 1
runThread("id-worker", () -> System.out.println("子线程编号: " + threadId.get() + " / " + threadId.get()));
// => 子线程编号: 2 / 2
System.out.println("已分配编号数: " + ids.get());
// => 已分配编号数: 2
try {
    ThreadLocal.<String>withInitial(null);
} catch (NullPointerException e) {
    System.out.println("supplier 为 null: " + e.getClass().getSimpleName());
// => supplier 为 null: NullPointerException
}
```
<!-- /doctest -->

supplier 从原子计数器取号：主线程第一次 `get` 取到 `1`，第二次仍是 `1`；子线程在自己的副本上首次 `get` 取到 `2`，第二次仍是 `2`；整个过程中 supplier 只为两个线程各执行一次，共分配两个编号。传入 `null` 时直接抛出 `NullPointerException`。

## 版本兼容性

{{Compat java.lang.ThreadLocal#withInitial}}

## 参见

- {{Jref java.lang.ThreadLocal#initialValue}} —— 继承写法对应的初始化钩子
- {{Jref java.lang.ThreadLocal#get}} —— 触发 `supplier` 调用的入口
- [`ThreadLocal(...)`](../ThreadLocal/index.md) —— 不带初始值工厂的普通构造方式
- [`ThreadLocal`](../index.md) —— 这个类型的全部成员
