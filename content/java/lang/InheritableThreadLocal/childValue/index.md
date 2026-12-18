---
title: childValue()
compat: java.lang.InheritableThreadLocal#childValue
---

# childValue()

```java
protected T childValue(T value)
```

## 描述

在**创建子线程时**计算子线程的初始值：以父线程当前持有的值为输入，返回子线程应当拿到的值。这个方法由父线程在子线程启动之前调用；默认实现只是原样返回参数，需要不同行为时在子类里覆盖它。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>父线程中该变量的值（规范原文中的 <code>parentValue</code>）。父线程没有为该变量存过值时不会进入复制流程。</dd>
</dl>

## 返回值

返回子线程的初始值，类型为 `T`。默认实现直接返回 `value` 本身（同一引用，不复制也不包装）；覆盖后可以是父线程值的任意函数。`childValue` 只影响子线程的初始值，父线程自己的值保持不变。

## 示例

**默认实现原样返回**

<!-- doctest java/lang/InheritableThreadLocal/InheritableThreadLocalBasics.java#childValue-default -->
```java
ExposedInheritable<StringBuilder> exposed = new ExposedInheritable<StringBuilder>();
StringBuilder parentBuffer = new StringBuilder("x");
System.out.println("默认实现原样返回参数（同一引用）: " + (exposed.peekChildValue(parentBuffer) == parentBuffer));
// => 默认实现原样返回参数（同一引用）: true
final InheritableThreadLocal<String> inherited = new InheritableThreadLocal<String>();
inherited.set("parent-value");
Thread t = new Thread(new Runnable() {
    public void run() {
        System.out.println("默认 childValue 原样传给子线程: " + inherited.get());
// => 默认 childValue 原样传给子线程: parent-value
    }
});
t.start();
t.join();
```
<!-- /doctest -->

**覆盖它以加工父线程的值**

<!-- doctest java/lang/InheritableThreadLocal/InheritableThreadLocalBasics.java#childValue-override -->
```java
final PrefixedInheritable prefixed = new PrefixedInheritable();
prefixed.set("ctx-7");
Thread t2 = new Thread(new Runnable() {
    public void run() {
        System.out.println("子线程拿到转换后的值: " + prefixed.get());
// => 子线程拿到转换后的值: child:ctx-7
    }
});
t2.start();
t2.join();
System.out.println("父线程的值不受 childValue 影响: " + prefixed.get());
// => 父线程的值不受 childValue 影响: ctx-7
```
<!-- /doctest -->

子类覆盖 `childValue` 后，父线程 `set` 的值仍然是 `ctx-7`，而新创建的子线程拿到的是加工后的 `child:ctx-7`。

## 版本兼容性

{{Compat java.lang.InheritableThreadLocal#childValue}}

## 参见

- {{Jref java.lang.InheritableThreadLocal#InheritableThreadLocal}} —— 同类的构造器，放在一起看更清楚
- [`InheritableThreadLocal`](../index.md) —— 这个类型的全部成员
