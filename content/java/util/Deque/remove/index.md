---
title: remove()
compat: java.util.Deque#remove
---

# remove()

`Deque` 的 **`remove`** 有两个重载，分别对应两种删除：

- 无参的 **`remove()`**：取出并移除这个双端队列所表示的队列的头部（第一个元素）；队列为空时抛 `NoSuchElementException`。它等价于 {{Jref java.util.Deque#removeFirst}}，与 {{Jref java.util.Deque#poll}} 的区别只在于空队列时是否抛异常。
- 带参数的 **`remove(Object)`**：从双端队列中删掉指定元素的**第一个出现位置**；如果队列里没有这个元素，则保持不变。它等价于 {{Jref java.util.Deque#removeFirstOccurrence}}，按 `equals` 比较，判定条件为 `(o == null ? e == null : o.equals(e))`。

```java
public abstract E remove()
public abstract boolean remove(Object object)
```

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从双端队列中移除的元素（若无参重载则不接收参数）；不存在时队列不变。</dd>
</dl>

## 返回值

无参重载返回被移除的头部元素，类型为 `E`，调用后队列少一个元素。

带参数重载返回 `boolean`：队列原本包含该元素并因此发生变化时返回 `true`，否则返回 `false`（等价于“是否删掉了元素”）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 无参 `remove()`：双端队列为空 | `NoSuchElementException` |
| `remove(Object)`：指定元素的类型与这个双端队列不兼容（可选行为） | `ClassCastException` |
| `remove(Object)`：指定元素为 `null` 且该实现不允许 `null` 元素（可选行为） | `NullPointerException` |

## 示例

无参重载：删除并返回头部，空队列时抛异常：

<!-- doctest java/util/Deque/DequeJob041.java#remove-head -->
```java
{
Deque<String> d = dequeOf("a", "b");
System.out.println("{a,b} remove() -> " + d.remove() + "（删掉并返回头部，等价 removeFirst）");
// => {a,b} remove() -> a（删掉并返回头部，等价 removeFirst）
System.out.println("调用后 -> " + d);
// => 调用后 -> [b]
Deque<String> empty = new ArrayDeque<>();
try {
    empty.remove();
} catch (NoSuchElementException ex) {
    System.out.println("空双端队列 remove() -> " + ex.getClass().getName());
// => 空双端队列 remove() -> java.util.NoSuchElementException
}
}
```
<!-- /doctest -->

带参数重载：删除第一个匹配的元素，返回是否删除了：

<!-- doctest java/util/Deque/DequeJob041.java#remove-object -->
```java
{
Deque<String> d = dequeOf("a", "b", "a");
System.out.println("{a,b,a} remove(b) -> " + d.remove("b"));
// => {a,b,a} remove(b) -> true
System.out.println("调用后 -> " + d);
// => 调用后 -> [a, a]
System.out.println("再 remove(a) -> " + d.remove("a") + "（删第一个匹配的）");
// => 再 remove(a) -> true（删第一个匹配的）
System.out.println("调用后 -> " + d);
// => 调用后 -> [a]
System.out.println("remove(z) 不存在 -> " + d.remove("z") + "，不变 -> " + d);
// => remove(z) 不存在 -> false，不变 -> [a]
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#remove, java.util.Deque#remove-Object}}

## 参见

- {{Jref java.util.Deque#removeFirst}}：无参 `remove()` 的等价方法
- {{Jref java.util.Deque#removeFirstOccurrence}}：`remove(Object)` 的等价方法
- {{Jref java.util.Deque#poll}}：空队列返回 `null` 而不抛异常
- {{Jref java.util.Deque#removeLast}}：删除并返回尾部
- [`Deque`](../index.md)：这个类型的全部成员
