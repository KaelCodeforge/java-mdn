---
title: InstantiationException(...)
compat: java.lang.InstantiationException#constructors
---

# InstantiationException(...)

```java
public InstantiationException()
public InstantiationException(String string)
```

## 描述

`InstantiationException` 的构造器重载组，共 2 个：无参构造器创建一个不带详细消息的异常；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 它继承自 `ReflectiveOperationException`，是受检异常，抛出时必须在 `try` 中捕获或在方法签名里声明 `throws`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/InstantiationException/InstantiationExceptionConstructors.java#constructors-no-arg -->
```java
InstantiationException noArg = new InstantiationException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/InstantiationException/InstantiationExceptionConstructors.java#constructors-message -->
```java
InstantiationException withMessage = new InstantiationException("抽象类无法实例化");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 抽象类无法实例化
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.InstantiationException: 抽象类无法实例化
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/InstantiationException/InstantiationExceptionConstructors.java#constructors-null-message -->
```java
InstantiationException nullMessage = new InstantiationException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));
// => 等同于不带消息 -> true
```
<!-- /doctest -->

**按 `ReflectiveOperationException` 捕获**

<!-- doctest java/lang/InstantiationException/InstantiationExceptionConstructors.java#constructors-checked -->
```java
try {
    throw new InstantiationException("实例化失败");
} catch (ReflectiveOperationException e) {
    System.out.println("按 ReflectiveOperationException 捕获 -> " + e.getClass().getName());
// => 按 ReflectiveOperationException 捕获 -> java.lang.InstantiationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.InstantiationException#InstantiationException, java.lang.InstantiationException#InstantiationException-String}}

## 参见

- [`InstantiationException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
