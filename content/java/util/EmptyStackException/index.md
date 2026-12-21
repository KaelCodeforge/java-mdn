---
title: EmptyStackException
compat: java.util.EmptyStackException
---

# EmptyStackException

**`EmptyStackException`** 由 `Stack` 类的方法抛出，用来表示栈是空的。

```java
public class EmptyStackException extends RuntimeException
```

## 描述

官方定义：`EmptyStackException` 由 `Stack` 类中的方法抛出，用来表示栈为空。`Stack` 类中的 `pop()` 和 `peek()` 在栈为空时都会抛出它：前者要取出并移除栈顶元素，后者要查看栈顶元素，两者在栈里没有任何元素时都无元素可返回。

**它是非受检异常。** `EmptyStackException` 继承自 `RuntimeException`，不需要在方法签名里声明 `throws`。如果业务上可能遇到空栈，可以在调用 `pop()` / `peek()` 前用 `isEmpty()` 判断，或者捕获这个异常做兜底处理。

**没有详细消息。** 它只有一个无参构造器，异常对象不携带详细消息，`getMessage()` 返回 `null`。请不要和 `NoSuchElementException` 混淆：空栈异常专门由 `Stack` 抛出，而 `NoSuchElementException` 是更通用的「没有更多元素」异常（例如 `Iterator.next()`、`Scanner.next()` 抛出它）。两者都继承自 `RuntimeException`，但彼此没有继承关系。

**构造对象。** 它只有一个无参构造器，详见 [`EmptyStackException(...)`](EmptyStackException/index.md)。

## 示例

**空栈 `pop()` 与 `peek()` 抛出异常**

<!-- doctest java/util/EmptyStackException/EmptyStackExceptionDemo.java#stack-pop-empty -->
```java
Stack<String> stack = new Stack<String>();
try {
    stack.pop();
} catch (EmptyStackException ex) {
    System.out.println("空栈 pop() 抛出 -> " + ex.getClass().getName());
// => 空栈 pop() 抛出 -> java.util.EmptyStackException
    System.out.println("是 RuntimeException -> " + (ex instanceof RuntimeException));
// => 是 RuntimeException -> true
}
try {
    stack.peek();
} catch (EmptyStackException ex) {
    System.out.println("空栈 peek() 抛出 -> " + ex.getClass().getName());
// => 空栈 peek() 抛出 -> java.util.EmptyStackException
}
```
<!-- /doctest -->

**非空栈正常入栈出栈**

<!-- doctest java/util/EmptyStackException/EmptyStackExceptionDemo.java#stack-push-pop-ok -->
```java
Stack<String> ok = new Stack<String>();
ok.push("底层");
ok.push("顶层");
System.out.println("pop() -> " + ok.pop());
// => pop() -> 顶层
System.out.println("剩余 -> " + ok);
// => 剩余 -> [底层]
```
<!-- /doctest -->

**构造异常对象**

<!-- doctest java/util/EmptyStackException/EmptyStackExceptionDemo.java#constructors-no-arg -->
```java
EmptyStackException e = new EmptyStackException();
System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + e.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + e);
// => toString()   -> java.util.EmptyStackException
```
<!-- /doctest -->

{{Members java.util.EmptyStackException}}

## 版本兼容性

{{Compat java.util.EmptyStackException}}

{{MemberCompat java.util.EmptyStackException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`RuntimeException`](../../lang/RuntimeException/index.md) —— 直接父类
- [`Stack`](../Stack/index.md) —— 抛出本异常的栈类
- {{Jref java.util.Stack#pop}} —— 空栈时抛出本异常
- {{Jref java.util.Stack#peek}} —— 空栈时抛出本异常
- [`EmptyStackException(...)`](EmptyStackException/index.md) —— 唯一的构造器
