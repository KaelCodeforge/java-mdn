---
title: InputMismatchException
compat: java.util.InputMismatchException
---

# InputMismatchException

**`InputMismatchException`** 由 `Scanner` 抛出，表示取回的 token 与期望类型的模式不匹配，或者超出了期望类型的取值范围。

```java
public class InputMismatchException extends java.util.NoSuchElementException
```

## 描述

`InputMismatchException` 由 `Scanner` 抛出，用来表示两种情况：取回的 token **不匹配期望类型的模式**，或者 token 的内容虽然格式像，但**超出了期望类型的取值范围**。例如，用 `nextInt()` 读取输入时遇到 `"abc"` 会抛出它，遇到超出 `int` 范围的超长数字同样会抛出它。

**它是 `NoSuchElementException` 的子类。** `InputMismatchException` 继承自 `NoSuchElementException`，后者又继承自 `RuntimeException`，因此它属于非受检异常，不需要在方法签名里声明 `throws`。按 `NoSuchElementException` 或 `RuntimeException` 捕获也能接住它。

**出错后 token 没有被消耗。** `Scanner` 的 `nextInt()`、`nextDouble()` 等方法解析失败时不会前进位置，导致失败的 token 仍然留在扫描器里。因此捕获异常之后通常可以调用 `next()` 取走并丢弃这个 token，再继续后面的读取。

**无参构造器不设置消息。** `InputMismatchException()` 创建的异常 `getMessage()` 返回 `null`；`Scanner` 抛出的异常也常常没有详细消息。需要自定义消息时使用 `InputMismatchException(String)`。

**构造对象。** 它有两个构造器：无参和指定详细消息，详见 [`InputMismatchException(...)`](constructors/index.md)。

## 示例

**读取非数字 token 抛出异常，token 保留在扫描器里**

<!-- doctest java/util/InputMismatchException/InputMismatchExceptionDemo.java#scanner-mismatch -->
```java
Scanner scanner = new Scanner("abc");
try {
    scanner.nextInt();
} catch (InputMismatchException e) {
    System.out.println("读取 int 遇到 \"abc\" 抛出 -> " + e.getClass().getName());
// => 读取 int 遇到 "abc" 抛出 -> java.util.InputMismatchException
    System.out.println("是 NoSuchElementException 的子类 -> "
            + (e instanceof java.util.NoSuchElementException));
// => 是 NoSuchElementException 的子类 -> true
}
System.out.println("出错后 next() 仍能读到原 token -> " + scanner.next());
// => 出错后 next() 仍能读到原 token -> abc
```
<!-- /doctest -->

**token 超出 int 范围**

<!-- doctest java/util/InputMismatchException/InputMismatchExceptionDemo.java#scanner-out-of-range -->
```java
Scanner big = new Scanner("99999999999999999999");
try {
    big.nextInt();
} catch (InputMismatchException e) {
    System.out.println("超出 int 范围也会抛出 InputMismatchException -> "
            + (e instanceof InputMismatchException));
// => 超出 int 范围也会抛出 InputMismatchException -> true
}
```
<!-- /doctest -->

**正常读取整数**

<!-- doctest java/util/InputMismatchException/InputMismatchExceptionDemo.java#scanner-ok -->
```java
Scanner ok = new Scanner("42 7");
System.out.println("正常输入 -> " + ok.nextInt() + ", " + ok.nextInt());
// => 正常输入 -> 42, 7
```
<!-- /doctest -->

{{Members java.util.InputMismatchException}}

## 版本兼容性

{{Compat java.util.InputMismatchException}}

{{MemberCompat java.util.InputMismatchException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`NoSuchElementException`](../NoSuchElementException/index.md) —— 直接父类
- [`Scanner`](../Scanner/index.md) —— 抛出本异常的扫描器
- {{Jref java.util.Scanner#nextInt}} —— token 不是整数或超出范围时抛出本异常
- [`InputMismatchException(...)`](constructors/index.md) —— 两个构造器
