---
title: StringIndexOutOfBoundsException(...)
compat: java.lang.StringIndexOutOfBoundsException#constructors
---

# StringIndexOutOfBoundsException(...)

```java
public StringIndexOutOfBoundsException()
public StringIndexOutOfBoundsException(String string)
public StringIndexOutOfBoundsException(int index)
```

## 描述

`StringIndexOutOfBoundsException` 的构造器重载组，共 3 个：无参构造器不带详细消息；`String` 构造器指定详细消息；`int` 构造器接收非法下标，并自动生成 `String index out of range: 下标` 形式的详细消息。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- `(int index)`：详细消息固定为 `"String index out of range: " + index`，例如传入 `7` 时 `getMessage()` 返回 `String index out of range: 7`。
- 三个构造器创建的异常都继承自 `IndexOutOfBoundsException`，属于非受检异常。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
<dt><code>index</code></dt>
<dd>导致异常的非法下标。构造器会把它拼进详细消息，格式为 <code>String index out of range: </code> 后接该整数。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/StringIndexOutOfBoundsException/StringIndexOutOfBoundsExceptionConstructors.java#constructors-no-arg -->
```java
StringIndexOutOfBoundsException noArg = new StringIndexOutOfBoundsException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.StringIndexOutOfBoundsException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/StringIndexOutOfBoundsException/StringIndexOutOfBoundsExceptionConstructors.java#constructors-message -->
```java
StringIndexOutOfBoundsException withMessage =
        new StringIndexOutOfBoundsException("字符串下标非法");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 字符串下标非法
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.StringIndexOutOfBoundsException: 字符串下标非法
```
<!-- /doctest -->

**指定非法下标**

<!-- doctest java/lang/StringIndexOutOfBoundsException/StringIndexOutOfBoundsExceptionConstructors.java#constructors-index -->
```java
StringIndexOutOfBoundsException withIndex = new StringIndexOutOfBoundsException(7);
System.out.println("getMessage() -> " + withIndex.getMessage());
// => getMessage() -> String index out of range: 7
```
<!-- /doctest -->

**按 `IndexOutOfBoundsException` 捕获**

<!-- doctest java/lang/StringIndexOutOfBoundsException/StringIndexOutOfBoundsExceptionConstructors.java#constructors-catch -->
```java
try {
    throw new StringIndexOutOfBoundsException(2);
} catch (IndexOutOfBoundsException e) {
    System.out.println("按 IndexOutOfBoundsException 捕获 -> " + e.getClass().getName());
// => 按 IndexOutOfBoundsException 捕获 -> java.lang.StringIndexOutOfBoundsException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> String index out of range: 2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringIndexOutOfBoundsException#StringIndexOutOfBoundsException, java.lang.StringIndexOutOfBoundsException#StringIndexOutOfBoundsException-String, java.lang.StringIndexOutOfBoundsException#StringIndexOutOfBoundsException-int}}

## 参见

- [`StringIndexOutOfBoundsException`](../index.md) —— 这个类型的全部成员
- [`IndexOutOfBoundsException`](../../IndexOutOfBoundsException/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
