---
title: IllegalAccessError(...)
compat: java.lang.IllegalAccessError#constructors
---

# IllegalAccessError(...)

```java
public IllegalAccessError()
public IllegalAccessError(String string)
```

## 描述

`IllegalAccessError` 的构造器重载组，共 2 个：无参构造器创建一个不带详细消息的错误对象；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

- 无参构造器不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `IllegalAccessError(String)` 只设置详细消息，不设置 cause。
- 两个构造器创建的都是 `Error` 的子类对象（`IllegalAccessError` 继承自 `IncompatibleClassChangeError`），不需要在方法签名里声明 `throws`，普通业务代码也不应捕获它。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在错误对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/IllegalAccessError/IllegalAccessErrorConstructors.java#constructors-no-arg -->
```java
IllegalAccessError noArg = new IllegalAccessError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.IllegalAccessError
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/IllegalAccessError/IllegalAccessErrorConstructors.java#constructors-message -->
```java
IllegalAccessError withMessage = new IllegalAccessError("字段已无法访问");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 字段已无法访问
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.IllegalAccessError: 字段已无法访问
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/IllegalAccessError/IllegalAccessErrorConstructors.java#constructors-null-message -->
```java
IllegalAccessError nullMessage = new IllegalAccessError((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("等同于不带消息的构造器 -> " + (nullMessage.getMessage() == null));
// => 等同于不带消息的构造器 -> true
```
<!-- /doctest -->

**作为非受检的 `Error` 抛出**

<!-- doctest java/lang/IllegalAccessError/IllegalAccessErrorConstructors.java#constructors-unchecked -->
```java
try {
    throw new IllegalAccessError("运行期访问被拒绝");
} catch (IllegalAccessError e) {
    System.out.println("无需声明 throws 即可抛出 -> " + e.getMessage());
// => 无需声明 throws 即可抛出 -> 运行期访问被拒绝
    System.out.println("是 Error 的子类 -> " + (e instanceof Error));
// => 是 Error 的子类 -> true
    System.out.println("是 LinkageError 的子类 -> " + (e instanceof LinkageError));
// => 是 LinkageError 的子类 -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.IllegalAccessError#IllegalAccessError, java.lang.IllegalAccessError#IllegalAccessError-String}}

## 参见

- [`IllegalAccessError`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
