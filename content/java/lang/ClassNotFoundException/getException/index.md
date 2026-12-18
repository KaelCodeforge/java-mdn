---
title: getException()
compat: java.lang.ClassNotFoundException#getException
---

# getException()

`getException()` 返回尝试加载类时如果出错所抛出的那个异常；没有这样的异常时返回 `null`。这是通用异常链机制出现之前就存在的旧式方法，现在更推荐使用 `Throwable.getCause()`。

```java
public Throwable getException()
```

## 返回值

返回构造时通过 `ClassNotFoundException(String, Throwable)` 传入的 `Throwable`（返回传入对象本身，不是副本）；没有传入，或传入 `null` 时返回 `null`。

本方法的返回值与 `getCause()` 完全一致：两者读取的是同一个字段，对任何实例都有 `getException() == getCause()`。

## 说明

- 这个方法早于通用的异常链机制（`Throwable.getCause()` 与 `initCause()`）。在 `getCause()` 出现之前，`ClassNotFoundException` 用自己单独保存的字段来记录“加载类时发生的异常”；后来该异常被纳入了通用的 cause 概念，`getCause()` 也被重写为返回同一个对象。
- 新代码应该优先使用 `getCause()`；`getException()` 主要为了兼容旧代码而保留，它的语义与 `getCause()` 没有区别。
- 和 `getCause()` 一样，这个值只能通过三参构造器 `ClassNotFoundException(String, Throwable)` 传入，无法在构造之后用 `initCause` 设置（会抛 `IllegalStateException`）。

## 示例

**各种构造方式下的返回值**

<!-- doctest java/lang/ClassNotFoundException/ClassNotFoundExceptionBasics.java#getException-scenarios -->
```java
System.out.println("无 saved exception -> " + new ClassNotFoundException("m").getException());
// => 无 saved exception -> null
ClassNotFoundException legacy = new ClassNotFoundException("legacy");
System.out.println("仅带消息构造的实例 getException(): " + legacy.getException());
// => 仅带消息构造的实例 getException(): null
ClassNotFoundException legacyChained = new ClassNotFoundException("加载失败", legacy);
System.out.println("getException().getMessage(): " + legacyChained.getException().getMessage());
// => getException().getMessage(): legacy
System.out.println("getException() == getCause(): " + (legacyChained.getException() == legacyChained.getCause()));
// => getException() == getCause(): true
```
<!-- /doctest -->

**与 `getCause()` 等价**

<!-- doctest java/lang/ClassNotFoundException/ClassNotFoundExceptionBasics.java#getCause-scenarios -->
```java
System.out.println("无 cause: " + new ClassNotFoundException() + " -> " + new ClassNotFoundException().getCause());
// => 无 cause: java.lang.ClassNotFoundException -> null
ClassNotFoundException withNullCause = new ClassNotFoundException("m", null);
System.out.println("显式传 null cause -> getCause(): " + withNullCause.getCause());
// => 显式传 null cause -> getCause(): null
Throwable realCause = new IllegalStateException("解析失败");
ClassNotFoundException chained = new ClassNotFoundException("加载 com.example.Svc 失败", realCause);
System.out.println("getCause().getMessage(): " + chained.getCause().getMessage());
// => getCause().getMessage(): 解析失败
System.out.println("getCause() == getException(): " + (chained.getCause() == chained.getException()));
// => getCause() == getException(): true
System.out.println("getCause().getClass().getSimpleName(): " + chained.getCause().getClass().getSimpleName());
// => getCause().getClass().getSimpleName(): IllegalStateException
```
<!-- /doctest -->

**从 `Class.forName` 捕获的异常通常是 `null`**

<!-- doctest java/lang/ClassNotFoundException/ClassNotFoundExceptionBasics.java#forName-missing-class -->
```java
try {
    Class.forName("com.example.DoesNotExist");
} catch (ClassNotFoundException e) {
    System.out.println("类名: " + e.getClass().getName());
// => 类名: java.lang.ClassNotFoundException
    System.out.println("消息: " + e.getMessage());
// => 消息: com.example.DoesNotExist
    System.out.println("getCause(): " + e.getCause());
// => getCause(): null
    System.out.println("getException(): " + e.getException());
// => getException(): null
}

ClassLoader loader = ClassLoader.getSystemClassLoader();
try {
    loader.loadClass("com.example.AlsoMissing");
} catch (ClassNotFoundException e) {
    System.out.println("loadClass 消息: " + e.getMessage());
// => loadClass 消息: com.example.AlsoMissing
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassNotFoundException#getException}}

## 参见

- {{Jref java.lang.ClassNotFoundException#getCause}} —— 推荐替代方法，返回同一个对象
- [`ClassNotFoundException(...)`](../constructors/index.md) —— 构造器与 `exception` 参数
- {{Jref java.lang.Throwable#getCause}} —— 通用的异常链读取方法
- [`ClassNotFoundException`](../index.md) —— 这个类型的全部成员
