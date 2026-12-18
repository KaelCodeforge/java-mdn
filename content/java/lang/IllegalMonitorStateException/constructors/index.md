---
title: IllegalMonitorStateException(...)
compat: java.lang.IllegalMonitorStateException#constructors
---

# IllegalMonitorStateException(...)

`IllegalMonitorStateException` 的构造器重载组，共 2 个：无参构造器创建一个不带详细消息的异常对象；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

```java
public IllegalMonitorStateException()
public IllegalMonitorStateException(String string)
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
- `IllegalMonitorStateException(String)` 只设置详细消息，不设置 cause。
- 它继承自 `RuntimeException`，属于非受检异常，不需要在方法签名里声明 `throws`。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/IllegalMonitorStateException/IllegalMonitorStateExceptionConstructors.java#constructors-no-arg -->
```java
IllegalMonitorStateException noArg = new IllegalMonitorStateException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.IllegalMonitorStateException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/IllegalMonitorStateException/IllegalMonitorStateExceptionConstructors.java#constructors-message -->
```java
IllegalMonitorStateException withMessage = new IllegalMonitorStateException("调用 wait 前必须持有对象监视器");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 调用 wait 前必须持有对象监视器
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.IllegalMonitorStateException: 调用 wait 前必须持有对象监视器
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/IllegalMonitorStateException/IllegalMonitorStateExceptionConstructors.java#constructors-null-message -->
```java
IllegalMonitorStateException nullMessage = new IllegalMonitorStateException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("等同于不带消息的构造器 -> " + (nullMessage.getMessage() == null));
// => 等同于不带消息的构造器 -> true
```
<!-- /doctest -->

**按 `RuntimeException` 捕获**

<!-- doctest java/lang/IllegalMonitorStateException/IllegalMonitorStateExceptionConstructors.java#constructors-unchecked -->
```java
try {
    throw new IllegalMonitorStateException("没有持有锁");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.IllegalMonitorStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.IllegalMonitorStateException#IllegalMonitorStateException, java.lang.IllegalMonitorStateException#IllegalMonitorStateException-String}}

## 参见

- [`IllegalMonitorStateException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
