---
title: flatMap()
compat: java.util.Optional#flatMap
---

# flatMap()

```java
public Optional<U> flatMap(java.util.function.Function<? super T, java.util.Optional<U>> mapper)
```

## 描述

`Optional` 的 **`flatMap`** 在有值时把值交给一个本身返回 `Optional` 的映射函数，并直接返回那个结果，不再额外包一层 `Optional`。

与 {{Jref java.util.Optional#map}} 类似，区别在于映射函数返回的已经是 `Optional<U>`，所以结果不会被套成 `Optional<Optional<U>>`。本实例没有值时直接返回空的 `Optional`，不调用 `mapper`。`mapper` 为 `null`，或者有值时 `mapper` 返回 `null`，都会抛 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>返回值已是 <code>Optional</code> 的映射函数，仅在值存在时调用；不能为 <code>null</code>，且调用时不能返回 <code>null</code>。</dd>
</dl>

## 返回值

有值时返回对值应用 `mapper` 得到的结果（该结果本身是 `Optional<U>`）；没有值时返回空的 `Optional`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `mapper` 为 `null` | `NullPointerException` |
| 有值且 `mapper` 返回 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#flatMap-basic -->
```java
Optional<String> flatText = Optional.of("  abc  ");
Optional<String> trimmed = flatText.flatMap(s -> Optional.of(s.trim()));
System.out.println("flatMap 结果 = " + trimmed + ", 没有套两层 = " + trimmed.get().equals("abc"));
// => flatMap 结果 = Optional[abc], 没有套两层 = true
Optional<String> flatEmpty = Optional.<String>empty();
int[] flatCalls = {0};
Optional<String> flatSkipped = flatEmpty.flatMap(s -> {
    flatCalls[0]++;
    return Optional.of(s);
});
System.out.println("空值不调用 mapper: " + flatSkipped + ", 调用次数 = " + flatCalls[0]);
// => 空值不调用 mapper: Optional.empty, 调用次数 = 0
try {
    flatText.flatMap(s -> (Optional<String>) null);
} catch (NullPointerException e) {
    System.out.println("mapper 返回 null 抛 " + e.getClass().getSimpleName());
// => mapper 返回 null 抛 NullPointerException
}
try {
    Optional<Object> ignored = flatText.flatMap(null);
} catch (NullPointerException e) {
    System.out.println("mapper 为 null 抛 " + e.getClass().getSimpleName());
// => mapper 为 null 抛 NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#flatMap}}

## 参见

- {{Jref java.util.Optional#map}} —— 映射函数返回普通值时使用
- {{Jref java.util.Optional#filter}} —— 按条件保留或清空
- [`Optional`](../index.md) —— 这个类型的全部成员
