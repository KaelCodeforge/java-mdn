---
title: iterator()
compat: java.util.Spliterators#iterator
---

# iterator()

```java
public static Iterator<T> iterator(java.util.Spliterator<? extends T> spliterator)
public static PrimitiveIterator.OfDouble iterator(java.util.Spliterator.OfDouble spliterator)
public static PrimitiveIterator.OfInt iterator(java.util.Spliterator.OfInt spliterator)
public static PrimitiveIterator.OfLong iterator(java.util.Spliterator.OfLong spliterator)
```

## 描述

`Spliterators` 的 **`iterator`** 把一个 `Spliterator` 包装成 `Iterator`：对象版 `Spliterator` 对应 `Iterator<T>`，三个基本类型特化分别对应 `PrimitiveIterator.OfInt`、`OfLong`、`OfDouble`。

它让只认 `Iterator` 的旧代码或 API 也能消费 `Spliterator` 背后的数据源。返回的是适配器：调用 `hasNext()` / `next()`（或基本类型版本的 `nextInt()` / `nextLong()` / `nextDouble()`）时才通过 `tryAdvance` 从原 spliterator 取下一个元素。

遍历应当只通过返回的迭代器完成：**返回之后再去操作原 `spliterator`，遍历行为是未定义的**。迭代器耗尽后继续调用 `next()` 系列方法会按 `Iterator` 契约抛出 `NoSuchElementException`。

## 参数

<dl class="api-list">
<dt><code>spliterator</code></dt>
<dd>要包装的数据源。对象版接受任意 <code>Spliterator&lt;? extends T&gt;</code>，返回 <code>Iterator&lt;T&gt;</code>；三个基本类型重载分别接受 <code>Spliterator.OfInt</code>、<code>Spliterator.OfLong</code>、<code>Spliterator.OfDouble</code>，返回对应的 <code>PrimitiveIterator</code>。</dd>
</dl>

## 返回值

对象版返回一个新的 `Iterator<T>`；参数是 `Spliterator.OfInt`、`Spliterator.OfLong`、`Spliterator.OfDouble` 时分别返回新的 `PrimitiveIterator.OfInt`、`PrimitiveIterator.OfLong`、`PrimitiveIterator.OfDouble`。每次调用都创建一个新的适配器，迭代器本身持有遍历进度。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `spliterator` 为 `null` | `NullPointerException` |
| 迭代器已耗尽后调用 `next()` / `nextInt()` / `nextLong()` / `nextDouble()` | `NoSuchElementException` |

## 示例

**四种重载的遍历、空迭代器与 null 参数**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#iterator -->
```java
List<String> itList = Arrays.asList("alpha", "beta", "gamma");
Iterator<String> it = Spliterators.iterator(itList.spliterator());
final StringBuilder itSeen = new StringBuilder();
while (it.hasNext()) {
    itSeen.append(it.next()).append(';');
}
System.out.println("对象迭代器: " + itSeen);
// => 对象迭代器: alpha;beta;gamma;
PrimitiveIterator.OfInt itInt = Spliterators.iterator(
        Spliterators.spliterator(new int[]{1, 2, 3}, Spliterator.ORDERED));
final StringBuilder intSeen = new StringBuilder();
while (itInt.hasNext()) {
    intSeen.append(itInt.nextInt()).append(' ');
}
System.out.println("OfInt 迭代器: " + intSeen);
// => OfInt 迭代器: 1 2 3 
PrimitiveIterator.OfLong itLong = Spliterators.iterator(
        Spliterators.spliterator(new long[]{10L, 20L}, Spliterator.ORDERED));
System.out.println("OfLong 的 nextLong: " + itLong.nextLong() + "，" + itLong.nextLong());
// => OfLong 的 nextLong: 10，20
PrimitiveIterator.OfDouble itDouble = Spliterators.iterator(
        Spliterators.spliterator(new double[]{1.5, 2.5}, Spliterator.ORDERED));
System.out.println("OfDouble 的 nextDouble: " + itDouble.nextDouble() + "，" + itDouble.nextDouble());
// => OfDouble 的 nextDouble: 1.5，2.5
Iterator<String> itEmpty = Spliterators.iterator(Spliterators.<String>emptySpliterator());
System.out.println("空 spliterator 的 hasNext: " + itEmpty.hasNext());
// => 空 spliterator 的 hasNext: false
try {
    itEmpty.next();
} catch (NoSuchElementException e) {
    System.out.println("空迭代器 next 抛 " + e.getClass().getSimpleName());
// => 空迭代器 next 抛 NoSuchElementException
}
try {
    Spliterators.iterator((Spliterator<String>) null);
} catch (NullPointerException e) {
    System.out.println("null spliterator 抛 " + e.getClass().getSimpleName());
// => null spliterator 抛 NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterators#iterator-Spliterator, java.util.Spliterators#iterator-SpliteratorOfDouble, java.util.Spliterators#iterator-SpliteratorOfInt, java.util.Spliterators#iterator-SpliteratorOfLong}}

## 参见

- {{Jref java.util.Spliterators#spliterator-Collection-int}} —— 从集合反向创建 spliterator
- {{Jref java.util.Spliterators#spliteratorUnknownSize-Iterator-int}} —— 从迭代器创建 spliterator
- [`Spliterator`](../../Spliterator/) —— 被包装的数据源协议
- [`Spliterators`](../index.md) —— 这个类型的全部成员
