---
title: filter()
compat: java.util.Optional#filter
---

# filter()

```java
public Optional<T> filter(java.util.function.Predicate<? super T> predicate)
```

## 描述

`Optional` 的 **`filter`** 在有值且值满足条件时保留原值，否则返回空的 `Optional`。

如果本实例没有值，直接返回一个空的 `Optional`，不会调用条件函数；如果有值，就用条件函数测试该值：通过则返回本实例本身，不通过则返回空的 `Optional`。注意 `predicate` 为 `null` 时无论有没有值都会抛 `NullPointerException`（参数校验在判断有无值之前完成）。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>应用于值的条件函数，仅在值存在时调用；不能为 <code>null</code>。</dd>
</dl>

## 返回值

有值且满足条件时返回包含该值的 `Optional`（就是原实例本身，`filter(...) == this`）；没有值或不满足条件时返回空的 `Optional`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `predicate` 为 `null`（即使当前没有值） | `NullPointerException` |

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#filter-basic -->
```java
Optional<String> filterText = Optional.of("Hello");
Optional<String> kept = filterText.filter(s -> s.startsWith("H"));
System.out.println("满足条件 = " + kept);
// => 满足条件 = Optional[Hello]
System.out.println("满足条件时返回原对象 = " + (kept == filterText));
// => 满足条件时返回原对象 = true
Optional<String> dropped = filterText.filter(s -> s.length() > 10);
System.out.println("不满足条件 = " + dropped + ", isPresent = " + dropped.isPresent());
// => 不满足条件 = Optional.empty, isPresent = false
Optional<String> filterEmpty = Optional.<String>empty();
System.out.println("空值 filter 仍是空 = " + filterEmpty.filter(s -> true));
// => 空值 filter 仍是空 = Optional.empty
try {
    filterText.filter(null);
} catch (NullPointerException e) {
    System.out.println("predicate 为 null 抛 " + e.getClass().getSimpleName());
// => predicate 为 null 抛 NullPointerException
}
try {
    filterEmpty.filter(null);
} catch (NullPointerException e) {
    System.out.println("空值 filter(null) 也抛 " + e.getClass().getSimpleName());
// => 空值 filter(null) 也抛 NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#filter}}

## 参见

- {{Jref java.util.Optional#map}} —— 有值时把值转换成另一个值
- {{Jref java.util.Optional#isPresent}} —— 直接判断有没有值
- [`Optional`](../index.md) —— 这个类型的全部成员
