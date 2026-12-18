---
title: NoClassDefFoundError(...)
compat: java.lang.NoClassDefFoundError#constructors
---

# NoClassDefFoundError(...)

`NoClassDefFoundError` 的构造器重载组，共 2 个：无参构造器创建一个不带详细消息的错误；接收 `String` 的构造器把传入的字符串保存为详细消息。

```java
public NoClassDefFoundError()
public NoClassDefFoundError(String string)
```

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在错误对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 两个构造器创建的对象都继承自 `LinkageError` 与 `Error`，属于非受检错误，可以在方法中直接抛出而无需声明 `throws`。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/NoClassDefFoundError/NoClassDefFoundErrorBasics.java#constructors-no-arg -->
```java
NoClassDefFoundError noArg = new NoClassDefFoundError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.NoClassDefFoundError
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/NoClassDefFoundError/NoClassDefFoundErrorBasics.java#constructors-message -->
```java
NoClassDefFoundError withMessage = new NoClassDefFoundError("com.example.Missing");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> com.example.Missing
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.NoClassDefFoundError: com.example.Missing
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/NoClassDefFoundError/NoClassDefFoundErrorBasics.java#constructors-null-message -->
```java
NoClassDefFoundError nullMessage = new NoClassDefFoundError((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));
// => 等同于不带消息 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.NoClassDefFoundError#NoClassDefFoundError, java.lang.NoClassDefFoundError#NoClassDefFoundError-String}}

## 参见

- [`NoClassDefFoundError`](../index.md) —— 这个类型的全部成员
- [`LinkageError`](../../LinkageError/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
