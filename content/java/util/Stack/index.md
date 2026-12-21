---
title: Stack
compat: java.util.Stack
---

# Stack

**`Stack`** 是继承自 `Vector` 的「后进先出」（LIFO）对象栈：它用 `Vector` 的最后一项当栈顶，提供 `push`、`pop`、`peek`、`empty`、`search` 五个操作；新代码应优先使用功能更完整、更一致的 `Deque` 实现。

## 描述

`Stack` 类表示一个**后进先出（LIFO）**的对象栈。它继承自 `Vector`，并扩展了五个操作，使一个向量可以当作栈来使用：

```java
public class Stack<E> extends java.util.Vector<E>
```

| 操作 | 作用 |
|---|---|
| {{Jref java.util.Stack#push}} | 把元素压入栈顶 |
| {{Jref java.util.Stack#pop}} | 移除并返回栈顶元素 |
| {{Jref java.util.Stack#peek}} | 查看栈顶元素但不移除 |
| {{Jref java.util.Stack#empty}} | 判断栈是否为空 |
| {{Jref java.util.Stack#search}} | 查找元素距栈顶的距离 |

栈刚创建时不包含任何元素。类型参数 `E` 表示栈中元素的类型。

### 与 Vector 的关系

`Stack` 直接继承 `Vector`：`push` 的效果与 `addElement(item)` 相同，栈顶就是 `Vector` 的最后一项（`elementAt(size() - 1)`），`pop` 和 `peek` 都从最后一项读取。因此 `Vector` 的按索引操作（如 `add(int, E)`、`remove(int)`、`set`）也能直接作用于栈对象，但这些操作不遵循栈的约定，滥用会破坏 LIFO 顺序；按栈语义使用时只调用上面五个方法。

### 优先使用 Deque

`Deque` 接口及其实现提供了更完整、更一致的 LIFO 栈操作，应当优先于本类使用。例如：

```java
Deque<Integer> stack = new ArrayDeque<Integer>();
```

`Stack` 的 `search` 使用 `equals` 比较元素，与栈顶距离最近的重复元素会先被找到；`pop` 与 `peek` 在空栈上抛出 `EmptyStackException`。

**基本用法：后进先出**

<!-- doctest java/util/Stack/StackJob083.java#class-overview -->
```java
Stack<String> stack = new Stack<String>();
stack.push("甲");
stack.push("乙");
System.out.println("栈顶 peek: " + stack.peek());
// => 栈顶 peek: 乙
System.out.println("pop 取出: " + stack.pop());
// => pop 取出: 乙
System.out.println("剩余内容: " + stack);
// => 剩余内容: [甲]
```
<!-- /doctest -->

{{Members java.util.Stack}}

## 版本兼容性

{{Compat java.util.Stack}}

{{MemberCompat java.util.Stack}}

## 参见

- [`java.util.Deque`](../Deque/index.md) —— 推荐替代 `Stack` 的双端队列接口
- [`java.util.ArrayDeque`](../ArrayDeque/index.md) —— `Deque` 的数组实现，常用作栈
- [`java.util.Vector`](../Vector/index.md) —— `Stack` 继承的向量类
- [`java.util`](../index.md) —— 本包全部类型
