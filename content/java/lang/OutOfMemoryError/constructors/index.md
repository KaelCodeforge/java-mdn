---
title: OutOfMemoryError(...)
compat: java.lang.OutOfMemoryError#constructors
---

# OutOfMemoryError(...)

```java
public OutOfMemoryError()
public OutOfMemoryError(String string)
```

## 描述

`OutOfMemoryError` 的构造器重载组，共 2 个重载：无参构造器构造不带详细消息的错误，带 `String` 的构造器指定详细消息。两者都把异常记为错误对象，`getCause()` 均为 `null`。

- `OutOfMemoryError()`：详细消息为 `null`。
- `OutOfMemoryError(String string)`：指定详细消息，之后由 `getMessage()` 取出。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息（detail message），描述这次内存不足的情况；可以为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器**

<!-- doctest java/lang/OutOfMemoryError/OutOfMemoryErrorConstructors.java#constructors-no-arg -->
```java
OutOfMemoryError noArg = new OutOfMemoryError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.OutOfMemoryError
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/OutOfMemoryError/OutOfMemoryErrorConstructors.java#constructors-message -->
```java
OutOfMemoryError withMessage = new OutOfMemoryError("Java heap space");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> Java heap space
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.OutOfMemoryError: Java heap space
System.out.println("是 Error -> " + (withMessage instanceof Error));
// => 是 Error -> true
```
<!-- /doctest -->

**构造后抛出并按 `Error` 捕获**

<!-- doctest java/lang/OutOfMemoryError/OutOfMemoryErrorConstructors.java#constructors-message-in-catch -->
```java
try {
    throw new OutOfMemoryError("无法为对象分配内存");
} catch (Error e) {
    System.out.println("按 Error 捕获 -> " + e.getClass().getName());
// => 按 Error 捕获 -> java.lang.OutOfMemoryError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 无法为对象分配内存
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.OutOfMemoryError#OutOfMemoryError, java.lang.OutOfMemoryError#OutOfMemoryError-String}}

## 参见

- [`OutOfMemoryError`](../index.md) —— 这个类型的全部成员
- [`VirtualMachineError`](../../VirtualMachineError/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取原因
