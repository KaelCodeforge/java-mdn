---
title: remove()
compat: java.util.AbstractList#remove
---

# remove()

```java
public E remove(int index)
```

## 描述

`remove(int)` 移除列表中指定位置的元素并返回被移除的元素，后续元素整体前移（索引减 1）。`AbstractList` 的默认实现**总是抛出 `UnsupportedOperationException`**；想支持删除的子类必须重写它。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要移除元素的下标，合法范围是 <code>0</code> 到 <code>size() - 1</code>。</dd>
</dl>

## 返回值

返回 `E`：被移除的元素引用本身。默认实现不返回任何值，直接抛 `UnsupportedOperationException`；重写实现必须返回被删掉的那个元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表不支持删除操作（默认实现总是如此） | `UnsupportedOperationException` |
| `index < 0` 或 `index >= size()` | `IndexOutOfBoundsException` |

## 示例

**重写后可正确删除**

`ArrayBacked` 重写了 `remove(int)`：在范围内返回被删元素，越界由底层列表抛出 `IndexOutOfBoundsException`；只读子类沿用默认实现，调用即抛 `UnsupportedOperationException`：

<!-- doctest java/util/AbstractList/AbstractListJob060.java#remove-basic -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
String removed = list.remove(1);
System.out.println("remove(1) 返回: " + removed + "，剩余: " + list);
// => remove(1) 返回: 乙，剩余: [甲, 丙]
try {
    list.remove(5);
} catch (IndexOutOfBoundsException e) {
    System.out.println("remove(5) 抛: " + e.getClass().getSimpleName());
// => remove(5) 抛: IndexOutOfBoundsException
}
ReadOnlyList<String> readOnly = new ReadOnlyList<String>(Arrays.asList("甲", "乙"));
try {
    readOnly.remove(0);
} catch (UnsupportedOperationException e) {
    System.out.println("只读列表 remove 抛: " + e.getClass().getSimpleName());
// => 只读列表 remove 抛: UnsupportedOperationException
}
System.out.println("只读列表内容不变: " + readOnly);
// => 只读列表内容不变: [甲, 乙]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#remove}}

## 参见

- {{Jref java.util.AbstractList#add}}: 在指定位置插入元素
- {{Jref java.util.AbstractList#removeRange}}: 批量删除一个范围的默认实现
- {{Jref java.util.AbstractList#iterator}}: 默认迭代器的 `remove()` 会调用本方法
- [`AbstractList`](../index.md): 这个类型的全部成员
