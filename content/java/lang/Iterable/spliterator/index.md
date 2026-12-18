---
title: spliterator()
compat: java.lang.Iterable#spliterator
---

# spliterator()

`Iterable` 的 **`spliterator`** 默认方法创建一个覆盖本 `Iterable` 所述元素的 `Spliterator`，用于顺序或并行遍历。

```java
public Spliterator<T> spliterator()
```

默认实现从本对象的 `iterator()` 创建一个**提前绑定**（early-binding）的 Spliterator，并继承该迭代器的 fail-fast 特性。提前绑定指 Spliterator 在创建时就绑定了要遍历的来源，而不是等到第一次遍历开始才绑定。

规范说明默认实现通常应当被重写：它返回的 Spliterator 分片能力较差、不报告大小，也不报告任何特征。具体来说，默认实现的 `estimateSize()` 返回 `Long.MAX_VALUE`（没有 `SIZED` 特征），`characteristics()` 为 `0`，`hasCharacteristics` 对 `ORDERED`、`SORTED` 等特征都返回 `false`。实现类几乎总能提供更好的实现；例如 `List` 和集合类返回的 Spliterator 会报告 `ORDERED`、`SIZED` 等特征，并支持切分为子 Spliterator。

## 返回值

返回 `Spliterator<T>`，覆盖本 `Iterable` 描述的元素。默认实现返回的是提前绑定到 `iterator()` 的 Spliterator：`estimateSize()` 为 `Long.MAX_VALUE`，`characteristics()` 为 `0`（不包含 `ORDERED`、`SIZED` 等特征），并继承迭代器的 fail-fast 特性；重写了本方法的实现类可以返回报告精确大小和特征的 Spliterator。

## 示例

**默认实现：不报告大小和特征，但仍能遍历全部元素**

<!-- doctest java/lang/Iterable/IterableJob092.java#spliterator-default -->
```java
Iterable<String> bag = new Iterable<String>() {
    @Override
    public Iterator<String> iterator() {
        return Arrays.asList("red", "green", "blue").iterator();
    }
};
Spliterator<String> sp = bag.spliterator();
System.out.println("默认实现的 estimateSize: " + sp.estimateSize());
// => 默认实现的 estimateSize: 9223372036854775807
System.out.println("默认实现报告 ORDERED: " + sp.hasCharacteristics(Spliterator.ORDERED));
// => 默认实现报告 ORDERED: false
System.out.println("默认实现报告 SIZED: " + sp.hasCharacteristics(Spliterator.SIZED));
// => 默认实现报告 SIZED: false
System.out.println("characteristics 位掩码: " + sp.characteristics());
// => characteristics 位掩码: 0
sp.forEachRemaining(item -> System.out.println("遍历到: " + item));
// => 遍历到: red
// => 遍历到: green
// => 遍历到: blue
```
<!-- /doctest -->

**集合覆盖的实现：SIZED、ORDERED，支持 tryAdvance 与 forEachRemaining**

<!-- doctest java/lang/Iterable/IterableJob092.java#spliterator-list -->
```java
List<String> list = Arrays.asList("a", "b", "c");
Spliterator<String> sp = list.spliterator();
System.out.println("List 的实现: ORDERED=" + sp.hasCharacteristics(Spliterator.ORDERED)
        + ", SIZED=" + sp.hasCharacteristics(Spliterator.SIZED)
        + ", estimateSize=" + sp.estimateSize());
// => List 的实现: ORDERED=true, SIZED=true, estimateSize=3
boolean advanced = sp.tryAdvance(item -> System.out.println("tryAdvance 处理: " + item));
// => tryAdvance 处理: a
System.out.println("tryAdvance 返回: " + advanced + "，随后 estimateSize=" + sp.estimateSize());
// => tryAdvance 返回: true，随后 estimateSize=2
StringBuilder rest = new StringBuilder();
sp.forEachRemaining(item -> rest.append(item).append(' '));
System.out.println("forEachRemaining 处理剩余元素: " + rest.toString().trim());
// => forEachRemaining 处理剩余元素: b c
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Iterable#spliterator}}

## 参见

- {{Jref java.lang.Iterable#iterator}}：默认实现通过它创建 Spliterator
- {{Jref java.lang.Iterable#forEach}}：顺序遍历的简单入口
- [`Iterable`](../index.md)：这个类型的全部成员
