---
title: singleton()
compat: java.util.Collections#singleton
---

# singleton()

```java
public static Set<T> singleton(T value)
```

## 描述

`Collections.singleton` 返回一个**不可变集合**，其中只包含指定的那一个对象。返回的集合可序列化。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要存放在返回集合中的唯一对象。</dd>
</dl>

## 返回值

返回 `Set<T>`：只包含 `value` 的不可变集合，`size()` 为 `1`；任何修改操作（如 `add`、`remove`）都会抛 `UnsupportedOperationException`。集合内部直接持有传入对象本身，不复制它。

## 示例

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#singleton-basic -->
```java
{
    Set<String> set = Collections.singleton("only");
    System.out.println("set -> " + set + ", size -> " + set.size());
// => set -> [only], size -> 1
    System.out.println("contains only -> " + set.contains("only") + ", contains other -> " + set.contains("other"));
// => contains only -> true, contains other -> false
    try {
        set.add("another");
    } catch (UnsupportedOperationException e) {
        System.out.println("add -> " + e.getClass().getSimpleName());
// => add -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#singleton}}

## 参见

- {{Jref java.util.Collections#singletonList}}：单个元素的不可变列表
- {{Jref java.util.Collections#emptySet}}：空集合
- {{Jref java.util.Collections#newSetFromMap}}：由任意映射支撑的集合
- [`Collections`](../index.md)
