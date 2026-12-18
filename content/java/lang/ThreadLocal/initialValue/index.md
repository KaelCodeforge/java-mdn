---
title: initialValue()
compat: java.lang.ThreadLocal#initialValue
---

# initialValue()

```java
protected T initialValue()
```

## 描述

返回当前线程在线程局部变量里的「初始值」。线程第一次通过 {{Jref java.lang.ThreadLocal#get}} 访问该变量时调用它，除非线程此前已经调用过 {{Jref java.lang.ThreadLocal#set}}（那样就不会调用 `initialValue`）。

通常每个线程最多调用一次；但如果某个线程在调用 {{Jref java.lang.ThreadLocal#remove}} 之后又调用 `get`，`initialValue` 可能再次被调用。

这个实现简单地返回 `null`。如果希望变量有非 `null` 的初始值，必须继承 `ThreadLocal` 并重写这个方法，通常写成匿名内部类；另一种写法是使用 {{Jref java.lang.ThreadLocal#withInitial}} 传入 `Supplier`。它是 `protected` 的，只能由子类调用或重写。

## 返回值

返回当前线程的初始值。默认实现返回 `null`；重写后返回什么，线程第一次 `get` 就得到什么。

## 示例

<!-- doctest java/lang/ThreadLocal/ThreadLocalBasics.java#initialValue -->
```java
AtomicInteger inits = new AtomicInteger();
ThreadLocal<String> custom = new ThreadLocal<String>() {
    @Override
    protected String initialValue() {
        return "初始化#" + inits.incrementAndGet();
    }
};
System.out.println("默认子类的首次 get: " + custom.get());
// => 默认子类的首次 get: 初始化#1
System.out.println("再次 get 不重算: " + custom.get());
// => 再次 get 不重算: 初始化#1
System.out.println("initialValue 调用次数: " + inits.get());
// => initialValue 调用次数: 1
System.out.println("默认实现返回: " + new ThreadLocal<Object>().get());
// => 默认实现返回: null
ThreadLocal<String> preset = new ThreadLocal<String>() {
    @Override
    protected String initialValue() {
        return "不该被调用";
    }
};
preset.set("先设置");
System.out.println("先 set 再 get 不会调用 initialValue: " + preset.get());
// => 先 set 再 get 不会调用 initialValue: 先设置
```
<!-- /doctest -->

匿名子类重写了 `initialValue`，每次初始化生成一个带序号的字符串；同一线程第二次 `get` 直接复用已有值，所以初始化次数仍为 `1`。不重写时默认实现返回 `null`。如果线程在第一次读取前先调用了 `set`，`get` 直接返回设置的值，`initialValue` 不会被调用。

## 版本兼容性

{{Compat java.lang.ThreadLocal#initialValue}}

## 参见

- {{Jref java.lang.ThreadLocal#get}} —— 触发初始化的入口
- {{Jref java.lang.ThreadLocal#withInitial}} —— 不用写子类的另一种初始值写法
- {{Jref java.lang.ThreadLocal#remove}} —— 移除后再次 `get` 会重新调用 `initialValue`
- [`ThreadLocal`](../index.md) —— 这个类型的全部成员
