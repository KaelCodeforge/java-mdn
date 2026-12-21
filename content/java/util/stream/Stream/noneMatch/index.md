---
title: noneMatch()
compat: java.util.stream.Stream#noneMatch
---

# noneMatch()

```java
public abstract boolean noneMatch(java.util.function.Predicate<? super T> predicate)
```

## 描述

`Stream` 的 **`noneMatch`** 判断流中是否**没有任何元素**匹配给定谓词：一个都不匹配返回 `true`，只要有一个匹配就返回 `false`。

它是**短路终结操作**：一旦找到匹配的元素就能确定结果为 `false`，剩下的元素不必再检查，谓词也不会再被调用。流为空时没有任何元素可匹配，直接返回 `true`，谓词一次都不执行（空集上的全称命题真空成立）。

对应地，`noneMatch(P)` 等价于「对所有元素都有 `!P(x)`」。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>对每个元素检验的谓词（<code>Predicate&lt;? super T&gt;</code>），应当非干扰、无状态。谓词返回 <code>true</code> 表示该元素「匹配」。</dd>
</dl>

## 返回值

返回 `boolean`：所有元素都不匹配（谓词均返回 `false`）或流为空时返回 `true`；存在至少一个元素匹配时返回 `false`。方法只返回判断结果，不返回元素，也不修改原流的数据源。

## 示例

<!-- doctest java/util/stream/Stream/StreamJob034.java#noneMatch-basic -->
```java
System.out.println("都不为负 -> " + Stream.of(1, 2, 3).noneMatch(n -> n < 0));
// => 都不为负 -> true
System.out.println("有负数     -> " + Stream.of(1, -2, 3).noneMatch(n -> n < 0));
// => 有负数     -> false
System.out.println("空流       -> " + Stream.<Integer>empty().noneMatch(n -> n < 0));
// => 空流       -> true
final int[] calls = {0};
boolean result = Stream.of(10, 20, 30).noneMatch(n -> {
    calls[0]++;
    return n > 15;
});
System.out.println("遇到 20 即短路 -> " + result + "，predicate 调用次数 -> " + calls[0]);
// => 遇到 20 即短路 -> false，predicate 调用次数 -> 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#noneMatch}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}}：是否所有元素都匹配
- {{Jref java.util.stream.Stream#anyMatch}}：是否有任意元素匹配
- {{Jref java.util.stream.Stream#filter}}：把匹配的元素筛选出来
- [`Stream`](../index.md)：这个类型的全部成员
