---
title: Spliterator
compat: java.util.Spliterator
---

# Spliterator

**`Spliterator`** 是用于**遍历和分片**元素源的对象。它能逐个或批量地消费元素，也能把自己切成多份交给别的线程处理，是 `Stream` 并行能力的底层协议。

```java
public interface Spliterator<T>
```

## 描述

### 是什么

`Spliterator` 所覆盖的元素源可以是数组、`Collection`、IO 通道，或者一个生成器函数。它既能单独遍历元素（{{Jref java.util.Spliterator#tryAdvance}}），也能在当前线程里顺序批量遍历（{{Jref java.util.Spliterator#forEachRemaining}}）；还可以通过 {{Jref java.util.Spliterator#trySplit}} 把一部分元素划分出去，成为另一个 `Spliterator`，用于可能并行的操作。

不能分片，或者分片高度不平衡、效率低下的 Spliterator，很难从并行中获益。遍历和分片都会**消耗**元素：每个 Spliterator 只适合参与一次批量计算。

### 特征集合

Spliterator 通过 {{Jref java.util.Spliterator#characteristics}} 报告关于自身结构、元素源和元素的一组特征，取值是下面这些常量按位或（OR）组成的位集合：

| 特征 | 含义 | 典型来源 |
|---|---|---|
| {{Jref java.util.Spliterator#ORDERED}} | 元素有相遇顺序 | `List`、`LinkedHashSet` |
| {{Jref java.util.Spliterator#DISTINCT}} | 任意两个相遇的元素都不相等 | `Set` |
| {{Jref java.util.Spliterator#SORTED}} | 相遇顺序遵循某种排序，必同时报告 `ORDERED` | `SortedSet`、`NavigableSet` |
| {{Jref java.util.Spliterator#SIZED}} | 遍历前 `estimateSize()` 给出有限的精确大小 | 覆盖整个 `Collection` 的 Spliterator |
| {{Jref java.util.Spliterator#NONNULL}} | 遇到的元素不会为 `null` | 多数并发集合、队列、映射 |
| {{Jref java.util.Spliterator#IMMUTABLE}} | 元素源不可结构性修改 | `CopyOnWriteArrayList` |
| {{Jref java.util.Spliterator#CONCURRENT}} | 元素源可被多线程安全地并发修改 | 并发集合 |
| {{Jref java.util.Spliterator#SUBSIZED}} | 所有 `trySplit()` 产生的子 Spliterator 都是 `SIZED` 且 `SUBSIZED` | `ArrayList` |

客户端可以用这些特征控制、特化或简化计算：`Collection` 的 Spliterator 报告 `SIZED`，`Set` 的报告 `DISTINCT`，`SortedSet` 的还会报告 `SORTED`。部分特征还会额外约束方法行为，例如报告了 `ORDERED` 时遍历方法必须符合其文档规定的顺序。将来可能定义新特征，所以实现者不应当给自己未列出的取值赋予含义。

### 绑定、延迟绑定与 fail-fast

既没有报告 `IMMUTABLE` 也没有报告 `CONCURRENT` 的 Spliterator，应当有成文策略说明两件事：它什么时候**绑定**（bind）到元素源；绑定之后如何检测元素源的结构性干扰。

- **延迟绑定**（late-binding）：Spliterator 在首次遍历、首次分片或首次查询估计大小时才绑定到元素源，而不是在创建时绑定。
- 非延迟绑定的 Spliterator 在构造时、或首次调用任意方法时绑定。

绑定之前对源做的修改，会在遍历时反映出来。绑定之后，如果检测到结构性干扰，应当尽最大努力抛出 `ConcurrentModificationException`；这样做的 Spliterator 称为 **fail-fast**。批量遍历方法 `forEachRemaining()` 可以优化遍历，在全部元素遍历完之后再检查结构性干扰，而不是逐元素检查、立即失败。

### 大小估计

Spliterator 通过 {{Jref java.util.Spliterator#estimateSize}} 提供剩余元素数量的估计值。理想情况下，正如 `SIZED` 特征所反映的，这个值精确等于一次成功遍历将遇到的元素个数。即使无法精确知道，估计值对正在对源进行的操作仍然有用，例如帮助判断应当继续分片，还是按顺序遍历剩余元素。

### 线程安全

尽管 Spliterator 在并行算法里明显有用，但它们**不预期是线程安全的**；使用 Spliterator 的并行算法实现应当保证同一时间只有一个线程使用它。这通常通过**串行线程封闭**（serial thread confinement）达成，它往往是递归分解型并行算法的自然结果：调用 `trySplit()` 的线程可以把返回的 Spliterator 移交给另一个线程，后者再去遍历或进一步切分它。

如果两个或多个线程并发操作同一个 Spliterator，分片与遍历的行为是未定义的。如果原线程要把一个 Spliterator 移交给其他线程处理，最好在移交给之前还没有用 `tryAdvance()` 消费任何元素，因为某些保证（例如 `SIZED` Spliterator 的 `estimateSize()` 的准确性）只在遍历开始之前成立。

### 基本类型特化

`Spliterator` 为 `int`、`long`、`double` 值提供了基本类型子类型特化：{{Jref java.util.Spliterator#OfInt}}、{{Jref java.util.Spliterator#OfLong}}、{{Jref java.util.Spliterator#OfDouble}}，它们都继承自 {{Jref java.util.Spliterator#OfPrimitive}}。

这些子类型从 `Spliterator` 继承的默认 `tryAdvance(Consumer)` 和 `forEachRemaining(Consumer)` 会把基本类型值装箱成对应的包装类实例，这种装箱可能抵消使用基本类型特化带来的性能优势。要避免装箱，应当使用对应的基本类型方法：例如优先用 `Spliterator.OfInt#tryAdvance(java.util.function.IntConsumer)` 和 `Spliterator.OfInt#forEachRemaining(java.util.function.IntConsumer)`，而不是 `Spliterator.OfInt#tryAdvance(java.util.function.Consumer)` 与 `Spliterator.OfInt#forEachRemaining(java.util.function.Consumer)`。用装箱方法遍历基本类型值，不会改变这些值转换成包装对象后被遇到的顺序。

系统属性 `org.openjdk.java.util.stream.tripwire` 设为 `true` 时，在基本类型子类型特化上进行装箱会输出诊断警告。

### 与 `Iterator` 的比较

与 `Iterator` 一样，Spliterator 用于遍历元素源。`Spliterator` API 在设计上既支持顺序遍历，也支持高效并行遍历：它既能分解，也能单元素迭代。此外，通过 Spliterator 访问元素的协议，每个元素的开销比 `Iterator` 更小，并且避免了 `hasNext()` 与 `next()` 分成两个方法所固有的竞态。

### 结构性干扰的管理

对可变源来说，如果在 Spliterator 绑定到数据源之后、遍历结束之前，源被结构性干扰（添加、替换或删除元素），可能产生任意且不确定的行为。例如在使用 `java.util.stream` 框架时，这类干扰会带来任意、不确定的结果。

官方给出的管理方式，大致按推荐程度从高到低排列：

1. 源不能被结构性干扰。例如 `java.util.concurrent.CopyOnWriteArrayList` 的实例是不可变源，由它创建的 Spliterator 报告 `IMMUTABLE`。
2. 源自己管理并发修改。例如 `java.util.concurrent.ConcurrentHashMap` 的键集合是并发源，由它创建的 Spliterator 报告 `CONCURRENT`。
3. 可变源提供延迟绑定且 fail-fast 的 Spliterator。延迟绑定缩小了干扰影响计算的时间窗口；fail-fast 在遍历开始后尽最大努力检测结构性干扰并抛出 `ConcurrentModificationException`。`ArrayList` 以及 JDK 中许多其他非并发 `Collection` 类都提供这种 Spliterator。
4. 可变源提供非延迟绑定但 fail-fast 的 Spliterator。潜在干扰的时间窗口更大，抛出 `ConcurrentModificationException` 的可能性随之升高。
5. 可变源提供延迟绑定但不 fail-fast 的 Spliterator。遍历开始后不会检测干扰，源可能表现出任意、不确定的行为。
6. 可变源提供非延迟绑定且不 fail-fast 的 Spliterator。构造之后就可能发生未被检测的干扰，出现任意、不确定行为的风险最高。

### 自定义实现思路

官方示例 `TaggedArray` 维护一个数组：偶数下标存放实际数据，奇数下标存放无关的标签，Spliterator 忽略标签。在它的 `TaggedArraySpliterator` 里，`forEachRemaining` 与 `tryAdvance` 每次把游标前进 2；`trySplit` 取区间中点并强制为偶数下标，把左半区间作为新 Spliterator 返回、自己从中间继续；`estimateSize` 返回区间长度除以 2；`characteristics` 返回 `ORDERED | SIZED | IMMUTABLE | SUBSIZED`。

并行计算框架使用 Spliterator 的典型模式是：不断用 `trySplit()` 切出子任务，直到 `estimateSize()` 不超过目标批量大小，再对剩余部分调用 `forEachRemaining(action)`；官方示例用 `CountedCompleter` 实现了这样的 `parEach`，其他并行任务构造方式也类似。

### 类型参数

- `<T>`：这个 Spliterator 返回的元素类型。

## 示例

**遍历、分片与剩余部分**

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#class-overview -->
```java
{
List<String> names = new ArrayList<String>(Arrays.asList("alice", "bob", "carol", "dave"));
Spliterator<String> sp = names.spliterator();
System.out.println("初始 estimateSize=" + sp.estimateSize()
        + "，hasCharacteristics(ORDERED | SIZED)="
        + sp.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED));
// => 初始 estimateSize=4，hasCharacteristics(ORDERED | SIZED)=true
Spliterator<String> prefix = sp.trySplit();
List<String> prefixItems = new ArrayList<String>();
prefix.forEachRemaining(prefixItems::add);
List<String> restItems = new ArrayList<String>();
sp.forEachRemaining(restItems::add);
System.out.println("trySplit 分出的前缀 -> " + prefixItems + "，原 Spliterator 剩余 -> " + restItems);
// => trySplit 分出的前缀 -> [alice, bob]，原 Spliterator 剩余 -> [carol, dave]
}
```
<!-- /doctest -->

**连续分片**

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#class-parallel -->
```java
{
List<Integer> numbers = new ArrayList<Integer>();
for (int i = 1; i <= 8; i++) {
    numbers.add(i);
}
Spliterator<Integer> sp = numbers.spliterator();
Spliterator<Integer> left = sp.trySplit();
Spliterator<Integer> partA = left.trySplit();
Spliterator<Integer> partC = sp.trySplit();
List<Integer> a = new ArrayList<Integer>();
partA.forEachRemaining(a::add);
List<Integer> b = new ArrayList<Integer>();
left.forEachRemaining(b::add);
List<Integer> c = new ArrayList<Integer>();
partC.forEachRemaining(c::add);
List<Integer> d = new ArrayList<Integer>();
sp.forEachRemaining(d::add);
System.out.println("连续 trySplit 切成四段 -> " + a + "、" + b + "、" + c + "、" + d);
// => 连续 trySplit 切成四段 -> [1, 2]、[3, 4]、[5, 6]、[7, 8]
}
```
<!-- /doctest -->

{{Members java.util.Spliterator}}

## 版本兼容性

{{Compat java.util.Spliterator}}

{{MemberCompat java.util.Spliterator}}

## 参见

- [`Spliterators`](../Spliterators/index.md)：创建各种 Spliterator 的静态工厂与工具方法
- [`Collection`](../Collection/index.md)：`spliterator()` 方法返回本接口的实现
- [`Iterator`](../Iterator/index.md)：更早的遍历协议，`Spliterators` 提供两者互转
- [`Stream`](../stream/Stream/index.md)：流的顺序与并行遍历都建立在 Spliterator 之上
- [`java.util`](../index.md)：本包全部类型
