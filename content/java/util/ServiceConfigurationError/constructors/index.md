---
title: ServiceConfigurationError(...)
compat: java.util.ServiceConfigurationError#constructors
---

# ServiceConfigurationError(...)

```java
public ServiceConfigurationError(String message)
public ServiceConfigurationError(String message, Throwable cause)
```

## 描述

`ServiceConfigurationError` 的构造器重载组，共 2 个：一个只指定详细消息，另一个同时指定详细消息与原因。

- `(String message)`：设置详细消息，`getCause()` 返回 `null`。
- `(String message, Throwable cause)`：同时设置详细消息与原因，`getCause()` 返回传入的同一个对象；两个参数都允许传 `null`。
- 两个构造器创建的对象都属于 `Error`（非受检），编译器不会要求调用方捕获。

## 参数

<dl class="api-list">
<dt><code>message</code></dt>
<dd>详细消息；为 <code>null</code> 时表示没有消息。</dd>
<dt><code>cause</code></dt>
<dd>导致本次错误的原始原因；为 <code>null</code> 时表示原因不存在或未知。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**只指定详细消息**

<!-- doctest java/util/ServiceConfigurationError/ServiceConfigurationErrorDemo.java#constructors-message -->
```java
ServiceConfigurationError withMessage = new ServiceConfigurationError("提供者配置格式有误");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 提供者配置格式有误
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
```
<!-- /doctest -->

**同时指定详细消息与原因**

<!-- doctest java/util/ServiceConfigurationError/ServiceConfigurationErrorDemo.java#constructors-message-cause -->
```java
Throwable root = new ClassNotFoundException("com.example.MissingProvider");
ServiceConfigurationError withCause =
        new ServiceConfigurationError("提供者类找不到", root);
System.out.println("getMessage() -> " + withCause.getMessage());
// => getMessage() -> 提供者类找不到
System.out.println("getCause() 是同一个对象 -> " + (withCause.getCause() == root));
// => getCause() 是同一个对象 -> true
```
<!-- /doctest -->

**消息与原因都为 `null`**

<!-- doctest java/util/ServiceConfigurationError/ServiceConfigurationErrorDemo.java#constructors-nulls -->
```java
ServiceConfigurationError nullMessage = new ServiceConfigurationError(null);
System.out.println("msg 为 null 时 getMessage() -> " + nullMessage.getMessage());
// => msg 为 null 时 getMessage() -> null
ServiceConfigurationError nullBoth = new ServiceConfigurationError(null, null);
System.out.println("都为 null 时 getCause() -> " + nullBoth.getCause());
// => 都为 null 时 getCause() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ServiceConfigurationError#ServiceConfigurationError-String, java.util.ServiceConfigurationError#ServiceConfigurationError-String-Throwable}}

## 参见

- [`ServiceConfigurationError`](../index.md)：这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}}：读取详细消息
- {{Jref java.lang.Throwable#getCause}}：读取原因
- [`ServiceLoader`](../../ServiceLoader/index.md)：加载服务提供者、抛出本错误的类
