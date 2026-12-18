---
title: getCause()
compat: java.lang.ExceptionInInitializerError#getCause
---

# getCause()

```java
public Throwable getCause()
```

## 描述

`getCause()` 返回这个错误的原因，也就是导致创建它的那次静态初始化中发生的异常；原因不存在或未知时返回 `null`。

- **来源。** 手动构造时只能通过 `ExceptionInInitializerError(Throwable)` 传入原因；无参构造器和带 `String` 的构造器产生的实例，`getCause()` 都返回 `null`。
- **自动抛出时。** 当静态初始化块或静态变量初始化表达式抛出普通异常时，JVM 创建的错误会把那个异常保存为原因，因此捕获 `ExceptionInInitializerError` 后用 `getCause()` 就能拿到真正的出错点。注意此时错误的详细消息仍是 `null`，原始异常的消息要从 `getCause().getMessage()` 读取。
- **不能用 `initCause` 事后设置。** 三个构造器都在内部调用了 `initCause(null)`，之后再调用 `initCause` 会抛 `IllegalStateException`。
- **与 `getException()` 的关系。** `getCause()` 是通用异常链机制下的推荐方法，`getException()` 是这个类早期就有的旧式方法，两者在本类中返回同一个对象。新代码统一用 `getCause()`。

它重写了 `Throwable.getCause()`，直接返回内部保存的那个字段；同一个对象也可以通过旧式方法 `getException()` 取得，对任何实例都有 `getCause() == getException()`。

## 返回值

返回构造时通过 `ExceptionInInitializerError(Throwable)` 保存的 `Throwable`（返回保存的引用本身，不是副本）；没有保存 throwable 对象时返回 `null`。

## 示例

**从静态初始化失败中取出原因**

<!-- doctest java/lang/ExceptionInInitializerError/ExceptionInInitializerErrorBasics.java#static-initializer-failure -->
```java
ExceptionInInitializerError failure = null;
try {
    int value = BrokenConfig.VALUE;
} catch (ExceptionInInitializerError e) {
    failure = e;
}
System.out.println("抛出: " + failure.getClass().getName());
// => 抛出: java.lang.ExceptionInInitializerError
System.out.println("getMessage(): " + failure.getMessage());
// => getMessage(): null
System.out.println("getCause().getMessage(): " + failure.getCause().getMessage());
// => getCause().getMessage(): 配置文件缺失
System.out.println("getException() == getCause(): " + (failure.getException() == failure.getCause()));
// => getException() == getCause(): true
System.out.println("getCause() 类型: " + failure.getCause().getClass().getSimpleName());
// => getCause() 类型: IllegalStateException
```
<!-- /doctest -->

**带 `Throwable` 构造时返回传入对象，其余构造返回 `null`**

<!-- doctest java/lang/ExceptionInInitializerError/ExceptionInInitializerErrorBasics.java#getCause-scenarios -->
```java
System.out.println("没有 saved throwable: " + new ExceptionInInitializerError("m").getCause());
// => 没有 saved throwable: null
ExceptionInInitializerError stored = new ExceptionInInitializerError(thrown);
System.out.println("getCause().getMessage(): " + stored.getCause().getMessage());
// => getCause().getMessage(): 初始化异常
System.out.println("getCause() 与 getException() 是同一对象: " + (stored.getCause() == stored.getException()));
// => getCause() 与 getException() 是同一对象: true
```
<!-- /doctest -->

**`getCause()` 与 `getException()` 是同一个对象**

<!-- doctest java/lang/ExceptionInInitializerError/ExceptionInInitializerErrorBasics.java#constructors-throwable -->
```java
IllegalStateException thrown = new IllegalStateException("初始化异常");
ExceptionInInitializerError withThrown = new ExceptionInInitializerError(thrown);
System.out.println("getMessage(): " + withThrown.getMessage());
// => getMessage(): null
System.out.println("getException() == thrown: " + (withThrown.getException() == thrown));
// => getException() == thrown: true
System.out.println("getCause() == thrown: " + (withThrown.getCause() == thrown));
// => getCause() == thrown: true
System.out.println("getCause().toString(): " + withThrown.getCause());
// => getCause().toString(): java.lang.IllegalStateException: 初始化异常
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ExceptionInInitializerError#getCause}}

## 参见

- {{Jref java.lang.ExceptionInInitializerError#getException}} —— 旧式方法，返回同一个异常
- [`ExceptionInInitializerError(...)`](../constructors/index.md) —— 只有接收 `Throwable` 的构造器能保存原因
- {{Jref java.lang.Throwable#getCause}} —— 被重写的父类方法
- [`ExceptionInInitializerError`](../index.md) —— 这个类型的全部成员
