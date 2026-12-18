---
title: IndexOutOfBoundsException
compat: java.lang.IndexOutOfBoundsException
---

# IndexOutOfBoundsException

**`IndexOutOfBoundsException`** 表示某种下标（例如数组、字符串或 `Vector` 的下标）超出了有效范围，是所有下标越界异常的通用父类。

```java
public class IndexOutOfBoundsException extends RuntimeException
```

## 描述

当某个下标超出有效范围时抛出 `IndexOutOfBoundsException`。javadoc 明确说：下标可以来自数组、字符串或 `Vector` 这类有序结构。以长度为 `n` 的序列为例，合法下标是 `0` 到 `n - 1`，负数或大于等于 `n` 的下标都会越界。

**应用程序可以继承它来表示类似的下标错误。** javadoc 专门写明「Applications can subclass this class to indicate similar exceptions」：自定义的集合、缓冲区或槽位结构在自己的下标校验失败时，可以定义 `IndexOutOfBoundsException` 的子类并抛出，让调用方既能按具体子类处理，也能统一按父类捕获。

**标准库里的常见子类：**

| 子类 | 触发场景 |
|---|---|
| `ArrayIndexOutOfBoundsException` | 访问数组时下标为负或不小于数组长度 |
| `StringIndexOutOfBoundsException` | 字符串的 `charAt`、`substring` 等使用非法下标 |

需要同时接住数组和字符串的越界错误时，捕获父类 `IndexOutOfBoundsException` 即可。

**它是非受检异常。** 继承链是 `IndexOutOfBoundsException` → `RuntimeException` → `Exception` → `Throwable`，不需要在方法签名里声明 `throws`。多数情况下它表示调用方的下标计算有误；能预先校验的地方（例如 `index >= 0 && index < list.size()`）优先校验。

**构造对象。** 它有两个构造器：无参构造器和 `IndexOutOfBoundsException(String)`，详见 [`IndexOutOfBoundsException(...)`](constructors/)。

## 示例

**数组下标越界，按父类捕获**

<!-- doctest java/lang/IndexOutOfBoundsException/IndexOutOfBoundsExceptionBasics.java#array-index -->
```java
int[] numbers = {10, 20, 30};
int value = -1;
try {
    value = numbers[3];
} catch (IndexOutOfBoundsException e) {
    System.out.println("数组越界 -> " + e.getClass().getName());
// => 数组越界 -> java.lang.ArrayIndexOutOfBoundsException
    System.out.println("是 ArrayIndexOutOfBoundsException -> " + (e instanceof ArrayIndexOutOfBoundsException));
// => 是 ArrayIndexOutOfBoundsException -> true
}
```
<!-- /doctest -->

**字符串下标越界，按父类捕获**

<!-- doctest java/lang/IndexOutOfBoundsException/IndexOutOfBoundsExceptionBasics.java#string-index -->
```java
try {
    "abc".charAt(5);
} catch (IndexOutOfBoundsException e) {
    System.out.println("字符串越界 -> " + e.getClass().getName());
// => 字符串越界 -> java.lang.StringIndexOutOfBoundsException
    System.out.println("是 StringIndexOutOfBoundsException -> " + (e instanceof StringIndexOutOfBoundsException));
// => 是 StringIndexOutOfBoundsException -> true
}
```
<!-- /doctest -->

**自定义子类**

<!-- doctest java/lang/IndexOutOfBoundsException/IndexOutOfBoundsExceptionBasics.java#custom-subclass -->
```java
try {
    throw new InvalidSlotException("槽位下标必须在 0 到 3 之间");
} catch (IndexOutOfBoundsException e) {
    System.out.println("自定义子类 -> " + e.getClass().getSimpleName());
// => 自定义子类 -> InvalidSlotException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 槽位下标必须在 0 到 3 之间
}
```
<!-- /doctest -->

{{Members java.lang.IndexOutOfBoundsException}}

## 版本兼容性

{{Compat java.lang.IndexOutOfBoundsException}}

{{MemberCompat java.lang.IndexOutOfBoundsException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类
- [`ArrayIndexOutOfBoundsException`](../ArrayIndexOutOfBoundsException/index.md) —— 数组下标越界时抛出
- [`StringIndexOutOfBoundsException`](../StringIndexOutOfBoundsException/index.md) —— 字符串下标越界时抛出
- {{Jref java.lang.String#charAt}} —— 字符串按下标取字符，越界时抛子类异常
