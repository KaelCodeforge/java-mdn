---
title: push()
compat: java.util.ArrayDeque#push
---

# push()

```java
public void push(E element)
```

## 描述

`ArrayDeque` 的 **`push(E)`** 把元素压入本 deque 所表示的栈：换句话说，就是把元素插入 deque 的队头。它等价于 `addFirst(E)`，与 `pop()` 互为对偶操作。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要压入栈的元素，不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `element` 为 `null` | `NullPointerException` |

## 示例

**压入的元素成为新的队头**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#push-basic -->
```java
ArrayDeque<String> pushed = new ArrayDeque<>();
pushed.push("a");
pushed.push("b");
System.out.println("push(\"a\") 再 push(\"b\") -> " + pushed);
// => push("a") 再 push("b") -> [b, a]
System.out.println("队头 peekFirst() -> " + pushed.peekFirst());
// => 队头 peekFirst() -> b
try {
    pushed.push(null);
} catch (NullPointerException ex) {
    System.out.println("push(null) -> " + ex.getClass().getName());
// => push(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#push}}

## 参见

- {{Jref java.util.ArrayDeque#pop}}：弹出栈顶元素
- {{Jref java.util.ArrayDeque#addFirst}}：`push(E)` 等价的方法
- [`ArrayDeque`](../index.md)：这个类型的全部成员
