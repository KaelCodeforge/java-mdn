---
title: set()
compat: java.util.AbstractList#set
---

# set()

```java
public E set(int index, E element)
```

## 描述

`set(int index, E element)` 把列表中指定位置的元素替换为指定元素（可选操作），并返回该位置原先存放的旧元素。`AbstractList` 的默认实现**总是抛出 `UnsupportedOperationException`**；需要支持替换的子类必须重写它，`ListIterator.set` 也依赖这个方法才能工作。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要替换的元素下标，合法范围是 <code>0</code> 到 <code>size() - 1</code>。</dd>
<dt><code>element</code></dt>
<dd>要保存到该位置的新元素；列表实现可能拒绝某些类型或 <code>null</code>。</dd>
</dl>

## 返回值

返回 `E`：该位置先前存放的元素。默认实现不会返回任何值，而是直接抛出 `UnsupportedOperationException`；重写实现必须返回被替换掉的旧元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表不支持 `set` 操作（默认实现总是如此） | `UnsupportedOperationException` |
| 指定元素的类型不允许加入此列表 | `ClassCastException` |
| 指定元素为 `null` 且列表不允许 `null` 元素 | `NullPointerException` |
| 元素的某个属性不允许加入此列表 | `IllegalArgumentException` |
| `index < 0` 或 `index >= size()` | `IndexOutOfBoundsException` |

后四项是 `List.set` 规范里的可选异常，取决于具体实现。

## 示例

**重写后返回旧值**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#set-basic -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
String old = list.set(1, "乙改");
System.out.println("set(1, \"乙改\") 返回旧值: " + old + "，内容: " + list);
// => set(1, "乙改") 返回旧值: 乙，内容: [甲, 乙改, 丙]
try {
    list.set(3, "越界");
} catch (IndexOutOfBoundsException e) {
    System.out.println("set(size(), ...) 抛: " + e.getClass().getSimpleName());
// => set(size(), ...) 抛: IndexOutOfBoundsException
}
ReadOnlyList<String> readOnly = new ReadOnlyList<String>(Arrays.asList("甲", "乙"));
try {
    readOnly.set(0, "改");
} catch (UnsupportedOperationException e) {
    System.out.println("只读列表 set 抛: " + e.getClass().getSimpleName());
// => 只读列表 set 抛: UnsupportedOperationException
}
System.out.println("只读列表内容不变: " + readOnly);
// => 只读列表内容不变: [甲, 乙]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#set}}

## 参见

- {{Jref java.util.AbstractList#get}}: 读取指定位置的元素
- {{Jref java.util.AbstractList#add}}: 在指定位置插入新元素
- {{Jref java.util.AbstractList#listIterator}}: 列表迭代器的 `set` 依赖本方法
- [`AbstractList`](../index.md): 这个类型的全部成员
