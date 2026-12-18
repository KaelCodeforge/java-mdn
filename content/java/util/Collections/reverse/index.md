---
title: reverse()
compat: java.util.Collections#reverse
---

# reverse()

```java
public static void reverse(java.util.List<?> list)
```

## 描述

`Collections.reverse` 把指定列表中元素的顺序**反转**。运行时间为线性时间。

## 参数

<dl class="api-list">
<dt><code>list</code></dt>
<dd>元素要被反转的列表。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定列表或其列表迭代器不支持 `set` 操作（例如不可变列表） | `UnsupportedOperationException` |

## 示例

**反转列表**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#reverse-basic -->
```java
{
    List<Integer> list = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4));
    Collections.reverse(list);
    System.out.println("reversed -> " + list);
// => reversed -> [4, 3, 2, 1]
    List<Integer> odd = new ArrayList<Integer>(Arrays.asList(1, 2, 3));
    Collections.reverse(odd);
    System.out.println("odd reversed -> " + odd);
// => odd reversed -> [3, 2, 1]
}
```
<!-- /doctest -->

**列表不支持 `set`**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#reverse-unmodifiable -->
```java
{
    List<String> fixed = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a", "b")));
    try {
        Collections.reverse(fixed);
    } catch (UnsupportedOperationException e) {
        System.out.println("reverse -> " + e.getClass().getSimpleName());
// => reverse -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#reverse}}

## 参见

- {{Jref java.util.Collections#reverseOrder}}：返回按逆序比较的比较器，配合排序使用
- {{Jref java.util.Collections#rotate}}：循环移动元素，内部可能借助反转实现
- {{Jref java.util.Collections#shuffle}}：随机打乱元素顺序
- [`Collections`](../index.md)
