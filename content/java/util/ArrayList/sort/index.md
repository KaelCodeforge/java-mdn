---
title: sort()
compat: java.util.ArrayList#sort
---

# sort()

`ArrayList` 的 **`sort`** 用给定比较器**就地**排序，返回 `void`——排的是这个列表本身。

```java
public void sort(java.util.Comparator<? super E> comparator)
```

等价于 `Collections.sort(list, comparator)`，但现在推荐写 `list.sort(comparator)`：一眼看出动的是哪个列表。传 `null` 表示按元素的自然顺序（元素得实现 `Comparable`），和 `Collections.sort(list)` 一个效果。

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>比较器，返回负数表示「第一个排前面」。传 <code>null</code> 就用元素的自然顺序。比较器得讲规矩：自己和自己比要给 0，元素甲排在乙前、乙排在丙前时，甲也必须排在丙前。不满足时排序结果不可预测，甚至抛 <code>IllegalArgumentException</code>。</dd>
</dl>

## 返回值

没有返回值，列表自身被排好序。想保留原顺序就先复制：`new ArrayList<>(list).sort(comparator)`。

排序是**稳定**的（底层是归并排序的变体）：两元素比较相等时保持原来的相对顺序。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 元素没有实现 `Comparable` 且 `comparator` 为 `null` | `ClassCastException` |
| 比较器不守规矩 | `IllegalArgumentException`（可能） |
| 排序过程中列表被外部改动 | `ConcurrentModificationException` |

## 示例

**按长度排、按自然顺序排**

<!-- doctest java/util/ArrayList/Iterate.java#sort -->
```java
ArrayList<String> names = new ArrayList<String>(Arrays.asList("ccc", "a", "bb"));
names.sort(Comparator.comparingInt(String::length));
System.out.println("按长度排: " + names);
// => 按长度排: [a, bb, ccc]
ArrayList<Integer> natural = new ArrayList<Integer>(Arrays.asList(3, 1, 2));
natural.sort(null);
System.out.println("传 null = 自然顺序: " + natural);
// => 传 null = 自然顺序: [1, 2, 3]
```
<!-- /doctest -->

`Comparator.comparingInt(String::length)` 读作"按 `length()` 的结果比"；`sort(null)` 用 `String` 自己的自然顺序。

**常用比较器写法**

```java
list.sort(Comparator.comparing(Employee::getName));                    // 按字段
list.sort(Comparator.comparing(Employee::getName).reversed());         // 倒序
list.sort(Comparator.comparing(Employee::getAge)
                     .thenComparing(Employee::getName));               // 多关键字
```

## 版本兼容性

{{Compat java.util.ArrayList#sort}}

## 参见

- {{Jref java.util.Arrays#sort}} —— 数组版的排序
- {{Jref java.util.ArrayList#clone}} —— 想在副本上排序时先复制
- {{Jref java.util.ArrayList#replaceAll}} —— 不改变顺序，只换内容
