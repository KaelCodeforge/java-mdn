---
title: FormatterClosedException
compat: java.util.FormatterClosedException
---

# FormatterClosedException

**`FormatterClosedException`** 在 `Formatter` 已经被关闭之后仍被使用时抛出，是非受检异常。

```java
public class FormatterClosedException extends IllegalStateException
```

## 描述

`FormatterClosedException` 是在**格式化器已经关闭**后执行操作时抛出的非受检异常。

**它是 `IllegalStateException`。** `FormatterClosedException` 继承自 `IllegalStateException`，表示对象当前状态（已关闭）不允许执行请求的操作。它同样继承自 `RuntimeException` 这一支，不需要在方法签名里声明 `throws`。

**什么时候触发。** 调用 `Formatter.close()` 之后，格式化器会被标记为已关闭；此后调用 `format(...)`、`out()` 等需要打开状态的方法都会抛出 `FormatterClosedException`。关闭后 `getMessage()` 通常返回 `null`。

**空参数约定。** 除非另有说明，向本类的任何方法或构造器传入 `null` 参数都会导致抛出 `NullPointerException`。

**构造对象。** 它只有一个无参构造器，详见 [`FormatterClosedException(...)`](FormatterClosedException/index.md)。

## 示例

**关闭后调用 `format()`**

<!-- doctest java/util/FormatterClosedException/FormatterClosedExceptionDemo.java#formatter-format-after-close -->
```java
Formatter formatter = new Formatter();
formatter.format("关闭前写入: %s", "ok");
System.out.println("关闭前 -> " + formatter);
// => 关闭前 -> 关闭前写入: ok
formatter.close();
try {
    formatter.format("%s", "x");
} catch (FormatterClosedException ex) {
    System.out.println("关闭后 format() 抛出 -> " + ex.getClass().getName());
// => 关闭后 format() 抛出 -> java.util.FormatterClosedException
    System.out.println("是 IllegalStateException -> " + (ex instanceof IllegalStateException));
// => 是 IllegalStateException -> true
}
```
<!-- /doctest -->

**关闭后调用 `out()`**

<!-- doctest java/util/FormatterClosedException/FormatterClosedExceptionDemo.java#formatter-out-after-close -->
```java
Formatter closed = new Formatter();
closed.close();
try {
    closed.out();
} catch (FormatterClosedException ex) {
    System.out.println("关闭后 out() 抛出 -> " + ex.getClass().getName());
// => 关闭后 out() 抛出 -> java.util.FormatterClosedException
}
```
<!-- /doctest -->

**按父类 `IllegalStateException` 捕获**

<!-- doctest java/util/FormatterClosedException/FormatterClosedExceptionDemo.java#throw-and-catch -->
```java
try {
    throw new FormatterClosedException();
} catch (IllegalStateException ex) {
    System.out.println("按 IllegalStateException 捕获 -> " + ex.getClass().getName());
// => 按 IllegalStateException 捕获 -> java.util.FormatterClosedException
}
```
<!-- /doctest -->

{{Members java.util.FormatterClosedException}}

## 版本兼容性

{{Compat java.util.FormatterClosedException}}

{{MemberCompat java.util.FormatterClosedException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`IllegalStateException`](../../lang/IllegalStateException/index.md) —— 直接父类
- [`Formatter`](../Formatter/index.md) —— 关闭后继续使用会抛出本异常
- {{Jref java.util.Formatter#close}} —— 关闭格式化器
- [`FormatterClosedException(...)`](FormatterClosedException/index.md) —— 唯一的构造器
