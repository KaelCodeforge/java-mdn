---
title: copy()
compat: java.util.Collections#copy
---

# copy()

```java
public static void copy(java.util.List<? super T> destination, java.util.List<? extends T> source)
```

## 描述

`Collections.copy` 把一个列表的**全部元素**复制到另一个列表里：复制完成后，每个元素在目标列表中的下标与它在源列表中的下标一致。目标列表必须至少和源列表一样长；如果目标更长，超出源列表长度的尾部元素保持不变。运行时间为线性时间。

## 参数

<dl class="api-list">
<dt><code>destination</code></dt>
<dd>目标列表，长度不能小于源列表，且其列表迭代器必须支持 <code>set</code> 操作。</dd>
<dt><code>source</code></dt>
<dd>源列表。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出 |
|---|---|
| 目标列表太短，容纳不下整个源列表 | `IndexOutOfBoundsException` |
| 目标列表的列表迭代器不支持 `set` 操作（例如目标不可变） | `UnsupportedOperationException` |

## 示例

**正常复制**

<!-- doctest java/util/Collections/CollectionsMembers011.java#copy-basic -->
```java
List<String> src = Arrays.asList("a", "b", "c");
List<String> dest = new ArrayList<String>(Arrays.asList("x", "y", "z", "w"));
Collections.copy(dest, src);
System.out.println("dest -> " + dest);
// => dest -> [a, b, c, w]
```
<!-- /doctest -->

目标原本有 4 个元素、源只有 3 个，复制后前 3 个被覆盖，尾部 `w` 保持不变。

**异常情况**

<!-- doctest java/util/Collections/CollectionsMembers011.java#copy-exceptions -->
```java
List<String> src2 = Arrays.asList("a", "b", "c");
List<String> tooSmall = new ArrayList<String>(Arrays.asList("x"));
try {
    Collections.copy(tooSmall, src2);
} catch (IndexOutOfBoundsException e) {
    System.out.println("目标太短 -> " + e.getClass().getSimpleName());
// => 目标太短 -> IndexOutOfBoundsException
}
List<String> unmodifiable = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("x", "y", "z")));
try {
    Collections.copy(unmodifiable, src2);
} catch (UnsupportedOperationException e) {
    System.out.println("目标不可变 -> " + e.getClass().getSimpleName());
// => 目标不可变 -> UnsupportedOperationException
}

// ---------- disjoint ----------
```
<!-- /doctest -->

注意这个方法和 `List.addAll` 不同：它不会扩容，也不会改变列表长度，只是按下标覆盖目标列表的已有元素。

## 版本兼容性

{{Compat java.util.Collections#copy}}

## 参见

- {{Jref java.util.ArrayList#addAll}}
- {{Jref java.util.Collections#addAll}}
- [`Collections`](../index.md)
