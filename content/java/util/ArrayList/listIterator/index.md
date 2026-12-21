---
title: listIterator()
compat: java.util.ArrayList#listIterator
---

# listIterator()

```java
public ListIterator<E> listIterator()
public ListIterator<E> listIterator(int index)
```

## 描述

`ArrayList` 的 **`listIterator`** 返回一个功能更强的迭代器：能**往回走**，能读当前位置，还能就地 `set` 和 `add`。

无参版本从下标 0 开始；带 `int` 的版本从指定位置开始，这样「从后往前」只需要 `listIterator(size())` 再一路 `hasPrevious()`。

返回的迭代器比普通迭代器多四个方法：

| 方法 | 作用 |
|---|---|
| `hasPrevious()` / `previous()` | 往前看、往前取 |
| `nextIndex()` / `previousIndex()` | 游标两侧的下标 |
| `set(e)` | 替换「刚才取出的那个」元素，不改变长度 |
| `add(e)` | 在游标位置插一个元素，长度 +1 |

`set` 和 `add` 都只能在上一次 `next()` / `previous()` 之后调用，否则抛 `IllegalStateException`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>游标初始位置，取值 <code>0..size()</code>。第一次 <code>next()</code> 返回下标 <code>index</code> 的元素，第一次 <code>previous()</code> 返回下标 <code>index - 1</code> 的元素。</dd>
</dl>

## 返回值

返回 `ListIterator<E>`。无参重载从下标 0 开始；带参重载从 `index` 位置开始（此时第一次 `next()` 返回下标 `index` 的元素，第一次 `previous()` 返回下标 `index - 1` 的元素）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index > size()` | `IndexOutOfBoundsException` |
| `set` / `add` 前没有先取元素 | `IllegalStateException` |
| 列表被外部改动后继续用这个迭代器 | `ConcurrentModificationException` |

## 示例

**从尾部往前遍历**

<!-- doctest java/util/ArrayList/Iterate.java#list-iterator -->
```java
ArrayList<String> back = new ArrayList<String>(Arrays.asList("甲", "乙", "丙"));
ListIterator<String> cursor = back.listIterator(back.size());
StringBuilder backwards = new StringBuilder();
while (cursor.hasPrevious()) {
    backwards.append(cursor.previous());
}
System.out.println("从尾部往前取: " + backwards);
// => 从尾部往前取: 丙乙甲
```
<!-- /doctest -->

`listIterator(list.size())` 把游标放在末尾，所以 `hasPrevious()` 立刻可用，取到的是 `丙`、`乙`、`甲`。

**从中间开始，顺便就地改**

<!-- doctest java/util/ArrayList/Iterate.java#list-iterator-from -->
```java
ArrayList<String> editable = new ArrayList<String>(Arrays.asList("甲", "乙", "丙"));
ListIterator<String> at1 = editable.listIterator(1);
System.out.println("从下标 1 开始 next(): " + at1.next());
// => 从下标 1 开始 next(): 乙
at1.set("乙（改）");
System.out.println("用 set 就地改: " + editable);
// => 用 set 就地改: [甲, 乙（改）, 丙]
at1.add("新增");
System.out.println("用 add 插到光标前: " + editable);
// => 用 add 插到光标前: [甲, 乙（改）, 新增, 丙]
```
<!-- /doctest -->

`listIterator(1)` 的第一次 `next()` 给下标 1 的 `乙`；之后的 `set` 换掉了它，`add` 则在游标位置插入了 `新增`。

## 版本兼容性

{{Compat java.util.ArrayList#listIterator, java.util.ArrayList#listIterator-int}}

## 参见

- {{Jref java.util.ArrayList#iterator}} —— 只要往前遍历就用它，够用且更简单
- {{Jref java.util.ArrayList#replaceAll}} —— 想替换所有元素时比手动 `set` 省事
- {{Jref java.util.ArrayList#toArray}} —— 倒序遍历的另一种做法：先转数组再从后往前跑
