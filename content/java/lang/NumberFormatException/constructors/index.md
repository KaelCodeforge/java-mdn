---
title: NumberFormatException(...)
compat: java.lang.NumberFormatException#constructors
---

# NumberFormatException(...)

```java
public NumberFormatException()
public NumberFormatException(String string)
```

## 描述

`NumberFormatException` 的构造器重载组，共 2 个：无参构造器创建不带详细消息的异常；带 `String` 参数的构造器把传入的字符串保存为详细消息，之后可通过 `getMessage()` 读取。

两个构造器都调用父类 `IllegalArgumentException` 的对应构造器。标准库的解析方法（如 `Integer.parseInt`）解析失败时会用带消息的构造器抛出它；业务代码也可以用这两个构造器构造实例，表达自己的格式校验失败。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 两个构造器创建的异常都继承自 `IllegalArgumentException`（以及 `RuntimeException`），属于非受检异常，可以直接抛出而无需在方法签名里声明 `throws`。
- 消息里最好带上导致失败的输入字符串或字段名，便于定位问题；但不要在程序里解析消息文本做判断。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息（detail message），保存在异常对象中供 <code>getMessage()</code> 读取；只属于带参构造器，无参构造器没有消息，<code>getMessage()</code> 返回 <code>null</code>。传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/NumberFormatException/NumberFormatExceptionConstructors.java#constructors-no-arg -->
```java
NumberFormatException noArg = new NumberFormatException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.NumberFormatException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/NumberFormatException/NumberFormatExceptionConstructors.java#constructors-message -->
```java
NumberFormatException withMessage = new NumberFormatException("For input string: \"abc\"");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> For input string: "abc"
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.NumberFormatException: For input string: "abc"
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/NumberFormatException/NumberFormatExceptionConstructors.java#constructors-null-message -->
```java
NumberFormatException nullMessage = new NumberFormatException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("toString()   -> " + nullMessage);
// => toString()   -> java.lang.NumberFormatException
```
<!-- /doctest -->

**抛出后按 `IllegalArgumentException` 捕获**

<!-- doctest java/lang/NumberFormatException/NumberFormatExceptionConstructors.java#constructors-catch -->
```java
try {
    throw new NumberFormatException("非法数字: xyz");
} catch (IllegalArgumentException e) {
    System.out.println("按 IllegalArgumentException 捕获 -> " + e.getClass().getName());
// => 按 IllegalArgumentException 捕获 -> java.lang.NumberFormatException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 非法数字: xyz
}
```
<!-- /doctest -->

**按 `RuntimeException` 捕获**

<!-- doctest java/lang/NumberFormatException/NumberFormatExceptionConstructors.java#constructors-catch-as-runtime-exception -->
```java
try {
    throw new NumberFormatException();
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.NumberFormatException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.NumberFormatException#NumberFormatException, java.lang.NumberFormatException#NumberFormatException-String}}

## 参见

- [`NumberFormatException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
