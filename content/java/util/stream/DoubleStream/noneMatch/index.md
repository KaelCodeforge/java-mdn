---
title: noneMatch()
compat: java.util.stream.DoubleStream#noneMatch
---

# noneMatch()

```java
public abstract boolean noneMatch(java.util.function.DoublePredicate predicate)
```

## 描述

`DoubleStream` 的 **`noneMatch`** 判断流中是否**没有任何**元素满足给定谓词；流为空时返回 `true`。

这是**短路终止操作**（short-circuiting terminal operation）：一旦找到第一个满足谓词的元素就可以立刻返回 `false`，不必检查后面的元素；空流上谓词不会被调用，直接返回 `true`。它等价于对谓词的否定做全称判断。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>无干扰、无状态的谓词，用于判断流的每个元素是否匹配。</dd>
</dl>

## 返回值

如果没有任何元素匹配（或流为空）返回 `true`，否则返回 `false`。由于短路，谓词不一定会对每个元素都求值。

## 示例

**基本判断与短路**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#noneMatch-basic -->
```java
System.out.println("都不大于 3: " + DoubleStream.of(1.0, 2.0, 3.0).noneMatch(d -> d > 3));
// => 都不大于 3: true
System.out.println("有大于 2 的: " + DoubleStream.of(1.0, 2.0, 3.0).noneMatch(d -> d > 2));
// => 有大于 2 的: false
System.out.println("空流: " + DoubleStream.empty().noneMatch(d -> true));
// => 空流: true
```
<!-- /doctest -->

**找到匹配即停止求值**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#noneMatch-short-circuit -->
```java
final int[] calls = {0};
boolean result = DoubleStream.of(1.5, 5.0, 2.0, 6.0).noneMatch(d -> {
    calls[0]++;
    return d > 3;
});
System.out.println("短路结果: " + result + "，predicate 调用次数: " + calls[0]);
// => 短路结果: false，predicate 调用次数: 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#noneMatch}}

## 参见

- {{Jref java.util.stream.DoubleStream#allMatch}} —— 是否所有元素都匹配
- {{Jref java.util.stream.DoubleStream#anyMatch}} —— 是否至少有一个元素匹配
- {{Jref java.util.stream.DoubleStream#findFirst}} —— 取出第一个元素
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
