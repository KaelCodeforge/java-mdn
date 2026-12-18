---
title: nCopies()
compat: java.util.Collections#nCopies
---

# nCopies()

```java
public static List<T> nCopies(int count, T value)
```

## 描述

`Collections.nCopies` 返回一个由指定对象重复 `n` 次组成的**不可变列表**。新分配的数据对象很小（只保存对同一个元素的一个引用），因此很适合配合 `List.addAll` 来扩充列表。返回的列表可序列化。

## 参数

<dl class="api-list">
<dt><code>count</code></dt>
<dd>返回列表中的元素个数，不能为负数。</dd>
<dt><code>value</code></dt>
<dd>在返回列表中重复出现的元素。</dd>
</dl>

## 返回值

返回 `List<T>`：包含 `count` 个 `value` 的不可变列表，所有位置都指向同一个元素引用；`count` 为 `0` 时返回空列表。修改操作（如 `add`、`set`）会抛 `UnsupportedOperationException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `count < 0` | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#nCopies-basic -->
```java
{
    List<String> copies = Collections.nCopies(3, "x");
    System.out.println("copies -> " + copies + ", size -> " + copies.size());
// => copies -> [x, x, x], size -> 3
    System.out.println("get(1) -> " + copies.get(1));
// => get(1) -> x
    List<String> grown = new ArrayList<String>(Arrays.asList("start"));
    grown.addAll(Collections.nCopies(2, "y"));
    System.out.println("grown -> " + grown);
// => grown -> [start, y, y]
    System.out.println("n=0 -> " + Collections.nCopies(0, "x"));
// => n=0 -> []
    try {
        copies.add("z");
    } catch (UnsupportedOperationException e) {
        System.out.println("add -> " + e.getClass().getSimpleName());
// => add -> UnsupportedOperationException
    }
    try {
        Collections.nCopies(-1, "x");
    } catch (IllegalArgumentException e) {
        System.out.println("n=-1 -> " + e.getClass().getSimpleName());
// => n=-1 -> IllegalArgumentException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#nCopies}}

## 参见

- {{Jref java.util.List#addAll}}：配合它快速扩充可变列表
- {{Jref java.util.Collections#fill}}：把已有列表的元素全部替换为同一个对象
- {{Jref java.util.Collections#singletonList}}：只有一个元素的不可变列表
- [`Collections`](../index.md)
