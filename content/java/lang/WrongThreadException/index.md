---
title: WrongThreadException
compat: java.lang.WrongThreadException
---

# WrongThreadException

**`WrongThreadException`** 表示某个方法在不允许的线程里被调用了，是非受检异常。

```java
public final class WrongThreadException extends RuntimeException
```

## 描述

当某个方法在错误的线程上被调用时，抛出 `WrongThreadException` 以表明这一点。它用来表示**线程归属不对**：对象或资源绑定在某个线程上，却在另一个线程里被访问或调用。典型场景是那些要求「只能由持有者线程使用」的 API，例如受限的作用域值（`ScopedValue`）的绑定值只能从绑定它的线程读取，其他线程访问时就会抛出它。

**它是非受检异常。** `WrongThreadException` 是 `final` 类并继承自 `RuntimeException`，不需要在方法签名里声明 `throws`。它表示的是调用发生在错误的线程上，而不是参数不合法或业务状态不对。

**常见的使用方式。** 库或应用在方法开头检查当前线程是否符合要求，不符合就抛出它，并在消息里说明原因：

```java
Thread owner = Thread.currentThread();

public void use() {
    if (Thread.currentThread() != owner) {
        throw new WrongThreadException("对象只能在创建它的线程里访问");
    }
    // 在正确的线程上，继续操作
}
```

调用方通常不需要专门捕获它，让它向上传播即可；如果真的在错误线程上触发了它，说明并发设计或线程传递有问题，应该修正调用方而不是吞掉异常。

**构造对象。** 它有四个构造器：无参、仅详细消息、同时指定消息与 cause、仅指定 cause，消息与 cause 都允许为 `null`，详见 [`WrongThreadException(...)`](constructors/index.md)。

## 示例

**类型关系**

<!-- doctest java/lang/WrongThreadException/WrongThreadExceptionBasics.java#class-hierarchy -->
```java
System.out.println("父类 -> " + WrongThreadException.class.getSuperclass().getName());
// => 父类 -> java.lang.RuntimeException
System.out.println("是 RuntimeException -> "
        + RuntimeException.class.isAssignableFrom(WrongThreadException.class));
// => 是 RuntimeException -> true
System.out.println("是否 final -> " + Modifier.isFinal(WrongThreadException.class.getModifiers()));
// => 是否 final -> true
```
<!-- /doctest -->

**抛出并按 RuntimeException 捕获**

<!-- doctest java/lang/WrongThreadException/WrongThreadExceptionBasics.java#throw-and-catch -->
```java
try {
    throw new WrongThreadException("不允许的线程");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.WrongThreadException
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 不允许的线程
}
```
<!-- /doctest -->

**在错误的线程里访问被拒绝**

<!-- doctest java/lang/WrongThreadException/WrongThreadExceptionBasics.java#wrong-thread-rejected -->
```java
ThreadBound bound = new ThreadBound();
System.out.println("在 owner 线程访问 -> " + (bound.use() ? "通过" : "失败"));
// => 在 owner 线程访问 -> 通过
final AtomicReference<Throwable> caught = new AtomicReference<Throwable>();
Thread other = new Thread(new Runnable() {
    @Override
    public void run() {
        try {
            bound.use();
        } catch (Throwable t) {
            caught.set(t);
        }
    }
});
other.start();
other.join();
Throwable t = caught.get();
System.out.println("另一线程访问抛出 -> " + (t == null ? "null" : t.getClass().getName()));
// => 另一线程访问抛出 -> java.lang.WrongThreadException
System.out.println("异常消息 -> " + (t == null ? "null" : t.getMessage()));
// => 异常消息 -> 对象只能在创建它的线程里访问
```
<!-- /doctest -->

{{Members java.lang.WrongThreadException}}

## 版本兼容性

{{Compat java.lang.WrongThreadException}}

{{MemberCompat java.lang.WrongThreadException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类
- [`WrongThreadException(...)`](constructors/index.md) —— 四个构造器
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
