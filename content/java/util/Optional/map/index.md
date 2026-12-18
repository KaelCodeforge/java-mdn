---
title: map()
compat: java.util.Optional#map
---

# map()

```java
public Optional<U> map(java.util.function.Function<? super T, ? extends U> mapper)
```

## 描述

`Optional` 的 **`map`** 在有值时对值应用映射函数；映射结果非 `null` 就返回包装该结果的 `Optional`，否则返回空的 `Optional`。

它支持对 `Optional` 做后处理而不用显式判断有没有值，例如链式写法 `findFirst().map(...)`。没有值时直接返回空的 `Optional`，不会调用 `mapper`；有值时如果 `mapper` 返回 `null`，结果是空的 `Optional`。`mapper` 为 `null` 时无论有没有值都会抛 `NullPointerException`（参数校验在判断有无值之前完成）。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>作用于值的映射函数，仅在值存在时调用；不能为 <code>null</code>，可以返回 <code>null</code>（结果为空）。</dd>
</dl>

## 返回值

有值时返回包装了 `mapper` 应用结果的 `Optional<U>`（结果为 `null` 则返回空）；没有值时返回空的 `Optional`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `mapper` 为 `null`（即使当前没有值） | `NullPointerException` |

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#map-basic -->
```java
Optional<String> mapText = Optional.of("hello");
Optional<Integer> length = mapText.map(String::length);
System.out.println("map 后 = " + length);
// => map 后 = Optional[5]
Optional<String> toNull = mapText.map(s -> null);
System.out.println("mapper 返回 null 得到空 = " + toNull + ", isPresent = " + toNull.isPresent());
// => mapper 返回 null 得到空 = Optional.empty, isPresent = false
Optional<String> mapEmpty = Optional.<String>empty();
int[] mapCalls = {0};
Optional<Integer> mapSkipped = mapEmpty.map(s -> {
    mapCalls[0]++;
    return s.length();
});
System.out.println("空值不调用 mapper: " + mapSkipped + ", 调用次数 = " + mapCalls[0]);
// => 空值不调用 mapper: Optional.empty, 调用次数 = 0
try {
    mapText.map(null);
} catch (NullPointerException e) {
    System.out.println("mapper 为 null 抛 " + e.getClass().getSimpleName());
// => mapper 为 null 抛 NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#map}}

## 参见

- {{Jref java.util.Optional#flatMap}} —— 映射函数本身就返回 `Optional` 时使用
- {{Jref java.util.Optional#filter}} —— 有值时按条件过滤
- {{Jref java.util.Optional#orElse}} —— 空时取默认值
- [`Optional`](../index.md) —— 这个类型的全部成员
