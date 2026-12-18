---
title: NoSuchMethodError(...)
compat: java.lang.NoSuchMethodError#constructors
---

# NoSuchMethodError(...)

`NoSuchMethodError` 的构造器重载组，共 2 个：无参构造器创建不带详细消息的错误；带 `String` 参数的构造器把传入的字符串保存为详细消息，之后可通过 `getMessage()` 读取。

```java
public NoSuchMethodError()
public NoSuchMethodError(String string)
```

两个构造器都只是把参数（或无消息）交给父类 `IncompatibleClassChangeError` 的构造器。这个错误通常由虚拟机在运行期解析方法引用时抛出，业务代码里手工构造它多见于测试和模拟。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息（detail message），保存在错误对象中供 <code>getMessage()</code> 读取；只属于带参构造器，无参构造器没有消息，<code>getMessage()</code> 返回 <code>null</code>。传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 两个构造器创建的实例都属于 `Error`（经 `IncompatibleClassChangeError`、`LinkageError`），是非受检的，在代码里抛出不需要声明 `throws`。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/NoSuchMethodError/NoSuchMethodErrorConstructors.java#constructors-no-arg -->
```java
NoSuchMethodError noArg = new NoSuchMethodError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.NoSuchMethodError
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/NoSuchMethodError/NoSuchMethodErrorConstructors.java#constructors-message -->
```java
NoSuchMethodError withMessage = new NoSuchMethodError("方法 save() 不存在");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 方法 save() 不存在
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.NoSuchMethodError: 方法 save() 不存在
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/NoSuchMethodError/NoSuchMethodErrorConstructors.java#constructors-null-message -->
```java
NoSuchMethodError nullMessage = new NoSuchMethodError((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("toString()   -> " + nullMessage);
// => toString()   -> java.lang.NoSuchMethodError
```
<!-- /doctest -->

**抛出后按父类捕获**

<!-- doctest java/lang/NoSuchMethodError/NoSuchMethodErrorConstructors.java#constructors-catch -->
```java
try {
    throw new NoSuchMethodError("运行时找不到方法");
} catch (IncompatibleClassChangeError e) {
    System.out.println("按 IncompatibleClassChangeError 捕获 -> " + e.getClass().getName());
// => 按 IncompatibleClassChangeError 捕获 -> java.lang.NoSuchMethodError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 运行时找不到方法
}
```
<!-- /doctest -->

**按 `Error` 捕获**

<!-- doctest java/lang/NoSuchMethodError/NoSuchMethodErrorConstructors.java#constructors-catch-as-error -->
```java
try {
    throw new NoSuchMethodError();
} catch (Error e) {
    System.out.println("按 Error 捕获 -> " + e.getClass().getName());
// => 按 Error 捕获 -> java.lang.NoSuchMethodError
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.NoSuchMethodError#NoSuchMethodError, java.lang.NoSuchMethodError#NoSuchMethodError-String}}

## 参见

- [`NoSuchMethodError`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
