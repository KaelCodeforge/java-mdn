---
title: pop()
compat: java.util.Deque#pop
---

# pop()

```java
public abstract E pop()
```

## 描述

`Deque` 的 **`pop`** 从这个双端队列所表示的栈顶弹出一个元素，也就是**移除并返回双端队列的第一个元素**。如果双端队列为空，抛 `NoSuchElementException`。

它等价于 {{Jref java.util.Deque#removeFirst}}，与 {{Jref java.util.Deque#push}} 配对使用，实现后进先出（LIFO）的栈；官方推荐用 `Deque` 代替旧的 `Stack` 类。

## 返回值

返回被移除的头部元素，即所谓“栈顶”元素，类型为 `E`。调用后队列少一个元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 双端队列为空 | `NoSuchElementException` |

## 示例

把双端队列当栈用：`push` 入栈、`pop` 出栈，以及空栈时的异常：

<!-- doctest java/util/Deque/DequeJob041.java#pop-basic -->
```java
{
Deque<String> stack = new ArrayDeque<>();
stack.push("a");
stack.push("b");
System.out.println("push(a)、push(b) 后 -> " + stack);
// => push(a)、push(b) 后 -> [b, a]
System.out.println("pop() -> " + stack.pop() + "（栈顶即队头）");
// => pop() -> b（栈顶即队头）
System.out.println("再 pop() -> " + stack.pop() + "，之后 -> " + stack);
// => 再 pop() -> a，之后 -> []
try {
    stack.pop();
} catch (NoSuchElementException ex) {
    System.out.println("空双端队列 pop() -> " + ex.getClass().getName());
// => 空双端队列 pop() -> java.util.NoSuchElementException
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#pop}}

## 参见

- {{Jref java.util.Deque#push}}：配对的入栈操作
- {{Jref java.util.Deque#removeFirst}}：等价的方法
- {{Jref java.util.Deque#pollFirst}}：空队列返回 `null` 而不抛异常
- [`Deque`](../index.md)：这个类型的全部成员
