---
title: NoSuchFieldException(...)
compat: java.lang.NoSuchFieldException#constructors
---

# NoSuchFieldException(...)

`NoSuchFieldException` 的构造器重载组，共 2 个：无参构造器创建不带详细消息的异常；带 `String` 参数的构造器把传入的字符串保存为详细消息，之后可通过 `getMessage()` 读取。

```java
public NoSuchFieldException()
public NoSuchFieldException(String string)
```

两个构造器都调用父类 `ReflectiveOperationException` 的对应构造器。该异常在反射 API 按名称查找字段失败时由运行时抛出，手工构造它主要用于自定义反射工具或测试。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息（detail message），保存在异常对象中供 <code>getMessage()</code> 读取；只属于带参构造器，无参构造器没有消息，<code>getMessage()</code> 返回 <code>null</code>。传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。之后仍可通过 `initCause` 设置 cause。
- 两个构造器创建的异常都继承自 `ReflectiveOperationException`（以及 `Exception`），属于受检异常，抛出时必须捕获或在方法签名里声明 `throws`。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/NoSuchFieldException/NoSuchFieldExceptionConstructors.java#constructors-no-arg -->
```java
NoSuchFieldException noArg = new NoSuchFieldException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.NoSuchFieldException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/NoSuchFieldException/NoSuchFieldExceptionConstructors.java#constructors-message -->
```java
NoSuchFieldException withMessage = new NoSuchFieldException("找不到字段 missing");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 找不到字段 missing
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.NoSuchFieldException: 找不到字段 missing
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/NoSuchFieldException/NoSuchFieldExceptionConstructors.java#constructors-null-message -->
```java
NoSuchFieldException nullMessage = new NoSuchFieldException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("toString()   -> " + nullMessage);
// => toString()   -> java.lang.NoSuchFieldException
```
<!-- /doctest -->

**作为受检异常抛出并按父类捕获**

<!-- doctest java/lang/NoSuchFieldException/NoSuchFieldExceptionConstructors.java#constructors-checked -->
```java
try {
    throw new NoSuchFieldException("反射查找失败");
} catch (ReflectiveOperationException e) {
    System.out.println("按 ReflectiveOperationException 捕获 -> " + e.getClass().getName());
// => 按 ReflectiveOperationException 捕获 -> java.lang.NoSuchFieldException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 反射查找失败
    System.out.println("是受检异常 -> " + (e instanceof Exception));
// => 是受检异常 -> true
}
```
<!-- /doctest -->

**按自身类型精确捕获**

<!-- doctest java/lang/NoSuchFieldException/NoSuchFieldExceptionConstructors.java#constructors-exact-catch -->
```java
try {
    throw new NoSuchFieldException();
} catch (NoSuchFieldException e) {
    System.out.println("按 NoSuchFieldException 精确捕获 -> " + e.getClass().getSimpleName());
// => 按 NoSuchFieldException 精确捕获 -> NoSuchFieldException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.NoSuchFieldException#NoSuchFieldException, java.lang.NoSuchFieldException#NoSuchFieldException-String}}

## 参见

- [`NoSuchFieldException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
- {{Jref java.lang.Throwable#initCause}} —— 设置根因
