---
title: add()
compat: java.util.Vector#add
---

# add()

```java
public boolean add(E element)
public void add(int index, E element)
```

## 描述

`Vector.add` 有两个重载：`add(E)` 把元素追加到末尾，`add(int, E)` 把元素插入指定下标，原来的元素及其后的元素整体右移一位。

`add(E)` 的约定来自 `Collection.add`：本类允许重复元素、也允许 `null`，所以追加成功总是返回 `true`。`add(int, E)` 等价于老式的 `insertElementAt`，下标等于 `size()` 时就等同于追加到末尾。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要追加到末尾或插入表中的元素。</dd>
<dt><code>index</code></dt>
<dd>插入位置的下标，合法范围是 <code>0</code> 到 <code>size()</code>（含两端）。</dd>
</dl>

## 返回值

`add(E)` 返回 `boolean`，成功追加时总是返回 `true`；`add(int, E)` 没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index > size()`（只针对 `add(int, E)`） | `ArrayIndexOutOfBoundsException` |

## 示例

**追加到末尾**

<!-- doctest java/util/Vector/VectorJob017.java#add-append -->
```java
Vector<String> list = new Vector<String>();
System.out.println("add(结尾) 返回: " + list.add("甲"));
// => add(结尾) 返回: true
list.add("乙");
System.out.println("内容: " + list);
// => 内容: [甲, 乙]
```
<!-- /doctest -->

**按索引插入**

<!-- doctest java/util/Vector/VectorJob017.java#add-at -->
```java
Vector<String> at = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
at.add(1, "插队");
System.out.println("插到下标 1: " + at);
// => 插到下标 1: [甲, 插队, 乙, 丙]
at.add(at.size(), "末尾");
System.out.println("插到 size 位置: " + at);
// => 插到 size 位置: [甲, 插队, 乙, 丙, 末尾]
try {
    at.add(99, "越界");
} catch (IndexOutOfBoundsException e) {
    System.out.println("index > size: " + e.getClass().getSimpleName());
// => index > size: ArrayIndexOutOfBoundsException
}
try {
    at.add(-1, "负数");
} catch (IndexOutOfBoundsException e) {
    System.out.println("index < 0: " + e.getClass().getSimpleName());
// => index < 0: ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#add-T, java.util.Vector#add-int-T}}

## 参见

- {{Jref java.util.Vector#addAll-Collection}} —— 一次追加或插入整个集合
- {{Jref java.util.Vector#addElement}} —— 老式追加方法，只收一个参数、没有返回值
- {{Jref java.util.Vector#insertElementAt}} —— 老式按索引插入方法，参数顺序与 `add(int, E)` 相反
- [`Vector`](../index.md) —— 这个类型的全部成员
