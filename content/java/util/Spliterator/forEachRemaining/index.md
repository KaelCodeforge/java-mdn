---
title: forEachRemaining()
compat: java.util.Spliterator#forEachRemaining
---

# forEachRemaining()

```java
public void forEachRemaining(java.util.function.Consumer<? super T> action)
```

## 描述

`Spliterator` 的 **`forEachRemaining`** 在当前线程里按顺序对每个剩余元素执行给定的 `action`，直到全部元素处理完，或者 `action` 抛出异常为止。报告了 {{Jref java.util.Spliterator#ORDERED}} 时，动作按相遇顺序执行；`action` 抛出的异常会原样传给调用方。

它在语义上等价于循环调用 `tryAdvance`，但批量实现通常能省去逐元素的调用与检查，所以默认实现之外的具体实现大多会重写它。调用完成后这个 Spliterator 已被耗尽，再次调用不会重复产生元素。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对每个剩余元素执行的操作；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |
| `action` 执行时自己抛出异常 | 原样传给调用方，遍历就此中止 |

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#forEachRemaining-basic -->
```java
{
List<String> seen = new ArrayList<String>();
Spliterator<String> sp = new ArrayList<String>(Arrays.asList("a", "b", "c", "d")).spliterator();
sp.tryAdvance(seen::add);
sp.forEachRemaining(seen::add);
System.out.println("先 tryAdvance 一个再 forEachRemaining -> " + seen);
// => 先 tryAdvance 一个再 forEachRemaining -> [a, b, c, d]
sp.forEachRemaining(seen::add);
System.out.println("耗尽后再 forEachRemaining 不重复 -> " + seen);
// => 耗尽后再 forEachRemaining 不重复 -> [a, b, c, d]
try {
    new ArrayList<String>(Arrays.asList("a")).spliterator().forEachRemaining(null);
} catch (NullPointerException ex) {
    System.out.println("action 为 null -> NullPointerException");
// => action 为 null -> NullPointerException
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#forEachRemaining}}

## 参见

- {{Jref java.util.Spliterator#tryAdvance}}：逐个处理，每次只前进一个元素
- {{Jref java.util.Spliterator#estimateSize}}：遍历前估算剩余元素个数
- {{Jref java.util.Spliterator#ORDERED}}：决定动作按什么顺序执行
- [`Spliterator`](../index.md)：这个接口的全部成员
