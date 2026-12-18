---
title: MatchException(...)
compat: java.lang.MatchException#MatchException
---

# MatchException(...)

`MatchException` 只有一个构造器：同时指定详细消息与根因，创建一个表示模式匹配意外失败的非受检异常。

```java
public MatchException(String message, Throwable cause)
```

## 参数

<dl class="api-list">
<dt><code>message</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；允许为 <code>null</code>。</dd>
<dt><code>cause</code></dt>
<dd>导致匹配失败的根因，保存在异常对象中供 <code>getCause()</code> 读取；允许为 <code>null</code>，表示原因不存在或未知。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `(String, Throwable)`：同时设置详细消息与 cause，两者都允许为 `null`；`getMessage()` 返回传入的 `message`，不会自动并入 cause 的消息。
- 模式匹配过程中因为访问器方法抛出异常而由运行时抛出的 `MatchException`，会把原始异常设置为 cause。
- 它继承自 `RuntimeException`，属于非受检异常，可以在方法中直接抛出而无需声明 `throws`。

## 示例

**指定详细消息与根因**

<!-- doctest java/lang/MatchException/MatchExceptionBasics.java#constructor-message-cause -->
```java
IllegalStateException cause = new IllegalStateException("根因异常");
MatchException built = new MatchException("模式匹配意外失败", cause);
System.out.println("getMessage() -> " + built.getMessage());
// => getMessage() -> 模式匹配意外失败
System.out.println("getCause() == cause -> " + (built.getCause() == cause));
// => getCause() == cause -> true
System.out.println("toString() -> " + built);
// => toString() -> java.lang.MatchException: 模式匹配意外失败
```
<!-- /doctest -->

**消息或根因传 `null`**

<!-- doctest java/lang/MatchException/MatchExceptionBasics.java#constructor-null-values -->
```java
MatchException nullMessage = new MatchException(null, cause);
System.out.println("message 为 null 时 getMessage() -> " + nullMessage.getMessage());
// => message 为 null 时 getMessage() -> null
System.out.println("getCause() == cause -> " + (nullMessage.getCause() == cause));
// => getCause() == cause -> true
MatchException nullCause = new MatchException("只有消息", null);
System.out.println("cause 为 null 时 getCause() -> " + nullCause.getCause());
// => cause 为 null 时 getCause() -> null
System.out.println("cause 为 null 时 getMessage() -> " + nullCause.getMessage());
// => cause 为 null 时 getMessage() -> 只有消息
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.MatchException#MatchException}}

## 参见

- [`MatchException`](../index.md) —— 这个类型的全部成员
- [`RuntimeException`](../../RuntimeException/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
