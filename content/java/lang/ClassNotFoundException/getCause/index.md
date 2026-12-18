---
title: getCause()
compat: java.lang.ClassNotFoundException#getCause
---

# getCause()

`getCause()` 返回这个异常的 cause，也就是尝试加载类时如果出错所抛出的那个异常；没有这样的异常时返回 `null`。

```java
public Throwable getCause()
```

## 返回值

返回构造时通过 `ClassNotFoundException(String, Throwable)` 传入的 `Throwable`（返回的是传入对象本身，不是副本）；如果没有传入，或传入的是 `null`，返回 `null`。

它重写了 `Throwable.getCause()`，直接返回内部保存的那个异常对象；同一个对象也可以通过旧式方法 `getException()` 取得，两者恒等（`getCause() == getException()`）。

## 说明

- **来源只有构造器。** cause 只能通过 `ClassNotFoundException(String, Throwable)` 传入；无参构造器和只带消息的构造器产生的实例，`getCause()` 都返回 `null`。
- **不能用 `initCause` 事后设置。** 三个构造器内部都把 `Throwable` 的 cause 字段置成了 `null`，之后再调用 `initCause` 会抛 `IllegalStateException`，所以不要指望“先 new 再 initCause”。
- **与 `getException()` 的关系。** `getCause()` 是通用异常链机制下的推荐方法；`getException()` 是这个类在通用机制出现之前就有的旧方法，两者在本类中返回同一个对象。新代码统一用 `getCause()` 即可。
- **典型内容。** 当 `Class.forName` 或类加载器在查找类定义时遇到底层错误，会把它包装进 `ClassNotFoundException`；例如类加载器内部抛出的 `NoClassDefFoundError`、解析依赖时的 `IOException` 等。拿到 cause 后可以继续调用它的 `getMessage()`、`getClass()` 查看根因。

## 示例

**带 cause 构造时返回传入对象**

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

**从 `Class.forName` 捕获的异常通常没有 cause**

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

**`getCause()` 与 `getException()` 返回同一个对象**

<!-- doctest java/lang/ClassNotFoundException/ClassNotFoundExceptionBasics.java#constructors-message-cause -->
```java
NoClassDefFoundError cause = new NoClassDefFoundError("com/example/Missing");
ClassNotFoundException withCause = new ClassNotFoundException("加载失败", cause);
System.out.println("getMessage(): " + withCause.getMessage());
// => getMessage(): 加载失败
System.out.println("getException() 就是传入的对象: " + (withCause.getException() == cause));
// => getException() 就是传入的对象: true
System.out.println("getCause() 就是传入的对象: " + (withCause.getCause() == cause));
// => getCause() 就是传入的对象: true
System.out.println("getException() 与 getCause() 返回同一个对象: " + (withCause.getException() == withCause.getCause()));
// => getException() 与 getCause() 返回同一个对象: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassNotFoundException#getCause}}

## 参见

- {{Jref java.lang.ClassNotFoundException#getException}} —— 旧式方法，返回同一个异常
- [`ClassNotFoundException(...)`](../constructors/index.md) —— 只有其中一个构造器可以传入 cause
- {{Jref java.lang.Throwable#getCause}} —— 被重写的父类方法
- [`ClassNotFoundException`](../index.md) —— 这个类型的全部成员
