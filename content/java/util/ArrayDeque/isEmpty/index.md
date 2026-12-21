---
title: isEmpty()
compat: java.util.ArrayDeque#isEmpty
---

# isEmpty()

```java
public boolean isEmpty()
```

## 描述

`ArrayDeque` 的 **`isEmpty`** 判断双端队列是否不含任何元素：没有元素返回 `true`，否则返回 `false`。

值等于 `size() == 0`，判断是否为空应当用它或 `isEmpty()`，而不是 `poll()` 之后是否得到 `null`（尽管 `ArrayDeque` 本身不允许 `null` 元素，但用布尔判断意图更清楚）。

## 返回值

返回 `boolean`：队列中元素个数为 0 时返回 `true`，否则返回 `false`。只读判断，不修改队列。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#isEmpty-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>();
System.out.println("新建 -> isEmpty=" + deque.isEmpty());
// => 新建 -> isEmpty=true
deque.add("a");
System.out.println("add 后 -> isEmpty=" + deque.isEmpty());
// => add 后 -> isEmpty=false
deque.poll();
System.out.println("poll 后 -> isEmpty=" + deque.isEmpty());
// => poll 后 -> isEmpty=true

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#isEmpty}}

## 参见

- {{Jref java.util.ArrayDeque#size}}：元素个数
- {{Jref java.util.ArrayDeque#clear}}：清空队列
- {{Jref java.util.ArrayDeque#peek}}：查看队头，空队列返回 `null`
- [`ArrayDeque`](../index.md)：这个类型的全部成员
