---
title: merge()
compat: java.util.StringJoiner#merge
---

# merge()

```java
public StringJoiner merge(java.util.StringJoiner other)
```

## 描述

`StringJoiner.merge(StringJoiner)` 把另一个 `StringJoiner` 的内容（不含其前缀和后缀）作为一个元素并入当前对象；如果另一个对象为空，则调用没有任何效果。

“为空”的判定是：`add()` 从未被调用过，而且 `merge()` 也从未以非空的 `StringJoiner` 参数调用过。如果 `other` 使用了不同的分隔符，则 `other` 中的元素先按它自己的分隔符拼成一个整体，再作为单个元素追加到当前对象中。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要合并进来的 <code>StringJoiner</code>。它的前缀和后缀不会进入合并结果，只有其中的内容被加入。</dd>
</dl>

## 返回值

返回**这个 `StringJoiner` 本身**（同一个对象引用），便于链式调用；合并结果直接体现在当前对象上。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |

## 示例

**合并非空对象、忽略空对象，以及不同分隔符的处理**

<!-- doctest java/util/StringJoiner/StringJoinerJob084.java#merge-basic -->
```java
StringJoiner left = new StringJoiner(", ", "[", "]");
left.add("a");
StringJoiner right = new StringJoiner("-", "{", "}");
right.add("b").add("c");
StringJoiner mergeRet = left.merge(right);
System.out.println("merge 返回自身 -> " + (mergeRet == left));
// => merge 返回自身 -> true
System.out.println("不同分隔符合并 -> " + left);
// => 不同分隔符合并 -> [a, b-c]
StringJoiner target = new StringJoiner(":");
target.add("x");
StringJoiner empty = new StringJoiner("|");
target.merge(empty);
System.out.println("合并空 joiner 无效果 -> " + target);
// => 合并空 joiner 无效果 -> x
try {
    left.merge(null);
} catch (NullPointerException e) {
    System.out.println("merge(null) -> " + e.getClass().getSimpleName());
// => merge(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.StringJoiner#merge}}

## 参见

- {{Jref java.util.StringJoiner#add}} —— 逐个添加元素
- {{Jref java.util.StringJoiner#toString}} —— 查看合并后的结果
- [`StringJoiner`](../index.md) —— 这个类型的全部成员
