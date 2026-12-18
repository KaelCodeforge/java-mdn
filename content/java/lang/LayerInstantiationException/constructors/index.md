---
title: LayerInstantiationException(...)
compat: java.lang.LayerInstantiationException#constructors
---

# LayerInstantiationException(...)

`LayerInstantiationException` 的构造器重载组，共 4 个：无参构造器创建一个没有详细消息的实例；可以只指定详细消息、只指定根因，或者同时指定详细消息与根因。

```java
public LayerInstantiationException()
public LayerInstantiationException(String message)
public LayerInstantiationException(String message, Throwable cause)
public LayerInstantiationException(Throwable cause)
```

## 参数

<dl class="api-list">
<dt><code>message</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；允许为 <code>null</code>。</dd>
<dt><code>cause</code></dt>
<dd>导致本次失败的根因，保存在异常对象中供 <code>getCause()</code> 读取；允许为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- `(String, Throwable)`：同时设置详细消息与 cause，两者都允许为 `null`；`getMessage()` 返回传入的 `message`，不会自动并入 cause 的消息。
- `(Throwable)`：只指定 cause。cause 不为 `null` 时，详细消息取 `cause.toString()`，并通过 `initCause` 把 cause 记下；cause 为 `null` 时，`getMessage()` 与 `getCause()` 都返回 `null`。
- 四个构造器创建的对象都继承自 `RuntimeException`，属于非受检异常，可以在方法中直接抛出而无需声明 `throws`。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/LayerInstantiationException/LayerInstantiationExceptionBasics.java#constructors-no-arg -->
```java
LayerInstantiationException noArg = new LayerInstantiationException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.LayerInstantiationException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/LayerInstantiationException/LayerInstantiationExceptionBasics.java#constructors-message -->
```java
LayerInstantiationException withMessage = new LayerInstantiationException("模块层创建失败");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 模块层创建失败
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.LayerInstantiationException: 模块层创建失败
```
<!-- /doctest -->

**同时指定详细消息与根因**

<!-- doctest java/lang/LayerInstantiationException/LayerInstantiationExceptionBasics.java#constructors-message-cause -->
```java
IllegalArgumentException cause = new IllegalArgumentException("重复的模块名");
LayerInstantiationException withBoth = new LayerInstantiationException("模块层创建失败", cause);
System.out.println("getMessage() -> " + withBoth.getMessage());
// => getMessage() -> 模块层创建失败
System.out.println("getCause() == cause -> " + (withBoth.getCause() == cause));
// => getCause() == cause -> true
System.out.println("toString() -> " + withBoth);
// => toString() -> java.lang.LayerInstantiationException: 模块层创建失败
```
<!-- /doctest -->

**只指定根因**

<!-- doctest java/lang/LayerInstantiationException/LayerInstantiationExceptionBasics.java#constructors-cause -->
```java
LayerInstantiationException causeOnly = new LayerInstantiationException(cause);
System.out.println("getMessage() -> " + causeOnly.getMessage());
// => getMessage() -> java.lang.IllegalArgumentException: 重复的模块名
System.out.println("getCause() == cause -> " + (causeOnly.getCause() == cause));
// => getCause() == cause -> true
```
<!-- /doctest -->

**消息或根因传 `null`**

<!-- doctest java/lang/LayerInstantiationException/LayerInstantiationExceptionBasics.java#constructors-null-values -->
```java
LayerInstantiationException nullMessage = new LayerInstantiationException((String) null);
System.out.println("message 为 null 时 getMessage() -> " + nullMessage.getMessage());
// => message 为 null 时 getMessage() -> null
LayerInstantiationException nullCause = new LayerInstantiationException(null, null);
System.out.println("message 与 cause 都为 null 时 getMessage() -> " + nullCause.getMessage());
// => message 与 cause 都为 null 时 getMessage() -> null
System.out.println("message 与 cause 都为 null 时 getCause() -> " + nullCause.getCause());
// => message 与 cause 都为 null 时 getCause() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.LayerInstantiationException#LayerInstantiationException, java.lang.LayerInstantiationException#LayerInstantiationException-String, java.lang.LayerInstantiationException#LayerInstantiationException-String-Throwable, java.lang.LayerInstantiationException#LayerInstantiationException-Throwable}}

## 参见

- [`LayerInstantiationException`](../index.md) —— 这个类型的全部成员
- [`RuntimeException`](../../RuntimeException/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
