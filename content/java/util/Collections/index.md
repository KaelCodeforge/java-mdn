---
title: Collections
compat: java.util.Collections
---

# Collections

**`Collections`** 是操作集合的静态工具箱：排序、查找、复制等「多态算法」，返回由原集合支撑的视图「包装器」，以及一些零散的辅助方法全在这里。它只有静态方法，不能被实例化。

## 描述

这个类**只由操作或返回集合的静态方法组成**。按用途可以分成几大类：

| 用途 | 代表成员 |
|---|---|
| 排序、二分查找等算法 | {{Jref java.util.Collections#sort-List}}、{{Jref java.util.Collections#binarySearch-Comparable-T}}、{{Jref java.util.Collections#reverse}}、{{Jref java.util.Collections#shuffle-List}}、{{Jref java.util.Collections#rotate}}、{{Jref java.util.Collections#swap}} |
| 批量添加、复制、判交 | {{Jref java.util.Collections#addAll}}、{{Jref java.util.Collections#copy}}、{{Jref java.util.Collections#disjoint}} |
| 不可变空集合 | {{Jref java.util.Collections#emptyList}}、{{Jref java.util.Collections#emptySet}}、{{Jref java.util.Collections#emptyMap}}，以及 `EMPTY_LIST`、`EMPTY_SET`、`EMPTY_MAP` |
| 空迭代器与空枚举 | {{Jref java.util.Collections#emptyIterator}}、{{Jref java.util.Collections#emptyListIterator}}、{{Jref java.util.Collections#emptyEnumeration}} |
| 动态类型安全视图 | {{Jref java.util.Collections#checkedCollection}}、{{Jref java.util.Collections#checkedList}}、{{Jref java.util.Collections#checkedMap}}、{{Jref java.util.Collections#checkedSet}} 等 |
| 只读视图 | {{Jref java.util.Collections#unmodifiableList}}、`unmodifiableMap` 等 |
| 同步包装 | {{Jref java.util.Collections#synchronizedList}}、`synchronizedMap` 等 |
| 单元素与固定数量集合 | {{Jref java.util.Collections#singleton}}、{{Jref java.util.Collections#singletonList}}、{{Jref java.util.Collections#nCopies}} |

**空值约定**：这个类的所有方法，只要传给它们的集合或类对象参数是 `null`，都会抛 `NullPointerException`。

**实现说明不是规范**：类文档里对算法附带的简短实现描述（例如「某方法线性时间」「二分查找对随机访问列表更快」）应当视为实现说明，而不是规范的一部分。实现者可以在遵守规范的前提下换成其他算法；比如 `sort` 不一定要用归并排序，但**必须稳定**。

**破坏性算法与不可变集合**：会修改所操作集合的「破坏性」算法（如 `sort`、`reverse`、`shuffle`），如果集合不支持相应的修改原语（如 `set`），规范要求抛 `UnsupportedOperationException`。但当某次调用实际上不会改变集合时（例如对已经排好序的不可变列表调用 `sort`），实现可以抛、也可以不抛这个异常，所以不要依赖它会抛。

本类是 Java Collections Framework 的一员。

```java
public class Collections
```

### 常见用法

- 给集合一次性补几个元素：{{Jref java.util.Collections#addAll}} 比 `addAll(Arrays.asList(...))` 更快也更短。
- 需要空集合常量又想要泛型安全：用 {{Jref java.util.Collections#emptyList}}，而不是原始类型的 `EMPTY_LIST`。
- 需要「栈式」队列接口：{{Jref java.util.Collections#asLifoQueue}} 把 `Deque` 包装成后进先出的 `Queue` 视图。
- 第三方代码可能往你的集合里塞错类型：用 {{Jref java.util.Collections#checkedCollection}} 包一层，插入时立刻暴露。

{{Members java.util.Collections}}

## 示例

<!-- doctest java/util/Collections/CollectionsMembers011.java#class-overview -->
```java
List<Integer> scores = new ArrayList<Integer>(Arrays.asList(50, 70, 90));
Collections.addAll(scores, 60, 80);
Collections.sort(scores);
System.out.println("排序后 -> " + scores);
// => 排序后 -> [50, 60, 70, 80, 90]
System.out.println("90 的下标 -> " + Collections.binarySearch(scores, 90));
// => 90 的下标 -> 4
Queue<String> lifo = Collections.asLifoQueue(new ArrayDeque<String>());
lifo.add("先入");
lifo.add("后入");
System.out.println("LIFO 出队 -> " + lifo.poll());
// => LIFO 出队 -> 后入
System.out.println("emptyList -> " + Collections.emptyList());
// => emptyList -> []
System.out.println("两集合不相交 -> " + Collections.disjoint(scores, Arrays.asList(1, 2)));
// => 两集合不相交 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections}}

{{MemberCompat java.util.Collections}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`Collection`](../Collection/index.md) 与 [`Map`](../Map/index.md)：`Collections` 所操作的集合接口
- [`Arrays`](../Arrays/index.md)：数组侧的同类工具类
