---
title: add()
compat: java.util.List#add
---

# add()

```java
public abstract boolean add(E element)
public abstract void add(int index, E element)
```

## 描述

`List` 的 **`add`** 有两个重载：`add(E)` 把元素追加到列表末尾，`add(int, E)` 把元素插到指定下标处，原来该位置及之后的元素整体右移一位。

这两个重载都是可选操作。支持添加的列表也可能对可添加的元素加限制：有的列表拒绝 `null`，有的限制元素类型；具体限制由各实现类在文档里说明。

`add(int, E)` 的时间开销取决于实现：`ArrayList` 需要把插入点之后的元素往后搬，`LinkedList` 则要先走到插入位置。合法的 `index` 上限是 `size()`，允许在末尾追加；`index == size()` 不越界。

按 `Collection.add` 的约定，`add(E)` 固定返回 `true`，表示列表因这次调用发生了改变；如果某个实现拒绝添加（例如限制元素类型或不允许重复），应该抛出异常，而不是返回 `false`。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要添加（追加或插入）到列表中的元素。</dd>
<dt><code>index</code></dt>
<dd><code>add(int, E)</code> 中要插入的位置，合法范围是 <code>0</code> 到 <code>size()</code>（含两端）；传 <code>size()</code> 等同于追加到末尾。</dd>
</dl>

## 返回值

`add(E)` 返回 `boolean`，固定返回 `true`，表示列表因这次调用发生了改变。

`add(int, E)` 没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表不支持 `add` 操作（如 `Collections.unmodifiableList` 返回的列表） | `UnsupportedOperationException` |
| 指定元素的类型不允许加入此列表（可选） | `ClassCastException` |
| 指定元素为 `null` 而列表不允许 `null` 元素（可选） | `NullPointerException` |
| 元素的某些属性不允许它加入此列表（可选） | `IllegalArgumentException` |
| `add(int, E)` 的 `index` 越界（`index < 0 || index > size()`） | `IndexOutOfBoundsException` |

## 示例

**追加与按下标插入**

<!-- doctest java/util/List/ListMembersJob048.java#add-basic -->
```java
List<String> addList = new ArrayList<String>(Arrays.asList("a", "c"));
boolean appended = addList.add("d");
System.out.println("add(\"d\") 返回 -> " + appended + "，列表 -> " + addList);
// => add("d") 返回 -> true，列表 -> [a, c, d]
addList.add(1, "b");
System.out.println("add(1, \"b\") 插入后列表 -> " + addList);
// => add(1, "b") 插入后列表 -> [a, b, c, d]
addList.add(addList.size(), "e");
System.out.println("add(size(), \"e\") 相当于追加 -> " + addList);
// => add(size(), "e") 相当于追加 -> [a, b, c, d, e]
```
<!-- /doctest -->

**下标越界**

<!-- doctest java/util/List/ListMembersJob048.java#add-out-of-bounds -->
```java
List<String> addBounds = new ArrayList<String>(Arrays.asList("a", "b"));
try {
    addBounds.add(5, "x");
} catch (IndexOutOfBoundsException ex) {
    System.out.println("add(5, \"x\") -> " + ex.getClass().getSimpleName());
// => add(5, "x") -> IndexOutOfBoundsException
}
try {
    addBounds.add(-1, "x");
} catch (IndexOutOfBoundsException ex) {
    System.out.println("add(-1, \"x\") -> " + ex.getClass().getSimpleName());
// => add(-1, "x") -> IndexOutOfBoundsException
}
```
<!-- /doctest -->

**不可修改的列表不支持 add**

<!-- doctest java/util/List/ListMembersJob048.java#add-unsupported -->
```java
List<String> readOnlyAdd = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a")));
try {
    readOnlyAdd.add("b");
} catch (UnsupportedOperationException ex) {
    System.out.println("不可变列表 add(\"b\") -> " + ex.getClass().getSimpleName());
// => 不可变列表 add("b") -> UnsupportedOperationException
}
try {
    readOnlyAdd.add(0, "b");
} catch (UnsupportedOperationException ex) {
    System.out.println("不可变列表 add(0, \"b\") -> " + ex.getClass().getSimpleName());
// => 不可变列表 add(0, "b") -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#add-T, java.util.List#add-int-T}}

## 参见

- {{Jref java.util.List#addAll-Collection}} —— 一次追加另一个集合的全部元素
- {{Jref java.util.List#set}} —— 替换指定位置的元素，不改变长度
- {{Jref java.util.List#remove-int}} —— 删除指定位置的元素
- [`List`](../index.md) —— 这个类型的全部成员
