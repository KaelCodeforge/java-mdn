---
title: sort()
compat: java.util.List#sort
---

# sort()

`List` 的 **`sort(Comparator<? super E>)`** 按指定比较器给出的顺序就地排序当前列表；传入 `null` 表示按元素的自然顺序排序。

```java
public void sort(java.util.Comparator<? super E> comparator)
```

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>用于比较列表元素的 <code>Comparator</code>；传 <code>null</code> 表示使用元素的自然顺序（要求元素实现了 <code>Comparable</code>）。</dd>
</dl>

## 返回值

没有返回值。

## 说明

排序前必须满足：

- **所有元素用指定比较器两两可比**：对列表中任意两个元素 `e1`、`e2`，`c.compare(e1, e2)` 不能抛 `ClassCastException`；
- 比较器为 `null` 时，所有元素必须实现 `Comparable`，按自然顺序比较；
- 列表本身必须**可修改**，但不要求能扩容（长度不变）。

默认实现的流程是：先用 `toArray()` 取出全部元素，用 `Arrays.sort` 排序，再通过列表迭代器的 `set` 把排好序的元素逐个写回原位。这样避免了“原地对链表排序”会出现的 O(n² log n) 性能问题。排序算法是**稳定的**归并排序（TimSort 风格）：相等的元素保持它们在原列表中的先后顺序。传入 `null` 比较器与传入 `Comparator.naturalOrder()` 效果相同。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表中包含用指定比较器无法互相比较的元素 | `ClassCastException` |
| 列表的列表迭代器不支持 `set` 操作（例如不可修改的列表） | `UnsupportedOperationException` |
| 比较器被发现违反了 `Comparator` 的契约（可选） | `IllegalArgumentException` |

## 示例

**自然顺序、长度比较器与降序**

<!-- doctest java/util/List/ListMembersJob048.java#sort-basic -->
```java
List<String> words = new ArrayList<String>(Arrays.asList("banana", "apple", "cherry"));
words.sort(null);
System.out.println("sort(null) 按自然顺序 -> " + words);
// => sort(null) 按自然顺序 -> [apple, banana, cherry]
List<String> byLength = new ArrayList<String>(Arrays.asList("bbb", "a", "cc"));
byLength.sort((x, y) -> x.length() - y.length());
System.out.println("按长度升序 -> " + byLength);
// => 按长度升序 -> [a, cc, bbb]
List<Integer> desc = new ArrayList<Integer>(Arrays.asList(3, 1, 2));
desc.sort(Collections.reverseOrder());
System.out.println("reverseOrder(降序) -> " + desc);
// => reverseOrder(降序) -> [3, 2, 1]
```
<!-- /doctest -->

**稳定性：等长元素保持原有相对顺序**

<!-- doctest java/util/List/ListMembersJob048.java#sort-stable -->
```java
List<String> stable = new ArrayList<String>(Arrays.asList("bb", "aa", "c", "dd"));
stable.sort((x, y) -> x.length() - y.length());
System.out.println("按长度排序（等长保持原相对顺序） -> " + stable);
// => 按长度排序（等长保持原相对顺序） -> [c, bb, aa, dd]
```
<!-- /doctest -->

**不可比较的元素与不可修改的列表**

<!-- doctest java/util/List/ListMembersJob048.java#sort-exceptions -->
```java
List<Object> mixed = new ArrayList<Object>(Arrays.asList("a", Integer.valueOf(1)));
try {
    mixed.sort(null);
} catch (ClassCastException ex) {
    System.out.println("不可互相比较的元素 sort(null) -> " + ex.getClass().getSimpleName());
// => 不可互相比较的元素 sort(null) -> ClassCastException
}
List<String> readOnlySort = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("b", "a")));
try {
    readOnlySort.sort(null);
} catch (UnsupportedOperationException ex) {
    System.out.println("不可变列表 sort(null) -> " + ex.getClass().getSimpleName());
// => 不可变列表 sort(null) -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#sort}}

## 参见

- {{Jref java.util.List#replaceAll}} —— 对每个元素做转换并写回
- [`java.util.Comparator`](../Comparator/index.md) —— 比较器接口，`reverseOrder()` 等工具方法在它里面
- [`java.util.Collections`](../Collections/index.md) —— 早期的排序工具，现在通常直接用 `list.sort`
- [`List`](../index.md) —— 这个类型的全部成员
