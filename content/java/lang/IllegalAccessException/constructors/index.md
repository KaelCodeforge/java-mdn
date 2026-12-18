---
title: IllegalAccessException(...)
compat: java.lang.IllegalAccessException#constructors
---

# IllegalAccessException(...)

`IllegalAccessException` 的构造器重载组，共 2 个：无参构造器创建一个不带详细消息的受检异常；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

```java
public IllegalAccessException()
public IllegalAccessException(String string)
```

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- 无参构造器不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `IllegalAccessException(String)` 只设置详细消息，不设置 cause。
- 反射 API 在访问权限不足时抛出的 `IllegalAccessException` 会带有运行时生成的详细消息；你也可以用这两个构造器自行创建它。
- 它是受检异常（继承自 `ReflectiveOperationException`），抛出它的方法必须在签名中声明 `throws IllegalAccessException`，或者就地捕获。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/IllegalAccessException/IllegalAccessExceptionConstructors.java#constructors-no-arg -->
```java
IllegalAccessException noArg = new IllegalAccessException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.IllegalAccessException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/IllegalAccessException/IllegalAccessExceptionConstructors.java#constructors-message -->
```java
IllegalAccessException withMessage = new IllegalAccessException("调用方无权访问私有成员");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 调用方无权访问私有成员
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.IllegalAccessException: 调用方无权访问私有成员
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/IllegalAccessException/IllegalAccessExceptionConstructors.java#constructors-null-message -->
```java
IllegalAccessException nullMessage = new IllegalAccessException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("等同于不带消息的构造器 -> " + (nullMessage.getMessage() == null));
// => 等同于不带消息的构造器 -> true
```
<!-- /doctest -->

**作为受检异常抛出并捕获**

<!-- doctest java/lang/IllegalAccessException/IllegalAccessExceptionConstructors.java#constructors-checked -->
```java
try {
    throw new IllegalAccessException("作为受检异常抛出");
} catch (IllegalAccessException e) {
    System.out.println("作为受检异常被捕获 -> " + e.getMessage());
// => 作为受检异常被捕获 -> 作为受检异常抛出
    System.out.println("是 ReflectiveOperationException -> " + (e instanceof ReflectiveOperationException));
// => 是 ReflectiveOperationException -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.IllegalAccessException#IllegalAccessException, java.lang.IllegalAccessException#IllegalAccessException-String}}

## 参见

- [`IllegalAccessException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
