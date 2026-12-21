---
title: allMatch()
compat: java.util.stream.DoubleStream#allMatch
---

# allMatch()

```java
public abstract boolean allMatch(java.util.function.DoublePredicate predicate)
```

## 描述

`allMatch` 返回本流是否所有元素都匹配给定谓词。它不一定对所有元素都求值：一旦发现有元素不匹配就可以立即得出 `false`（短路）。如果流为空则返回 `true`，且不会调用谓词；这种情形称为谓词被「空真地」满足。它是短路终结操作。

它等价于对谓词做全称量化。判断「是否存在任一元素匹配」用 `anyMatch`，判断「是否没有元素匹配」用 `noneMatch`。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>无干扰、无状态的谓词（<code>DoublePredicate</code>），用于判断每个元素是否匹配。</dd>
</dl>

## 返回值

返回 `boolean`：当流中每个元素都满足 `predicate`，或者流为空时返回 `true`；只要有一个元素不满足就返回 `false`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#allMatch-basic -->
```java
System.out.println("全都为正: " + DoubleStream.of(1.5, 2.5, 3.5).allMatch(x -> x > 0));
// => 全都为正: true
System.out.println("含负数: " + DoubleStream.of(1.5, -2.5).allMatch(x -> x > 0));
// => 含负数: false
System.out.println("空流: " + DoubleStream.empty().allMatch(x -> false));
// => 空流: true
int[] allCalls = {0};
boolean allResult = DoubleStream.of(1.5, -2.5, 3.5).allMatch(x -> {
    allCalls[0]++;
    return x > 0;
});
System.out.println("短路返回: " + allResult);
// => 短路返回: false
System.out.println("谓词调用次数: " + allCalls[0]);
// => 谓词调用次数: 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#allMatch}}

## 参见

- {{Jref java.util.stream.DoubleStream#anyMatch}}：是否至少有一个元素匹配
- {{Jref java.util.stream.DoubleStream#noneMatch}}：是否没有任何元素匹配
- {{Jref java.util.stream.DoubleStream#filter}}：只保留匹配的元素
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
