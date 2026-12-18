---
title: push()
compat: java.util.Deque#push
---

# push()

```java
public abstract void push(E element)
```

## 描述

`Deque` 的 **`push`** 把一个元素压入这个双端队列所表示的栈（也就是插入双端队列的**头部**），只要不违反容量限制就立即完成；没有空间时抛 `IllegalStateException`。

它等价于 {{Jref java.util.Deque#addFirst}}，与 {{Jref java.util.Deque#pop}} 配对使用，实现后进先出（LIFO）的栈。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要压入栈的元素；实现不允许 <code>null</code> 时不能传 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 因容量限制当前无法加入 | `IllegalStateException` |
| 元素的类型不允许加入这个双端队列 | `ClassCastException` |
| 元素为 `null` 且该实现不允许 `null` | `NullPointerException` |
| 元素的某个属性不允许加入 | `IllegalArgumentException` |

## 示例

连续入栈后查看栈顶，以及禁止 `null` 时的异常：

<!-- doctest java/util/Deque/DequeJob041.java#push-basic -->
```java
{
Deque<String> stack = new ArrayDeque<>();
stack.push("a");
stack.push("b");
System.out.println("push(a)、push(b) 后 -> " + stack + "（压到头部，后进先出）");
// => push(a)、push(b) 后 -> [b, a]（压到头部，后进先出）
System.out.println("栈顶 -> " + stack.peekFirst());
// => 栈顶 -> b
try {
    stack.push(null);
} catch (NullPointerException ex) {
    System.out.println("push(null) -> " + ex.getClass().getName());
// => push(null) -> java.lang.NullPointerException
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#push}}

## 参见

- {{Jref java.util.Deque#pop}}：配对的出栈操作
- {{Jref java.util.Deque#addFirst}}：等价的方法
- {{Jref java.util.Deque#peek}}：查看栈顶而不弹出
- [`Deque`](../index.md)：这个类型的全部成员
