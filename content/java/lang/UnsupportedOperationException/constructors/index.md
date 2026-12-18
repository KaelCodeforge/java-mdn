---
title: UnsupportedOperationException(...)
compat: java.lang.UnsupportedOperationException#constructors
---

# UnsupportedOperationException(...)

`UnsupportedOperationException` 的构造器重载组，共 4 个：无参构造器创建不带详细消息的实例；接收 `String` 的构造器设置详细消息；接收 `Throwable` 的构造器把异常对象作为 cause；同时接收两者的构造器分别设置消息和 cause。

```java
public UnsupportedOperationException()
public UnsupportedOperationException(String message)
public UnsupportedOperationException(String message, Throwable cause)
public UnsupportedOperationException(Throwable cause)
```

## 参数

<dl class="api-list">
<dt><code>message</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取。</dd>
<dt><code>cause</code></dt>
<dd>根因（cause），保存在异常对象中供 <code>getCause()</code> 读取；传 <code>null</code> 表示原因不存在或未知。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String message)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- `(String message, Throwable cause)`：同时设置消息和 cause；`cause` 自带的详细消息**不会**自动并入本异常的消息。
- `(Throwable cause)`：只设置 cause，详细消息取 `(cause==null ? null : cause.toString())`；适合把其它异常包装一层再抛出。
- 这个类继承自 `RuntimeException`，属于非受检异常；按 `RuntimeException` 捕获即可。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/UnsupportedOperationException/UnsupportedOperationExceptionConstructorsJob106.java#constructors-no-arg -->
```java
UnsupportedOperationException noArg = new UnsupportedOperationException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.UnsupportedOperationException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/UnsupportedOperationException/UnsupportedOperationExceptionConstructorsJob106.java#constructors-message -->
```java
UnsupportedOperationException withMessage =
        new UnsupportedOperationException("当前集合不支持 add");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 当前集合不支持 add
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.UnsupportedOperationException: 当前集合不支持 add
```
<!-- /doctest -->

**同时指定消息和 cause**

<!-- doctest java/lang/UnsupportedOperationException/UnsupportedOperationExceptionConstructorsJob106.java#constructors-message-cause -->
```java
Throwable root = new IllegalStateException("底层原因");
UnsupportedOperationException withBoth = new UnsupportedOperationException("操作被拒绝", root);
System.out.println("getMessage() -> " + withBoth.getMessage());
// => getMessage() -> 操作被拒绝
System.out.println("cause 是 root -> " + (withBoth.getCause() == root));
// => cause 是 root -> true
System.out.println("cause 的消息 -> " + withBoth.getCause().getMessage());
// => cause 的消息 -> 底层原因
```
<!-- /doctest -->

**只指定 cause：消息取自 `cause.toString()`**

<!-- doctest java/lang/UnsupportedOperationException/UnsupportedOperationExceptionConstructorsJob106.java#constructors-cause-only -->
```java
UnsupportedOperationException causeOnly = new UnsupportedOperationException(root);
System.out.println("getMessage() -> " + causeOnly.getMessage());
// => getMessage() -> java.lang.IllegalStateException: 底层原因
System.out.println("消息等于 cause.toString() -> "
        + causeOnly.getMessage().equals(root.toString()));
// => 消息等于 cause.toString() -> true
System.out.println("getCause() == root -> " + (causeOnly.getCause() == root));
// => getCause() == root -> true
```
<!-- /doctest -->

**cause 传 `null`**

<!-- doctest java/lang/UnsupportedOperationException/UnsupportedOperationExceptionConstructorsJob106.java#constructors-null-cause -->
```java
UnsupportedOperationException nullCause = new UnsupportedOperationException("无原因", null);
System.out.println("getMessage() -> " + nullCause.getMessage());
// => getMessage() -> 无原因
System.out.println("getCause() -> " + nullCause.getCause());
// => getCause() -> null
UnsupportedOperationException nullCauseOnly = new UnsupportedOperationException((Throwable) null);
System.out.println("仅传 null cause 时 getMessage() -> " + nullCauseOnly.getMessage());
// => 仅传 null cause 时 getMessage() -> null
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/UnsupportedOperationException/UnsupportedOperationExceptionConstructorsJob106.java#constructors-null-message -->
```java
UnsupportedOperationException nullMessage = new UnsupportedOperationException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
```
<!-- /doctest -->

**作为非受检异常抛出并捕获**

<!-- doctest java/lang/UnsupportedOperationException/UnsupportedOperationExceptionConstructorsJob106.java#constructors-unchecked -->
```java
try {
    throw new UnsupportedOperationException("直接抛出");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.UnsupportedOperationException#UnsupportedOperationException, java.lang.UnsupportedOperationException#UnsupportedOperationException-String, java.lang.UnsupportedOperationException#UnsupportedOperationException-String-Throwable, java.lang.UnsupportedOperationException#UnsupportedOperationException-Throwable}}

## 参见

- [`UnsupportedOperationException`](../index.md) —— 这个类型的全部成员
- [`RuntimeException`](../../RuntimeException/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
