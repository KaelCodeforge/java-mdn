---
title: ArrayStoreException(...)
compat: java.lang.ArrayStoreException#constructors
---

# ArrayStoreException(...)

```java
public ArrayStoreException()
public ArrayStoreException(String string)
```

## 描述

`ArrayStoreException` 的构造器重载组，共 2 个：无参构造器创建一个不带详细消息的异常；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 虚拟机在数组存储类型不符时会自动创建并抛出该异常；也可以在自定义的数组检查逻辑中用这两个构造器主动创建。
- 两个构造器创建的异常都继承自 `RuntimeException`，属于非受检异常。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/ArrayStoreException/ArrayStoreExceptionConstructors.java#constructors-no-arg -->
```java
ArrayStoreException noArg = new ArrayStoreException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.ArrayStoreException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/ArrayStoreException/ArrayStoreExceptionConstructors.java#constructors-message -->
```java
ArrayStoreException withMessage = new ArrayStoreException("不能存入该类型的元素");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 不能存入该类型的元素
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.ArrayStoreException: 不能存入该类型的元素
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/ArrayStoreException/ArrayStoreExceptionConstructors.java#constructors-null-message -->
```java
ArrayStoreException nullMessage = new ArrayStoreException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
```
<!-- /doctest -->

**作为非受检异常抛出并捕获**

<!-- doctest java/lang/ArrayStoreException/ArrayStoreExceptionConstructors.java#constructors-unchecked -->
```java
try {
    throw new ArrayStoreException("直接抛出");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.ArrayStoreException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ArrayStoreException#ArrayStoreException, java.lang.ArrayStoreException#ArrayStoreException-String}}

## 参见

- [`ArrayStoreException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
