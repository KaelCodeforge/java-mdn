---
title: sort()
compat: java.util.Collections#sort
---

# sort()

```java
public static void sort(java.util.List<T> list)
public static void sort(java.util.List<T> list, java.util.Comparator<? super T> comparator)
```

## 描述

`Collections.sort` 把指定的列表**就地**按顺序排好：单参数重载按元素的自然顺序（`Comparable`）升序排列，双参数重载按传入的 `Comparator` 排序，比较器传 `null` 时退回自然顺序。

列表里的所有元素都必须实现 `Comparable`（自然序重载）或能交给比较器比较，并且彼此**可互相比较**：任意两个元素 `e1`、`e2` 做比较时不能抛 `ClassCastException`。

排序是**稳定**的：相等的元素在排序后不会改变相对顺序。这对“先按 A 排、再按 B 排”这种多关键字排序很关键，第二次排序不会打乱第一次排好的并列项。

指定的列表必须是**可修改的**，但不要求可扩容。方法内部委托给 `List.sort(Comparator)` 完成排序，排序结果直接写回原列表。

## 参数

<dl class="api-list">
<dt><code>list</code></dt>
<dd>要排序的列表，直接就地修改。元素必须彼此可比较。</dd>
<dt><code>comparator</code></dt>
<dd>决定列表顺序的比较器。传 <code>null</code> 表示使用元素的<i>自然顺序</i>（与单参数重载相同）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表中的元素彼此不可比较，例如同时混入了字符串和整数（自然序重载），或无法用指定比较器比较（比较器重载） | `ClassCastException` |
| 列表的 list-iterator 不支持 `set` 操作（例如不可修改的列表） | `UnsupportedOperationException` |
| 实现检测到元素的自然顺序违反了 `Comparable` 的约定；比较器重载则是比较器违反了 `Comparator` 的约定。这是可选行为 | `IllegalArgumentException` |

## 示例

**自然序与稳定排序**

<!-- doctest java/util/Collections/CollectionsJob013.java#sort-natural -->
```java
List<String> words = new ArrayList<>(Arrays.asList("banana", "apple", "cherry", "date"));
Collections.sort(words);
System.out.println("自然序升序 = " + words);
// => 自然序升序 = [apple, banana, cherry, date]
List<String> stable = new ArrayList<>(Arrays.asList("b2", "a1", "b1", "a2"));
Collections.sort(stable, new Comparator<String>() {
    public int compare(String left, String right) {
        return left.charAt(0) - right.charAt(0);
    }
});
System.out.println("只比较首字母，稳定排序 = " + stable);
// => 只比较首字母，稳定排序 = [a1, a2, b2, b1]
Collections.sort(stable, null);
System.out.println("comparator 传 null 按自然序 = " + stable);
// => comparator 传 null 按自然序 = [a1, a2, b1, b2]
```
<!-- /doctest -->

**不可比较的元素与不可修改的列表**

<!-- doctest java/util/Collections/CollectionsJob013.java#sort-exception -->
```java
List raw = new ArrayList();
raw.add("s");
raw.add(1);
try {
    Collections.sort(raw);
} catch (ClassCastException e) {
    System.out.println("混入不可互相比较的类型 -> " + e.getClass().getSimpleName());
// => 混入不可互相比较的类型 -> ClassCastException
}
List<String> fixedList = Collections.unmodifiableList(new ArrayList<>(Arrays.asList("b", "a")));
try {
    Collections.sort(fixedList);
} catch (UnsupportedOperationException e) {
    System.out.println("不可修改的列表 -> " + e.getClass().getSimpleName());
// => 不可修改的列表 -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#sort-List, java.util.Collections#sort-List-Comparator}}

## 参见

- {{Jref java.util.Collections#swap}}：交换两个位置的元素
- {{Jref java.util.Collections#reverse}}：把列表倒序
- {{Jref java.util.Collections#shuffle}}：随机打乱顺序
- [`Collections`](../index.md)：这个类型的全部成员
