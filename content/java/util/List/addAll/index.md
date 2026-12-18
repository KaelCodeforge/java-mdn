---
title: addAll()
compat: java.util.List#addAll
---

# addAll()

`List` 的 **`addAll`** 把另一个集合的全部元素加入当前列表：无参下标版本追加到末尾，带 `index` 的版本插入到指定位置。

```java
public abstract boolean addAll(java.util.Collection<? extends E> collection)
public abstract boolean addAll(int index, java.util.Collection<? extends E> collection)
```

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要加入此列表的集合，其中的元素按该集合迭代器返回的顺序加入。</dd>
<dt><code>index</code></dt>
<dd><code>addAll(int, Collection)</code> 中要插入第一个新元素的位置，合法范围是 <code>0</code> 到 <code>size()</code>。</dd>
</dl>

## 返回值

返回 `boolean`：这次调用**改变了列表**（也就是要加入的集合非空）时返回 `true`，集合为空时返回 `false`。

无参版本把新元素依次追加到末尾；带下标的版本把当前位置（如果有）及其后的元素整体右移，新元素按集合迭代器的顺序出现在 `index` 处。两者都是可选操作。

## 说明

如果操作进行过程中指定的集合被修改（例如把自己作为参数传进来且列表非空），本操作的行为是未定义的。需要复制自身时先拷贝一份再传进去。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表不支持 `addAll` 操作 | `UnsupportedOperationException` |
| 指定集合中某个元素的类型不允许加入此列表 | `ClassCastException` |
| 指定集合为 `null`；或其中含有 `null` 而列表不允许 `null` 元素 | `NullPointerException` |
| 指定集合中某个元素的属性不允许它加入此列表 | `IllegalArgumentException` |
| 带 `index` 的版本：`index` 越界（`index < 0 || index > size()`） | `IndexOutOfBoundsException` |

## 示例

**追加与指定位置插入**

<!-- doctest java/util/List/ListMembersJob048.java#addAll-basic -->
```java
List<String> addAllList = new ArrayList<String>(Arrays.asList("a", "b"));
boolean changed = addAllList.addAll(Arrays.asList("c", "d"));
System.out.println("addAll([c, d]) 返回 -> " + changed + "，列表 -> " + addAllList);
// => addAll([c, d]) 返回 -> true，列表 -> [a, b, c, d]
boolean inserted = addAllList.addAll(1, Arrays.asList("x", "y"));
System.out.println("addAll(1, [x, y]) 返回 -> " + inserted + "，列表 -> " + addAllList);
// => addAll(1, [x, y]) 返回 -> true，列表 -> [a, x, y, b, c, d]
boolean emptyChanged = addAllList.addAll(Collections.<String>emptyList());
System.out.println("addAll(空集合) 返回 -> " + emptyChanged + "，列表 -> " + addAllList);
// => addAll(空集合) 返回 -> false，列表 -> [a, x, y, b, c, d]
```
<!-- /doctest -->

**越界与空集合**

<!-- doctest java/util/List/ListMembersJob048.java#addAll-out-of-bounds -->
```java
List<String> addAllErr = new ArrayList<String>(Arrays.asList("a", "b"));
try {
    addAllErr.addAll(3, Arrays.asList("x"));
} catch (IndexOutOfBoundsException ex) {
    System.out.println("addAll(3, [x]) -> " + ex.getClass().getSimpleName());
// => addAll(3, [x]) -> IndexOutOfBoundsException
}
try {
    addAllErr.addAll(0, null);
} catch (NullPointerException ex) {
    System.out.println("addAll(0, null) -> " + ex.getClass().getSimpleName());
// => addAll(0, null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#addAll-Collection, java.util.List#addAll-int-Collection}}

## 参见

- {{Jref java.util.List#add-T}} —— 添加单个元素
- {{Jref java.util.List#removeAll}} —— 批量删除
- [`List`](../index.md) —— 这个类型的全部成员
