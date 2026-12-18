---
title: subList()
compat: java.util.AbstractList#subList
---

# subList()

```java
public List<E> subList(int fromIndex, int toIndex)
```

## 描述

`subList(int fromIndex, int toIndex)` 返回此列表中 `[fromIndex, toIndex)` 范围的**视图**，不复制元素。`AbstractList` 的默认实现返回一个继承自 `AbstractList` 的子类对象，它在私有字段里保存子列表在底层列表中的偏移量、子列表大小（在生命周期内可以变化），以及底层列表的期望 `modCount` 值。这个子类有两个变体，其中一个实现 `RandomAccess`：如果当前列表实现了 `RandomAccess`，返回的视图就是实现 `RandomAccess` 的那个变体。

视图各类方法的行为：

- `set(int, E)`、`get(int)`、`add(int, E)`、`remove(int)`、`addAll(int, Collection)` 和 `removeRange(int, int)` 都委托给底层列表的对应方法，先做边界检查并按偏移量调整下标；`addAll(Collection c)` 等价于 `addAll(size, c)`。
- `listIterator(int)` 返回底层列表对应迭代器的包装对象；`iterator()` 等价于 `listIterator()`；`size()` 直接返回子类保存的大小字段。
- 所有方法都先检查底层列表实际的 `modCount` 是否等于期望值，不等则抛 `ConcurrentModificationException`。所以对底层列表做结构性修改后，这个视图就失效了。

## 参数

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>子列表的起始索引（包含），不能小于 0。</dd>
<dt><code>toIndex</code></dt>
<dd>子列表的结束索引（不包含），不能大于 <code>size()</code>。</dd>
</dl>

## 返回值

返回 `List<E>`：由同一个底层列表支撑的视图。修改视图（`set`、`add`、`remove`）会直接写回底层列表；对底层列表的结构性修改会让视图的后续操作抛出 `ConcurrentModificationException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 端点索引越界：`fromIndex < 0` 或 `toIndex > size()` | `IndexOutOfBoundsException` |
| 端点顺序颠倒：`fromIndex > toIndex` | `IllegalArgumentException` |

## 示例

**视图与底层列表联动**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#subList-view -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙", "丁", "戊"));
List<String> sub = list.subList(1, 4);
System.out.println("subList(1, 4): " + sub + "，size: " + sub.size());
// => subList(1, 4): [乙, 丙, 丁]，size: 3
sub.set(0, "乙改");
System.out.println("sub.set(0, \"乙改\") 后底层列表: " + list);
// => sub.set(0, "乙改") 后底层列表: [甲, 乙改, 丙, 丁, 戊]
sub.remove(2);
System.out.println("sub.remove(2) 后 sub: " + sub + "，底层列表: " + list);
// => sub.remove(2) 后 sub: [乙改, 丙]，底层列表: [甲, 乙改, 丙, 戊]
sub.add("新");
System.out.println("sub.add(\"新\") 后 sub: " + sub + "，底层列表: " + list);
// => sub.add("新") 后 sub: [乙改, 丙, 新]，底层列表: [甲, 乙改, 丙, 新, 戊]
```
<!-- /doctest -->

**底层列表支持 RandomAccess 时返回对应变体**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#subList-random-access -->
```java
RandomAccessList<String> list = new RandomAccessList<String>(Arrays.asList("甲", "乙", "丙"));
List<String> sub = list.subList(0, 2);
System.out.println("sub 的类名: " + sub.getClass().getSimpleName());
// => sub 的类名: RandomAccessSubList
System.out.println("sub 实现 RandomAccess: " + (sub instanceof RandomAccess));
// => sub 实现 RandomAccess: true
System.out.println("sub 是 AbstractList 子类: " + (sub instanceof AbstractList));
// => sub 是 AbstractList 子类: true
```
<!-- /doctest -->

**底层列表结构性修改导致视图失效**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#subList-cme -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙", "丁"));
List<String> sub = list.subList(1, 3);
list.add("戊");
try {
    sub.get(0);
} catch (ConcurrentModificationException e) {
    System.out.println("底层列表结构性修改后 sub.get 抛: " + e.getClass().getSimpleName());
// => 底层列表结构性修改后 sub.get 抛: ConcurrentModificationException
}
try {
    sub.size();
} catch (ConcurrentModificationException e) {
    System.out.println("底层列表结构性修改后 sub.size 抛: " + e.getClass().getSimpleName());
// => 底层列表结构性修改后 sub.size 抛: ConcurrentModificationException
}
```
<!-- /doctest -->

**端点错误**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#subList-errors -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
try {
    list.subList(-1, 2);
} catch (IndexOutOfBoundsException e) {
    System.out.println("fromIndex < 0 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => fromIndex < 0 抛: IndexOutOfBoundsException，消息: fromIndex = -1
}
try {
    list.subList(0, 4);
} catch (IndexOutOfBoundsException e) {
    System.out.println("toIndex > size() 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => toIndex > size() 抛: IndexOutOfBoundsException，消息: toIndex = 4
}
try {
    list.subList(2, 1);
} catch (IllegalArgumentException e) {
    System.out.println("fromIndex > toIndex 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => fromIndex > toIndex 抛: IllegalArgumentException，消息: fromIndex(2) > toIndex(1)
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#subList}}

## 参见

- {{Jref java.util.AbstractList#clear}}: 底层列表清空时子列表的 `clear` 依赖 `removeRange`
- {{Jref java.util.AbstractList#removeRange}}: 子列表视图也通过它删除范围
- {{Jref java.util.AbstractList#listIterator}}: 视图的 `listIterator` 是底层迭代器的包装
- [`AbstractList`](../index.md): 这个类型的全部成员
- [`RandomAccess`](../../RandomAccess/): 决定返回哪个视图变体的标记接口
