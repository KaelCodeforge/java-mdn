---
title: NoSuchElementException
compat: java.util.NoSuchElementException
---

# NoSuchElementException

**`NoSuchElementException`** 由各种访问元素的方法抛出，表示被请求的元素不存在。

```java
public class NoSuchElementException extends RuntimeException
```

## 描述

当调用方请求的元素不存在时，各类访问器方法通过抛出 `NoSuchElementException` 来表明这一情况。官方点名的方法有 `Enumeration.nextElement()` 与 `Iterator.next()`；标准库中还有多处成员在「没有下一个元素」时抛出它：

- `Iterator.next()`：迭代已经结束、没有更多元素时；
- `Enumeration.nextElement()`：枚举中没有更多元素时；
- `Optional.get()`：值为空时抛出，消息为 `No value present`；
- `Queue.remove()` 与 `ArrayDeque.remove()`：队列为空时；
- `Scanner.next()`：没有更多 token 时。

**非受检异常。** 它继承自 `RuntimeException`，不需要在方法签名里声明 `throws`。常见做法是先判断有没有下一个元素（如 `hasNext()`、`isPresent()`），确实需要取值时再捕获 `NoSuchElementException` 兜底。

**与 `EmptyStackException` 的区别。** 两者都继承自 `RuntimeException`，但彼此没有继承关系：`Stack.pop()` 与 `Stack.peek()` 在空栈时抛出的是 `EmptyStackException`，不是 `NoSuchElementException`。

**消息。** 无参构造器创建的异常没有详细消息，`getMessage()` 返回 `null`；带字符串的构造器把该字符串保存为详细消息。

**构造对象。** 详见 [`NoSuchElementException(...)`](constructors/index.md)。

## 示例

**迭代器耗尽后继续调用 `next()`**

<!-- doctest java/util/NoSuchElementException/NoSuchElementExceptionDemo.java#class-overview -->
```java
List<String> one = new ArrayList<String>();
one.add("only");
Iterator<String> it = one.iterator();
System.out.println("第一次 next() -> " + it.next());
// => 第一次 next() -> only
try {
    it.next();
} catch (NoSuchElementException e) {
    System.out.println("越界 next() 抛出 -> " + e.getClass().getName());
// => 越界 next() 抛出 -> java.util.NoSuchElementException
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> null
    System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
// => 是 RuntimeException -> true
}
```
<!-- /doctest -->

**空集合的迭代器**

<!-- doctest java/util/NoSuchElementException/NoSuchElementExceptionDemo.java#iterator-empty -->
```java
Iterator<String> emptyIt = Collections.<String>emptyList().iterator();
try {
    emptyIt.next();
} catch (NoSuchElementException e) {
    System.out.println("空集合的 next() -> " + e.getClass().getSimpleName());
// => 空集合的 next() -> NoSuchElementException
}
```
<!-- /doctest -->

**`Optional.empty().get()`**

<!-- doctest java/util/NoSuchElementException/NoSuchElementExceptionDemo.java#optional-get -->
```java
try {
    Optional.<String>empty().get();
} catch (NoSuchElementException e) {
    System.out.println("Optional.empty().get() -> " + e.getClass().getName());
// => Optional.empty().get() -> java.util.NoSuchElementException
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> No value present
}
```
<!-- /doctest -->

**空队列的 `remove()`**

<!-- doctest java/util/NoSuchElementException/NoSuchElementExceptionDemo.java#queue-remove -->
```java
try {
    new ArrayDeque<String>().remove();
} catch (NoSuchElementException e) {
    System.out.println("空队列 remove() -> " + e.getClass().getName());
// => 空队列 remove() -> java.util.NoSuchElementException
}
```
<!-- /doctest -->

**空输入的 `Scanner.next()`**

<!-- doctest java/util/NoSuchElementException/NoSuchElementExceptionDemo.java#scanner-next -->
```java
Scanner scanner = new Scanner("");
try {
    scanner.next();
} catch (NoSuchElementException e) {
    System.out.println("空输入 next() -> " + e.getClass().getName());
// => 空输入 next() -> java.util.NoSuchElementException
} finally {
    scanner.close();
}
```
<!-- /doctest -->

**空栈抛出的是 `EmptyStackException`**

<!-- doctest java/util/NoSuchElementException/NoSuchElementExceptionDemo.java#stack-not-same -->
```java
Stack<String> stack = new Stack<String>();
try {
    stack.pop();
} catch (RuntimeException e) {
    System.out.println("空栈 pop() 抛出 -> " + e.getClass().getName());
// => 空栈 pop() 抛出 -> java.util.EmptyStackException
    System.out.println("是 NoSuchElementException -> " + (e instanceof NoSuchElementException));
// => 是 NoSuchElementException -> false
}
```
<!-- /doctest -->

{{Members java.util.NoSuchElementException}}

## 版本兼容性

{{Compat java.util.NoSuchElementException}}

{{MemberCompat java.util.NoSuchElementException}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- {{Jref java.util.Iterator#next}}：没有下一个元素时抛出本异常
- {{Jref java.util.Optional#get}}：值为空时抛出本异常
- [`EmptyStackException`](../EmptyStackException/index.md)：空栈时由 `Stack` 抛出的另一个非受检异常
- [`NoSuchElementException(...)`](constructors/index.md)：本类的两个构造器
