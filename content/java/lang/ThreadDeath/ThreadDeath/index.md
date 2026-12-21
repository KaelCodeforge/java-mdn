---
title: ThreadDeath(...)
compat: java.lang.ThreadDeath#ThreadDeath
---

# ThreadDeath(...)

```java
public ThreadDeath()
```

## 描述

`ThreadDeath` 唯一的构造器：`ThreadDeath` 源码中没有显式声明构造器，由编译器生成一个公开的无参构造器，用来创建不带详细消息的 `ThreadDeath` 对象。

- 构造出的对象详细消息为 `null`，`getCause()` 返回 `null`，`toString()` 返回 `java.lang.ThreadDeath`。
- 构造器会记录当前线程的调用栈。
- 正常运行时这个实例由虚拟机在调用已废弃的 {{Jref java.lang.Thread#stop}} 时于被终止的线程中抛出；一般代码不应主动构造和抛出它。

## 返回值

没有返回值。

## 示例

**无参构造器**

<!-- doctest java/lang/ThreadDeath/ThreadDeathConstructors.java#constructors-no-arg -->
```java
ThreadDeath error = new ThreadDeath();
System.out.println("直接父类 -> " + error.getClass().getSuperclass().getName());
// => 直接父类 -> java.lang.Error
System.out.println("getMessage() -> " + error.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + error.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + error);
// => toString()   -> java.lang.ThreadDeath
System.out.println("带有调用栈 -> " + (error.getStackTrace().length > 0));
// => 带有调用栈 -> true
```
<!-- /doctest -->

**按 `Error` 捕获**

<!-- doctest java/lang/ThreadDeath/ThreadDeathConstructors.java#constructors-catch-as-error -->
```java
try {
    throw new ThreadDeath();
} catch (Error e) {
    System.out.println("按 Error 捕获 -> " + e.getClass().getSimpleName());
// => 按 Error 捕获 -> ThreadDeath
}
```
<!-- /doctest -->

**抛出并按 `ThreadDeath` 捕获**

<!-- doctest java/lang/ThreadDeath/ThreadDeathConstructors.java#constructors-catch-as-thread-death -->
```java
try {
    throw new ThreadDeath();
} catch (ThreadDeath e) {
    System.out.println("按 ThreadDeath 捕获 -> " + e.getClass().getName());
// => 按 ThreadDeath 捕获 -> java.lang.ThreadDeath
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadDeath#ThreadDeath}}

## 参见

- [`ThreadDeath`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Thread#stop}} —— 触发该异常的已废弃方法
- [`Error`](../../Error/index.md) —— 直接父类
