---
title: add()
compat: java.util.AbstractList#add
---

# add()

```java
public boolean add(E element)
public void add(int index, E element)
```

## 描述

`add` 有两个重载：`add(E)` 把元素追加到列表末尾，`AbstractList` 的默认实现是调用 `add(size(), e)` 并返回 `true`；`add(int, E)` 在指定位置插入元素，默认实现**总是抛出 `UnsupportedOperationException`**。因此：只实现 `get` 与 `size` 的列表两个重载都会抛异常；想支持添加必须重写 `add(int, E)`，重写之后 `add(E)` 也会自动可用。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要追加或插入到列表中的元素。列表实现可以限制元素类型或取值，也可以拒绝 <code>null</code>。</dd>
<dt><code>index</code></dt>
<dd>插入位置，从 0 开始，合法范围是 <code>0</code> 到 <code>size()</code>（含 <code>size()</code>，表示追加到末尾）。</dd>
</dl>

## 返回值

`add(E)` 返回 `boolean`：默认实现固定返回 `true`（按 `Collection.add` 的约定，表示列表因这次调用发生变化；重写实现也可以在不允许重复元素时返回 `false`）。`add(int, E)` 的返回类型是 `void`，没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表不支持添加操作（`add(int, E)` 的默认实现总是如此） | `UnsupportedOperationException` |
| 指定元素的类型不允许加入此列表 | `ClassCastException` |
| 指定元素为 `null` 且此列表不允许 `null` 元素 | `NullPointerException` |
| 元素的某个属性不允许加入此列表 | `IllegalArgumentException` |
| `add(int, E)` 的 `index < 0` 或 `index > size()` | `IndexOutOfBoundsException` |

后四项是 `List.add` 规范里的可选异常，是否抛出取决于子类的实现。

## 示例

**`add(E)`：默认委托给 `add(size(), e)`**

`ArrayBacked` 重写了 `add(int, E)` 并递增 `modCount`，所以 `add(E)` 能正常工作；`ReadOnlyList` 没有重写，调用即抛异常：

<!-- doctest java/util/AbstractList/AbstractListJob060.java#add-append -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
boolean changed = list.add("丙");
System.out.println("add(E) 返回: " + changed + "，内容: " + list);
// => add(E) 返回: true，内容: [甲, 乙, 丙]
System.out.println("默认 add(E) 调用了 add(size(), e)，modCount: " + list.modCountValue());
// => 默认 add(E) 调用了 add(size(), e)，modCount: 1
ReadOnlyList<String> readOnly = new ReadOnlyList<String>(new ArrayList<String>());
try {
    readOnly.add("甲");
} catch (UnsupportedOperationException e) {
    System.out.println("只读列表 add(E) 抛: " + e.getClass().getSimpleName());
// => 只读列表 add(E) 抛: UnsupportedOperationException
}
```
<!-- /doctest -->

**`add(int, E)`：指定位置插入与越界**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#add-insert -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "丙"));
list.add(1, "乙");
System.out.println("在索引 1 插入后: " + list);
// => 在索引 1 插入后: [甲, 乙, 丙]
list.add(list.size(), "丁");
System.out.println("在末尾 size() 处插入后: " + list);
// => 在末尾 size() 处插入后: [甲, 乙, 丙, 丁]
try {
    list.add(9, "越界");
} catch (IndexOutOfBoundsException e) {
    System.out.println("越界插入抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 越界插入抛: IndexOutOfBoundsException，消息: Index: 9, Size: 4
}
ReadOnlyList<String> readOnly = new ReadOnlyList<String>(new ArrayList<String>());
try {
    readOnly.add(0, "甲");
} catch (UnsupportedOperationException e) {
    System.out.println("只读列表 add(int, E) 抛: " + e.getClass().getSimpleName());
// => 只读列表 add(int, E) 抛: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#add-T, java.util.AbstractList#add-int-T}}

## 参见

- {{Jref java.util.AbstractList#addAll}}: 批量插入，默认实现逐个调用 `add(int, E)`
- {{Jref java.util.AbstractList#set}}: 替换已有位置的元素
- {{Jref java.util.AbstractList#remove}}: 删除元素
- [`AbstractList`](../index.md): 这个类型的全部成员
