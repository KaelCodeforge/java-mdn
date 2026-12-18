---
title: anyMatch()
compat: java.util.stream.DoubleStream#anyMatch
---

# anyMatch()

```java
public abstract boolean anyMatch(java.util.function.DoublePredicate predicate)
```

## 描述

`anyMatch` 返回本流是否有任一元素匹配给定谓词。它不一定对所有元素都求值：一旦找到匹配元素就可以立即得出 `true`（短路）。如果流为空则返回 `false`，且不会调用谓词。它是短路终结操作，等价于对谓词做存在量化。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>无干扰、无状态的谓词（<code>DoublePredicate</code>），用于判断每个元素是否匹配。</dd>
</dl>

## 返回值

返回 `boolean`：当流中至少有一个元素满足 `predicate` 时返回 `true`；没有任何元素满足，或者流为空时返回 `false`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#anyMatch-basic -->
```java
System.out.println("有大于 2 的: " + DoubleStream.of(1.5, 2.5, 3.5).anyMatch(x -> x > 2));
// => 有大于 2 的: true
System.out.println("没有大于 10 的: " + DoubleStream.of(1.5, 2.5, 3.5).anyMatch(x -> x > 10));
// => 没有大于 10 的: false
System.out.println("空流: " + DoubleStream.empty().anyMatch(x -> true));
// => 空流: false
int[] anyCalls = {0};
boolean anyResult = DoubleStream.of(1.5, 2.5, 3.5).anyMatch(x -> {
    anyCalls[0]++;
    return x > 1;
});
System.out.println("短路返回: " + anyResult);
// => 短路返回: true
System.out.println("谓词调用次数: " + anyCalls[0]);
// => 谓词调用次数: 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#anyMatch}}

## 参见

- {{Jref java.util.stream.DoubleStream#allMatch}}：是否所有元素都匹配
- {{Jref java.util.stream.DoubleStream#noneMatch}}：是否没有任何元素匹配
- {{Jref java.util.stream.DoubleStream#findFirst}}：取出第一个匹配的元素
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
