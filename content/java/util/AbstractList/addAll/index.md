---
title: addAll()
compat: java.util.AbstractList#addAll
---

# addAll()

```java
public boolean addAll(int index, java.util.Collection<? extends E> collection)
```

## 描述

`addAll(int, Collection)` 把指定集合中的所有元素插入到本列表的指定位置（从 `index` 开始，保持集合的迭代顺序）。`AbstractList` 的默认实现先检查索引范围，然后遍历集合，逐个调用 `add(index++, e)` 插入；很多实现会重写它以提升效率。注意：除非重写了 `add(int, E)`，默认实现会抛 `UnsupportedOperationException`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>插入的起始位置，合法范围是 <code>0</code> 到 <code>size()</code>（含）。</dd>
<dt><code>collection</code></dt>
<dd>要插入的元素集合，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：集合非空、至少调用了一次 `add(int, E)` 时返回 `true`；集合为空时不做任何修改并返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 未重写 `add(int, E)`，默认实现逐个插入时失败 | `UnsupportedOperationException` |
| 元素类型不允许加入此列表 | `ClassCastException` |
| 元素为 `null` 且列表不允许 `null` | `NullPointerException` |
| 元素某属性不允许加入此列表 | `IllegalArgumentException` |
| `index < 0` 或 `index > size()` | `IndexOutOfBoundsException` |
| `collection` 为 `null` | `NullPointerException` |

## 示例

**在指定位置插入**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#addAll-insert -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "丁"));
boolean changed = list.addAll(1, Arrays.asList("乙", "丙"));
System.out.println("addAll 返回: " + changed + "，内容: " + list);
// => addAll 返回: true，内容: [甲, 乙, 丙, 丁]
boolean empty = list.addAll(0, Collections.<String>emptyList());
System.out.println("加入空集合返回: " + empty + "，内容不变: " + list);
// => 加入空集合返回: false，内容不变: [甲, 乙, 丙, 丁]
```
<!-- /doctest -->

**错误情况**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#addAll-errors -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
try {
    list.addAll(5, Arrays.asList("丙"));
} catch (IndexOutOfBoundsException e) {
    System.out.println("index 越界抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => index 越界抛: IndexOutOfBoundsException，消息: Index: 5, Size: 2
}
try {
    list.addAll(0, null);
} catch (NullPointerException e) {
    System.out.println("collection 为 null 抛: " + e.getClass().getSimpleName());
// => collection 为 null 抛: NullPointerException
}
ReadOnlyList<String> readOnly = new ReadOnlyList<String>(new ArrayList<String>());
try {
    readOnly.addAll(0, Arrays.asList("甲", "乙"));
} catch (UnsupportedOperationException e) {
    System.out.println("只读列表 addAll 抛: " + e.getClass().getSimpleName());
// => 只读列表 addAll 抛: UnsupportedOperationException
}
System.out.println("失败后内容不变: " + readOnly);
// => 失败后内容不变: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#addAll}}

## 参见

- {{Jref java.util.AbstractList#add-T}}: 默认实现内部逐个调用的方法
- {{Jref java.util.AbstractList#subList}}: 对子列表视图执行 `addAll` 可以只改指定范围
- [`AbstractList`](../index.md): 这个类型的全部成员
