---
title: spliterator()
compat: java.util.ArrayList#spliterator
---

# spliterator()

```java
public Spliterator<E> spliterator()
```

## 描述

`ArrayList` 的 **`spliterator`** 返回一个可分片的遍历器，Stream 的并行能力全靠它：`trySplit()` 把一段元素切成两半，交给两个线程各跑各的。

`Iterator` 只能顺序取、不能切；`Spliterator` 既能顺序取（`tryAdvance`）也能切成子片（`trySplit`）。所以 `list.parallelStream()` 背后调用它就是这里。

返回的 `Spliterator` 常用方法：

| 方法 | 作用 |
|---|---|
| `trySplit()` | 切走前一半返回（本片留下后一半）；切不动时返回 `null` |
| `estimateSize()` | 还剩多少个元素的估计值（对 `ArrayList` 是精确值） |
| `tryAdvance(action)` | 取一个元素喂给 action，返回是否取到了 |
| `forEachRemaining(action)` | 剩下的全喂给 action |

## 返回值

返回 `Spliterator<E>`。`ArrayList` 返回的 `Spliterator` 带 `SIZED` 与 `ORDERED` 特性：元素个数已知、遍历顺序就是列表顺序。

## 示例

**切一半**

<!-- doctest java/util/ArrayList/Iterate.java#spliterator -->
```java
ArrayList<Integer> nums = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4));
Spliterator<Integer> sp = nums.spliterator();
System.out.println("estimatedSize: " + sp.estimateSize());
// => estimatedSize: 4
Spliterator<Integer> half = sp.trySplit();
System.out.println("切一半后本片大小: " + sp.estimateSize() + "，另一半: " + half.estimateSize());
// => 切一半后本片大小: 2，另一半: 2
System.out.println("用流传给并行流也能用: " + nums.stream().mapToInt(Integer::intValue).sum());
// => 用流传给并行流也能用: 10
```
<!-- /doctest -->

4 个元素切一次，本片剩 2 个、切出去的 `half` 也是 2 个。并用 `stream()` 验证求和仍是 10——切分不丢元素。

**真正并行的写法**

```java
int total = list.parallelStream().mapToInt(Integer::intValue).sum();
```

日常几乎不用手工调 `spliterator()`，除非你要自己写并行算法或者一个自定义集合类。

## 版本兼容性

{{Compat java.util.ArrayList#spliterator}}

## 参见

- {{Jref java.util.ArrayList#iterator}} —— 只要顺序遍历用它
- {{Jref java.util.ArrayList#forEach}} —— 顺序消费的最短写法
- {{Jref java.util.Arrays#spliterator}} —— 数组版的同一件事
