---
title: forEachRemaining()
compat: java.util.Iterator#forEachRemaining
---

# forEachRemaining()

```java
public void forEachRemaining(java.util.function.Consumer<? super E> action)
```

## 描述

对迭代器**剩下的**每个元素依次执行给定的动作，直到全部处理完或动作抛出异常。已经走过了几个元素（调用过几次 `next`）不会重来，只消费当前位置之后的部分。

如果迭代顺序有规定，动作就按该顺序执行。动作自己抛出的异常（包括运行时异常）会原样传给调用方，后面的元素不再处理。默认实现等价于：

```java
while (hasNext())
    action.accept(next());
```

也就是说，它内部仍然逐个调用 `hasNext()` 和 `next()`：元素会被全部消费掉，迭代器随之耗尽。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对每个剩余元素执行的动作。不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |
| `action` 执行时抛出异常 | 原样传给调用方（不再处理后续元素） |

## 示例

<!-- doctest java/util/Iterator/IteratorBasics.java#forEach-remaining -->
```java
Iterator<String> remaining = Arrays.asList("a", "b", "c", "d").iterator();
System.out.println("先手动取一个: " + remaining.next());
// => 先手动取一个: a
final StringBuilder seen = new StringBuilder();
remaining.forEachRemaining(s -> seen.append(s));
System.out.println("剩下依次交给 action: " + seen);
// => 剩下依次交给 action: bcd
Iterator<String> exhausted = Arrays.asList("x").iterator();
exhausted.next();
final int[] calls = {0};
exhausted.forEachRemaining(s -> calls[0]++);
System.out.println("已耗尽后再调用执行次数: " + calls[0]);
// => 已耗尽后再调用执行次数: 0
try {
    remaining.forEachRemaining(null);
} catch (NullPointerException e) {
    System.out.println("action 为 null: " + e.getClass().getSimpleName());
// => action 为 null: NullPointerException
}
```
<!-- /doctest -->

先手动 `next()` 取走一个，剩下的交给 `forEachRemaining` 一口气处理；已经耗尽的迭代器再调用一次，动作一次也不会执行；传 `null` 直接抛 `NullPointerException`。

## 版本兼容性

{{Compat java.util.Iterator#forEachRemaining}}

## 参见

- {{Jref java.util.Iterator#hasNext}} —— 判断还剩没剩元素
- {{Jref java.util.Iterator#next}} —— 逐个取出元素
- [`Iterator`](../index.md) —— 这个接口的全部成员
