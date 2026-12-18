---
title: set()
compat: java.util.LinkedList#set
---

# set()

```java
public E set(int index, E element)
```

## 描述

把列表中指定位置的元素替换为给定的元素，并返回该位置上原来的元素。

`set` 只替换值，不改变列表长度，也不移动其他元素。它是 `List.set` 约定的实现：要获得「先取旧值再换新值」的效果，直接使用它的返回值即可，不需要先 `get` 再 `set`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要替换的元素的下标，有效范围是 0 到 size() - 1。</dd>
<dt><code>element</code></dt>
<dd>要存入指定位置的新元素。</dd>
</dl>

## 返回值

返回原先位于指定下标处的元素（被替换下来的旧值）。下标越界时不返回，直接抛 `IndexOutOfBoundsException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 下标越界（`index < 0` 或 `index >= size()`） | `IndexOutOfBoundsException` |

## 示例

<!-- doctest java/util/LinkedList/LinkedListJob31.java#set-basic -->
```java
LinkedList<String> list10 = new LinkedList<>(Arrays.asList("a", "b", "c"));
System.out.println("set(1, \"B\") 返回旧值 = " + list10.set(1, "B"));
// => set(1, "B") 返回旧值 = b
System.out.println("设置后 = " + list10);
// => 设置后 = [a, B, c]
System.out.println("set(0, \"A\") 返回旧值 = " + list10.set(0, "A"));
// => set(0, "A") 返回旧值 = a
System.out.println("设置后 = " + list10);
// => 设置后 = [A, B, c]
```
<!-- /doctest -->

下标越界时：

<!-- doctest java/util/LinkedList/LinkedListJob31.java#set-oob -->
```java
LinkedList<String> list11 = new LinkedList<>(Arrays.asList("a", "b"));
try {
    list11.set(2, "x");
} catch (IndexOutOfBoundsException e) {
    System.out.println("set(2, \"x\") -> " + e.getClass().getName() + ": " + e.getMessage());
// => set(2, "x") -> java.lang.IndexOutOfBoundsException: Index: 2, Size: 2
}
try {
    list11.set(-1, "x");
} catch (IndexOutOfBoundsException e) {
    System.out.println("set(-1, \"x\") -> " + e.getClass().getName() + ": " + e.getMessage());
// => set(-1, "x") -> java.lang.IndexOutOfBoundsException: Index: -1, Size: 2
}
System.out.println("列表未变 = " + list11);
// => 列表未变 = [a, b]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#set}}

## 参见

- {{Jref java.util.LinkedList#get}}：只读取指定位置的元素
- {{Jref java.util.LinkedList#add-int-T}}：在指定位置插入新元素
- {{Jref java.util.LinkedList#remove-int}}：删除指定位置的元素
- [`LinkedList`](../index.md) —— 这个类型的全部成员
