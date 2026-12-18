---
title: collectingAndThen()
compat: java.util.stream.Collectors#collectingAndThen
---

# collectingAndThen()

`Collectors` 的 **`collectingAndThen`** 把一个已有收集器适配为“收集完成后再做一次收尾变换”的收集器：先用 `downstream` 收集，再对它的最终结果应用 `finisher`，得到类型 `RR` 的结果。典型用法是把 `toList()` 收集到的列表包成不可变列表。

```java
public static Collector<T, A, RR> collectingAndThen(java.util.stream.Collector<T, A, R> downstream, java.util.function.Function<R, RR> finisher)
```

## 参数

<dl class="api-list">
<dt><code>downstream</code></dt>
<dd>被适配的下游收集器，负责完成实际的收集工作。</dd>
<dt><code>finisher</code></dt>
<dd>收尾函数，接收下游收集器的最终结果 <code>R</code>，返回变换后的结果 <code>RR</code>。</dd>
</dl>

## 返回值

返回 `Collector<T, A, RR>`，最终结果是 `finisher.apply(下游结果)`。

- 中间累积类型与下游相同，都是 `A`；最终结果类型变成 `finisher` 的返回类型 `RR`。
- 空流同样会先得到下游的初始结果，再应用 `finisher`，例如对 `toList()` 做收尾时输入为空列表。
- 若下游带 `IDENTITY_FINISH` 特性，返回的收集器会去掉该特性，因为结果必须再经过 `finisher`。

## 异常

| 情况 | 抛出的异常 | 说明 |
|---|---|---|
| `finisher` 为 `null` | `NullPointerException` | 调用 `collectingAndThen` 时就会检查并抛出 |

## 示例

**包装成不可变列表**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#collectingAndThen-unmodifiable -->
```java
List<String> unmodifiable = Stream.of("a", "b")
        .collect(Collectors.collectingAndThen(Collectors.toList(), Collections::unmodifiableList));
System.out.println("收尾包成不可变列表 = " + unmodifiable);
// => 收尾包成不可变列表 = [a, b]
try {
    unmodifiable.add("c");
} catch (UnsupportedOperationException e) {
    System.out.println("修改不可变列表抛 " + e.getClass().getSimpleName());
// => 修改不可变列表抛 UnsupportedOperationException
}
```
<!-- /doctest -->

**收尾变换改变结果类型**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#collectingAndThen-finisher -->
```java
Integer size = Stream.of("a", "b", "c")
        .collect(Collectors.collectingAndThen(Collectors.counting(), Long::intValue));
System.out.println("counting 后再转 Integer = " + size + "，类型 = " + size.getClass().getSimpleName());
// => counting 后再转 Integer = 3，类型 = Integer
Integer emptySize = Stream.<String>empty()
        .collect(Collectors.collectingAndThen(Collectors.toList(), List::size));
System.out.println("空流仍执行收尾函数 = " + emptySize);
// => 空流仍执行收尾函数 = 0
```
<!-- /doctest -->

**finisher 为 null**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#collectingAndThen-null-finisher -->
```java
try {
    Stream.of("a").collect(Collectors.collectingAndThen(Collectors.toList(), null));
} catch (NullPointerException e) {
    System.out.println("finisher 为 null 抛 " + e.getClass().getSimpleName());
// => finisher 为 null 抛 NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#collectingAndThen}}

## 参见

- {{Jref java.util.stream.Collectors#toList}}：最常被包装的下游收集器
- {{Jref java.util.stream.Collectors#mapping}}：在收集前先变换元素
- {{Jref java.util.stream.Collectors#counting}}：常用于收尾变换为整数
- [`Collectors`](../index.md)：这个类型的全部成员
