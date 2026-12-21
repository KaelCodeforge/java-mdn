---
title: FormatterClosedException(...)
compat: java.util.FormatterClosedException#FormatterClosedException
---

# FormatterClosedException(...)

```java
public FormatterClosedException()
```

## 描述

`FormatterClosedException` 只有一个无参构造器，用来创建格式化器已关闭时抛出的异常。

- 构造出的异常对象 `getMessage()` 与 `getCause()` 都返回 `null`。
- 它继承自 `IllegalStateException`，属于非受检异常。
- `Formatter.close()` 之后再调用 `format()`、`out()` 等方法会抛出这个异常。

## 返回值

没有返回值。

## 示例

**构造对象并查看属性**

<!-- doctest java/util/FormatterClosedException/FormatterClosedExceptionDemo.java#constructors-no-arg -->
```java
FormatterClosedException e = new FormatterClosedException();
System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + e.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + e);
// => toString()   -> java.util.FormatterClosedException
```
<!-- /doctest -->

**触发 FormatterClosedException**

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

## 版本兼容性

{{Compat java.util.FormatterClosedException#FormatterClosedException}}

## 参见

- [`FormatterClosedException`](../index.md) —— 这个类型的全部成员
- [`Formatter`](../../Formatter/index.md) —— 会抛出本异常的类
- {{Jref java.util.Formatter#close}} —— 关闭格式化器后继续使用会触发本异常
