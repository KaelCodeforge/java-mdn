---
title: EmptyStackException(...)
compat: java.util.EmptyStackException#EmptyStackException
---

# EmptyStackException(...)

`EmptyStackException` 只有一个无参构造器，创建一个以 `null` 作为错误消息字符串的空栈异常。

```java
public EmptyStackException()
```

## 返回值

没有返回值。

## 说明

- 构造出的异常对象 `getMessage()` 与 `getCause()` 都返回 `null`。
- 它继承自 `RuntimeException`，属于非受检异常。
- `Stack.pop()`、`Stack.peek()` 在栈为空时会抛出这个异常。

## 示例

**构造对象并查看属性**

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

**触发空栈异常**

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

## 版本兼容性

{{Compat java.util.EmptyStackException#EmptyStackException}}

## 参见

- [`EmptyStackException`](../index.md) —— 这个类型的全部成员
- [`Stack`](../../Stack/index.md) —— 抛出本异常的栈类
- {{Jref java.util.Stack#pop}} —— 空栈时抛出本异常
