---
title: singletonList()
compat: java.util.Collections#singletonList
---

# singletonList()

```java
public static List<T> singletonList(T value)
```

## 描述

`Collections.singletonList` 返回一个**不可变列表**，其中只包含指定的那一个对象。返回的列表可序列化。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要存放在返回列表中的唯一对象。</dd>
</dl>

## 返回值

返回 `List<T>`：只包含 `value` 的不可变列表，`size()` 为 `1`、`get(0)` 就是 `value`（`value` 为 `null` 时同样允许）；任何修改操作（如 `add`、`set`）都会抛 `UnsupportedOperationException`。列表内部直接持有传入对象本身，不复制它。

## 示例

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#singletonList-basic -->
```java
{
    List<String> list = Collections.singletonList("only");
    System.out.println("list -> " + list + ", get(0) -> " + list.get(0));
// => list -> [only], get(0) -> only
    try {
        list.add("another");
    } catch (UnsupportedOperationException e) {
        System.out.println("add -> " + e.getClass().getSimpleName());
// => add -> UnsupportedOperationException
    }
    List<String> withNull = Collections.singletonList(null);
    System.out.println("null element -> size " + withNull.size() + ", get(0) " + withNull.get(0));
// => null element -> size 1, get(0) null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#singletonList}}

## 参见

- {{Jref java.util.Collections#singleton}}：单个元素的不可变集合
- {{Jref java.util.Collections#nCopies}}：同一元素重复多次的不可变列表
- {{Jref java.util.Collections#emptyList}}：空列表
- [`Collections`](../index.md)
