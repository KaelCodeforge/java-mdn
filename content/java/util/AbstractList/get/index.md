---
title: get()
compat: java.util.AbstractList#get
---

# get()

```java
public abstract E get(int index)
```

## 描述

`get(int index)` 返回列表中指定位置的元素，下标从 0 开始。`AbstractList` 把它声明为抽象方法，它与 {{Jref java.util.AbstractCollection#size}} 是子类必须实现的两个方法；`AbstractList` 提供的 `iterator`、`listIterator`、`indexOf`、`lastIndexOf`、`equals`、`hashCode` 等默认实现都建立在 `get` 之上。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要返回元素的下标，合法范围是 <code>0</code> 到 <code>size() - 1</code>。</dd>
</dl>

## 返回值

返回 `E`：该下标处的元素引用本身（不是副本）。`index < 0` 或 `index >= size()` 时抛 `IndexOutOfBoundsException`，越界检查的具体实现由子类负责。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= size()` | `IndexOutOfBoundsException` |

## 示例

`ArrayBacked` 重写了 `get`，按约定对越界下标抛出 `IndexOutOfBoundsException`：

<!-- doctest java/util/AbstractList/AbstractListJob060.java#get-basic -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
System.out.println("get(0): " + list.get(0));
// => get(0): 甲
System.out.println("get(2): " + list.get(2));
// => get(2): 丙
System.out.println("用 for 循环按 get 遍历: " + list.get(0) + list.get(1) + list.get(2));
// => 用 for 循环按 get 遍历: 甲乙丙
try {
    list.get(3);
} catch (IndexOutOfBoundsException e) {
    System.out.println("get(size()) 抛: " + e.getClass().getSimpleName());
// => get(size()) 抛: IndexOutOfBoundsException
}
try {
    list.get(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("get(-1) 抛: " + e.getClass().getSimpleName());
// => get(-1) 抛: IndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#get}}

## 参见

- {{Jref java.util.AbstractCollection#size}}: 另一个必须实现的抽象方法
- {{Jref java.util.AbstractList#set}}: 替换指定位置的元素
- {{Jref java.util.AbstractList#iterator}}: 建立在 `get` 之上的默认迭代器
- [`AbstractList`](../index.md): 这个类型的全部成员
