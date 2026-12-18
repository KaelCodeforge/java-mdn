---
title: ClassNotFoundException(...)
compat: java.lang.ClassNotFoundException#constructors
---

# ClassNotFoundException(...)

`ClassNotFoundException` 的构造器重载组，共 3 个：无参构造器创建一个没有详细消息、没有附带异常的实例；只带消息的构造器保存详细消息；三参形式同时保存详细消息和加载类时抛出的底层异常，后者可以通过 `getException()` 或 `getCause()` 取回。

```java
public ClassNotFoundException()
public ClassNotFoundException(String string)
public ClassNotFoundException(String string, Throwable exception)
```

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，之后通过 <code>getMessage()</code> 读取；传 <code>null</code> 等同于没有详细消息。</dd>
<dt><code>exception</code></dt>
<dd>加载类时抛出的异常，保存起来供 <code>getException()</code> 与 <code>getCause()</code> 返回；没有底层异常时传 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `ClassNotFoundException()`：详细消息为 `null`，`getCause()` 与 `getException()` 都返回 `null`。
- `ClassNotFoundException(String)`：详细消息通过 `getMessage()` 读取，`getCause()` 与 `getException()` 仍为 `null`。
- `ClassNotFoundException(String, Throwable)`：详细消息是第一个参数，第二个参数存入私有字段，`getException()` 与 `getCause()` 都返回这同一个对象；传 `null` 则两者都返回 `null`。
- 三个构造器都在内部把 `Throwable` 的 cause 字段设成了 `null`，因此之后再调用 `initCause` 会抛 `IllegalStateException`（提示无法覆盖已有的 cause）。需要附带底层异常时，应该通过带 `Throwable` 的构造器传入，而不是事后 `initCause`。

## 示例

**无参构造器**

<!-- doctest java/lang/ClassNotFoundException/ClassNotFoundExceptionBasics.java#constructors-no-arg -->
```java
ClassNotFoundException noArg = new ClassNotFoundException();
System.out.println("getMessage(): " + noArg.getMessage());
// => getMessage(): null
System.out.println("getCause(): " + noArg.getCause());
// => getCause(): null
System.out.println("getException(): " + noArg.getException());
// => getException(): null
System.out.println("toString(): " + noArg);
// => toString(): java.lang.ClassNotFoundException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/ClassNotFoundException/ClassNotFoundExceptionBasics.java#constructors-message -->
```java
ClassNotFoundException withMessage = new ClassNotFoundException("找不到 com.example.Missing");
System.out.println("getMessage(): " + withMessage.getMessage());
// => getMessage(): 找不到 com.example.Missing
System.out.println("toString(): " + withMessage);
// => toString(): java.lang.ClassNotFoundException: 找不到 com.example.Missing
System.out.println("getCause(): " + withMessage.getCause());
// => getCause(): null
```
<!-- /doctest -->

**同时指定详细消息与底层异常**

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

**构造之后不能再用 `initCause`**

<!-- doctest java/lang/ClassNotFoundException/ClassNotFoundExceptionBasics.java#init-cause-disallowed -->
```java
try {
    new ClassNotFoundException("msg").initCause(new RuntimeException("x"));
} catch (IllegalStateException e) {
    System.out.println("有消息构造器 initCause -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 有消息构造器 initCause -> IllegalStateException: Can't overwrite cause with java.lang.RuntimeException: x
}
try {
    new ClassNotFoundException().initCause(new RuntimeException("x"));
} catch (IllegalStateException e) {
    System.out.println("无参构造器 initCause -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 无参构造器 initCause -> IllegalStateException: Can't overwrite cause with java.lang.RuntimeException: x
}
try {
    new ClassNotFoundException("msg", new RuntimeException("x")).initCause(new RuntimeException("y"));
} catch (IllegalStateException e) {
    System.out.println("带 cause 构造器 initCause -> " + e.getClass().getSimpleName());
// => 带 cause 构造器 initCause -> IllegalStateException
}
```
<!-- /doctest -->

即使是带 `Throwable` 参数的三参构造器，内部走的是 `super(string, null)` 再单独保存 `ex`，`initCause` 同样不可用；要读取那个异常请用 `getException()` 或 `getCause()`。

## 版本兼容性

{{Compat java.lang.ClassNotFoundException#ClassNotFoundException, java.lang.ClassNotFoundException#ClassNotFoundException-String, java.lang.ClassNotFoundException#ClassNotFoundException-String-Throwable}}

## 参见

- {{Jref java.lang.ClassNotFoundException#getCause}} —— 读取构造时传入的 cause
- {{Jref java.lang.ClassNotFoundException#getException}} —— 读取构造时传入的异常（旧式方法）
- [`ClassNotFoundException`](../index.md) —— 这个类型的全部成员
