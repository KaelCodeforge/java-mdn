---
title: set()
compat: java.util.AbstractSequentialList#set
---

# set()

```java
public E set(int index, E element)
```

## 描述

用指定元素替换列表中指定位置的元素（可选操作）。

本实现先用 `listIterator(index)` 取得指向该位置元素的列表迭代器，再用 `ListIterator.next` 取出当前元素，然后用 `ListIterator.set` 将其替换为新元素。如果列表迭代器没有实现 `set` 操作，本实现会抛出 `UnsupportedOperationException`。

若迭代器在取旧值时抛出 `NoSuchElementException`（例如 `index == size()`），本实现捕获它并改抛 `IndexOutOfBoundsException`，消息为 `Index: ` 加下标；若 `listIterator(index)` 自己发现越界，则直接抛出它的 `IndexOutOfBoundsException`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要替换元素的下标，从 0 开始，合法范围是 <code>0</code> 到 <code>size() - 1</code>。</dd>
<dt><code>element</code></dt>
<dd>要存放到该位置的元素。列表实现可以限制元素类型或取值，也可以拒绝 <code>null</code>。</dd>
</dl>

## 返回值

返回原先位于该位置的元素（类型 `E`），也就是被替换掉的旧元素引用；新元素 `element` 不会返回。列表长度不变。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表迭代器不支持 `set` 操作（默认实现调用的是 `ListIterator.set`） | `UnsupportedOperationException` |
| 指定元素的类型不允许加入此列表 | `ClassCastException` |
| 指定元素为 `null` 且此列表不允许 `null` 元素 | `NullPointerException` |
| 元素的某个属性不允许加入此列表 | `IllegalArgumentException` |
| `index < 0` 或 `index >= size()` | `IndexOutOfBoundsException` |

中间三项来自 `List.set(int, E)` 的规范，属于可选异常，是否抛出取决于子类迭代器的实现。

## 示例

**替换并返回旧值、越界与只读列表**

<!-- doctest java/util/AbstractSequentialList/AbstractSequentialListJob078.java#set-at -->
```java
SeqList<String> setList = modifiable("甲", "乙", "丙");
String old = setList.set(1, "改");
System.out.println("set(1, 改) 返回旧值: " + old + "，现在: " + setList);
// => set(1, 改) 返回旧值: 乙，现在: [甲, 改, 丙]
try {
    setList.set(3, "越界");
} catch (IndexOutOfBoundsException e) {
    System.out.println("set(3) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => set(3) 抛: IndexOutOfBoundsException，消息: Index: 3
}
SeqList<String> fixedSet = readOnly("甲", "乙");
try {
    fixedSet.set(0, "改");
} catch (UnsupportedOperationException e) {
    System.out.println("只读迭代器 set 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 只读迭代器 set 抛: UnsupportedOperationException，消息: 只读列表的迭代器不支持 set
}
System.out.println("只读列表内容不变: " + fixedSet);
// => 只读列表内容不变: [甲, 乙]
```
<!-- /doctest -->

`set(1, "改")` 返回旧值 `乙`；只读列表的迭代器在 `set` 时抛出 `UnsupportedOperationException`，内容保持 `[甲, 乙]`。

## 版本兼容性

{{Compat java.util.AbstractSequentialList#set}}

## 参见

- {{Jref java.util.AbstractSequentialList#get}} ：读取指定位置的元素
- {{Jref java.util.AbstractSequentialList#listIterator}} ：`set` 的默认实现所依赖的抽象方法
- {{Jref java.util.AbstractSequentialList#add}} ：插入元素而非替换
- [`AbstractSequentialList`](../index.md) ：这个类型的全部成员
