---
title: tryAdvance()
compat: java.util.Spliterator#tryAdvance
---

# tryAdvance()

```java
public abstract boolean tryAdvance(java.util.function.Consumer<? super T> action)
```

## 描述

`Spliterator` 的 **`tryAdvance`** 尝试处理下一个剩余元素：如果还有剩余元素，就对它执行给定的 `action` 并返回 `true`；否则什么也不做并返回 `false`。报告了 {{Jref java.util.Spliterator#ORDERED}} 时，处理的是相遇顺序中的下一个元素。

它是逐个遍历元素的基本原语：把 `hasNext()` 与 `next()` 合并成一次调用，既减少每个元素的调用开销，也避免了两个方法分开时固有的竞态。`action` 抛出的异常会原样传给调用方。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对下一个剩余元素执行的操作；不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：进入方法时尚有元素可处理（即已对下一个元素执行了 `action`）返回 `true`；进入时已经没有剩余元素则返回 `false`。每次返回 `true` 恰好前进一个元素，返回 `false` 时不再前进。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |
| `action` 执行时自己抛出异常 | 原样传给调用方 |

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#tryAdvance-basic -->
```java
{
Spliterator<String> sp = new ArrayList<String>(Arrays.asList("a", "b", "c")).spliterator();
List<String> items = new ArrayList<String>();
List<String> steps = new ArrayList<String>();
while (sp.tryAdvance(items::add)) {
    steps.add("取到 " + items.get(items.size() - 1) + "，剩余 estimateSize=" + sp.estimateSize());
}
System.out.println("每次 tryAdvance -> " + steps);
// => 每次 tryAdvance -> [取到 a，剩余 estimateSize=2, 取到 b，剩余 estimateSize=1, 取到 c，剩余 estimateSize=0]
System.out.println("耗尽后 tryAdvance 返回 false，已收集 -> " + items);
// => 耗尽后 tryAdvance 返回 false，已收集 -> [a, b, c]
Spliterator<String> emptySp = Spliterators.emptySpliterator();
List<String> single = new ArrayList<String>();
System.out.println("空 spliterator 第一次 tryAdvance -> " + emptySp.tryAdvance(single::add));
// => 空 spliterator 第一次 tryAdvance -> false
try {
    new ArrayList<String>(Arrays.asList("a")).spliterator().tryAdvance(null);
} catch (NullPointerException ex) {
    System.out.println("action 为 null -> NullPointerException");
// => action 为 null -> NullPointerException
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#tryAdvance}}

## 参见

- {{Jref java.util.Spliterator#forEachRemaining}}：一次处理全部剩余元素
- {{Jref java.util.Spliterator#trySplit}}：把一部分元素分出去
- {{Jref java.util.Spliterator#ORDERED}}：决定“下一个元素”是哪个
- [`Spliterator`](../index.md)：这个接口的全部成员
