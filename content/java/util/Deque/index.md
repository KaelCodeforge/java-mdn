---
title: Deque
compat: java.util.Deque
---

# Deque

**`Deque`** 是支持在两端插入和删除元素的线性集合（double ended queue，通常读作 "deck"）。它既能当先进先出的队列用，也能当后进先出的栈用，是旧 `Stack` 类的推荐替代。

## 描述

| 操作 | 头部：抛异常 | 头部：特殊返回值 | 尾部：抛异常 | 尾部：特殊返回值 |
|---|---|---|---|---|
| 插入 | {{Jref java.util.Deque#addFirst}} | {{Jref java.util.Deque#offerFirst}} | {{Jref java.util.Deque#addLast}} | {{Jref java.util.Deque#offerLast}} |
| 移除 | {{Jref java.util.Deque#removeFirst}} | {{Jref java.util.Deque#pollFirst}} | {{Jref java.util.Deque#removeLast}} | {{Jref java.util.Deque#pollLast}} |
| 查看 | {{Jref java.util.Deque#getFirst}} | {{Jref java.util.Deque#peekFirst}} | {{Jref java.util.Deque#getLast}} | {{Jref java.util.Deque#peekLast}} |

大多数 `Deque` 实现不限制元素个数，但这个接口同样支持容量受限的实现。上面每一种操作都有两种形式：一种在操作失败时抛异常，另一种返回特殊值（`null` 或 `false`，视操作而定）。后一种插入形式是专门为容量受限的 `Deque` 实现设计的；在大多数实现里，插入操作不会失败。

### 当作队列（FIFO）

`Deque` 继承自 `Queue`。当双端队列当作队列使用时，表现为先进先出：元素从尾部加入、从头部移除。从 `Queue` 继承的方法与 `Deque` 方法对应如下：

| `Queue` 方法 | 等价的 `Deque` 方法 |
|---|---|
| `add(e)` | {{Jref java.util.Deque#addLast}} |
| `offer(e)` | {{Jref java.util.Deque#offerLast}} |
| `remove()` | {{Jref java.util.Deque#removeFirst}} |
| `poll()` | {{Jref java.util.Deque#pollFirst}} |
| `element()` | {{Jref java.util.Deque#getFirst}} |
| `peek()` | {{Jref java.util.Deque#peekFirst}} |

### 当作栈（LIFO）

双端队列也可以当作后进先出的栈使用，此时应当优先选 `Deque`，而不是遗留的 `Stack` 类。当作栈时，元素从双端队列的**开头**压入和弹出：

| `Stack` 方法 | 等价的 `Deque` 方法 |
|---|---|
| `push(e)` | {{Jref java.util.Deque#addFirst}} |
| `pop()` | {{Jref java.util.Deque#removeFirst}} |
| `peek()` | {{Jref java.util.Deque#peekFirst}} |

注意 {{Jref java.util.Deque#peek}} 在队列和栈两种用法下都成立：无论哪种情况，元素都从双端队列的开头取。

### 其他约定

- 删除内部元素有两个专门的方法：{{Jref java.util.Deque#removeFirstOccurrence}} 和 {{Jref java.util.Deque#removeLastOccurrence}}。
- 与 `List` 不同，这个接口**不提供**按索引访问元素的方法。
- 接口并不严格禁止插入 `null`，但强烈鼓励实现禁止它。官方也强烈建议使用者**不要**利用允许插入 `null` 的实现去插入 `null`，因为多个方法用 `null` 作为特殊返回值来表示双端队列为空，`null` 元素会让返回值产生歧义。
- `Deque` 实现通常不定义基于元素内容的 `equals` 和 `hashCode`，而是继承 `Object` 基于对象身份的版本。
- 元素类型 `E` 是这个集合所持有元素的类型。
- 这个接口是 Java Collections Framework 的成员。

示例：两端进出与栈用法。

<!-- doctest java/util/Deque/DequeJob041.java#class-overview -->
```java
{
Deque<String> d = new ArrayDeque<>();
d.addLast("b");
d.addFirst("a");
d.addLast("c");
System.out.println("addFirst(a)、addLast(b)、addLast(c) 后 -> " + d);
// => addFirst(a)、addLast(b)、addLast(c) 后 -> [a, b, c]
System.out.println("队头 getFirst=" + d.getFirst() + "，队尾 getLast=" + d.getLast());
// => 队头 getFirst=a，队尾 getLast=c
System.out.println("队头出队 pollFirst()=" + d.pollFirst() + "，之后 -> " + d);
// => 队头出队 pollFirst()=a，之后 -> [b, c]
System.out.println("队尾出队 pollLast()=" + d.pollLast() + "，之后 -> " + d);
// => 队尾出队 pollLast()=c，之后 -> [b]
}
```
<!-- /doctest -->

<!-- doctest java/util/Deque/DequeJob041.java#class-stack -->
```java
{
Deque<String> stack = new ArrayDeque<>();
stack.push("bottom");
stack.push("middle");
stack.push("top");
System.out.println("push 三次后 -> " + stack);
// => push 三次后 -> [top, middle, bottom]
System.out.println("peek() -> " + stack.peek());
// => peek() -> top
System.out.println("pop() -> " + stack.pop() + "，之后 -> " + stack);
// => pop() -> top，之后 -> [middle, bottom]
}
```
<!-- /doctest -->

<!-- doctest java/util/Deque/DequeJob041.java#class-null -->
```java
{
Deque<String> d = new ArrayDeque<>();
try {
    d.addFirst(null);
} catch (NullPointerException ex) {
    System.out.println("addFirst(null) -> " + ex.getClass().getName() + "（ArrayDeque 不允许 null）");
// => addFirst(null) -> java.lang.NullPointerException（ArrayDeque 不允许 null）
}
System.out.println("空队列 peekFirst() -> " + d.peekFirst() + "，pollFirst() -> " + d.pollFirst());
// => 空队列 peekFirst() -> null，pollFirst() -> null
}
```
<!-- /doctest -->

{{Members java.util.Deque}}

## 版本兼容性

{{Compat java.util.Deque}}

{{MemberCompat java.util.Deque}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`Queue`](../Queue/index.md)：单端队列接口，`Deque` 继承了它
- [`ArrayDeque`](../ArrayDeque/index.md)：基于数组的可变长 `Deque` 实现
- [`LinkedList`](../LinkedList/index.md)：同样实现了 `Deque` 的链表
- [`Stack`](../Stack/index.md)：遗留的栈类，新代码推荐改用 `Deque`
