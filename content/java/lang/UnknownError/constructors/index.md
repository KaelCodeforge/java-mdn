---
title: UnknownError(...)
compat: java.lang.UnknownError#constructors
---

# UnknownError(...)

```java
public UnknownError()
public UnknownError(String string)
```

## 描述

`UnknownError` 的构造器重载组，共 2 个：无参构造器不带详细消息；`String` 构造器可以指定详细消息。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 两个构造器创建的对象都继承自 `VirtualMachineError` 与 `Error`，属于非受检错误。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在错误对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/UnknownError/UnknownErrorConstructors.java#constructors-no-arg -->
```java
UnknownError noArg = new UnknownError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.UnknownError
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/UnknownError/UnknownErrorConstructors.java#constructors-message -->
```java
UnknownError withMessage = new UnknownError("虚拟机内部未知错误");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 虚拟机内部未知错误
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.UnknownError: 虚拟机内部未知错误
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/UnknownError/UnknownErrorConstructors.java#constructors-null-message -->
```java
UnknownError nullMessage = new UnknownError((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
```
<!-- /doctest -->

**按 `VirtualMachineError` 捕获**

<!-- doctest java/lang/UnknownError/UnknownErrorConstructors.java#constructors-catch -->
```java
try {
    throw new UnknownError("直接抛出");
} catch (VirtualMachineError e) {
    System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getName());
// => 按 VirtualMachineError 捕获 -> java.lang.UnknownError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 直接抛出
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.UnknownError#UnknownError, java.lang.UnknownError#UnknownError-String}}

## 参见

- [`UnknownError`](../index.md) —— 这个类型的全部成员
- [`VirtualMachineError`](../../VirtualMachineError/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
