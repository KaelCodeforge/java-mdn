---
title: ArrayIndexOutOfBoundsException(...)
compat: java.lang.ArrayIndexOutOfBoundsException#constructors
---

# ArrayIndexOutOfBoundsException(...)

```java
public ArrayIndexOutOfBoundsException()
public ArrayIndexOutOfBoundsException(String string)
public ArrayIndexOutOfBoundsException(int index)
```

## 描述

`ArrayIndexOutOfBoundsException` 的构造器重载组，共 3 个：无参构造器不带详细消息；`String` 构造器指定详细消息；`int` 构造器接收非法下标，并自动生成 `Array index out of range: 下标` 形式的详细消息。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- `(int index)`：详细消息固定为 `"Array index out of range: " + index`，例如传入 `5` 时 `getMessage()` 返回 `Array index out of range: 5`。
- 三个构造器创建的异常都继承自 `IndexOutOfBoundsException`，属于非受检异常。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
<dt><code>index</code></dt>
<dd>导致异常的非法下标。构造器会把它拼进详细消息，格式为 <code>Array index out of range: </code> 后接该整数。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/ArrayIndexOutOfBoundsException/ArrayIndexOutOfBoundsExceptionConstructors.java#constructors-no-arg -->
```java
ArrayIndexOutOfBoundsException noArg = new ArrayIndexOutOfBoundsException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.ArrayIndexOutOfBoundsException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/ArrayIndexOutOfBoundsException/ArrayIndexOutOfBoundsExceptionConstructors.java#constructors-message -->
```java
ArrayIndexOutOfBoundsException withMessage =
        new ArrayIndexOutOfBoundsException("下标不能为负数");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 下标不能为负数
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.ArrayIndexOutOfBoundsException: 下标不能为负数
```
<!-- /doctest -->

**指定非法下标**

<!-- doctest java/lang/ArrayIndexOutOfBoundsException/ArrayIndexOutOfBoundsExceptionConstructors.java#constructors-index -->
```java
ArrayIndexOutOfBoundsException withIndex = new ArrayIndexOutOfBoundsException(5);
System.out.println("getMessage() -> " + withIndex.getMessage());
// => getMessage() -> Array index out of range: 5
System.out.println("toString()   -> " + withIndex);
// => toString()   -> java.lang.ArrayIndexOutOfBoundsException: Array index out of range: 5
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/ArrayIndexOutOfBoundsException/ArrayIndexOutOfBoundsExceptionConstructors.java#constructors-null-message -->
```java
ArrayIndexOutOfBoundsException nullMessage =
        new ArrayIndexOutOfBoundsException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
```
<!-- /doctest -->

**按 `IndexOutOfBoundsException` 捕获**

<!-- doctest java/lang/ArrayIndexOutOfBoundsException/ArrayIndexOutOfBoundsExceptionConstructors.java#constructors-catch -->
```java
try {
    throw new ArrayIndexOutOfBoundsException(2);
} catch (IndexOutOfBoundsException e) {
    System.out.println("按 IndexOutOfBoundsException 捕获 -> " + e.getClass().getName());
// => 按 IndexOutOfBoundsException 捕获 -> java.lang.ArrayIndexOutOfBoundsException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> Array index out of range: 2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ArrayIndexOutOfBoundsException#ArrayIndexOutOfBoundsException, java.lang.ArrayIndexOutOfBoundsException#ArrayIndexOutOfBoundsException-String, java.lang.ArrayIndexOutOfBoundsException#ArrayIndexOutOfBoundsException-int}}

## 参见

- [`ArrayIndexOutOfBoundsException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
