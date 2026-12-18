---
title: ifPresent()
compat: java.util.Optional#ifPresent
---

# ifPresent()

```java
public void ifPresent(java.util.function.Consumer<? super T> consumer)
```

## 描述

`Optional` 的 **`ifPresent`** 在有值时把值交给指定的消费函数执行，没有值时什么也不做。

它把「先判断 `isPresent()` 再取 `get()`」合并成一步。只要值存在，`consumer` 就必须非 `null`，否则抛 `NullPointerException`；反过来，如果本实例没有值，`consumer` 根本不会被检查，传 `null` 也不会出异常。

## 参数

<dl class="api-list">
<dt><code>consumer</code></dt>
<dd>有值时接收该值并执行的代码块；有值时不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 有值且 `consumer` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#ifPresent-basic -->
```java
int[] ifCalls = {0};
Optional.of("有值").ifPresent(v -> {
    ifCalls[0]++;
    System.out.println("consumer 收到 " + v);
// => consumer 收到 有值
});
System.out.println("有值时执行次数 = " + ifCalls[0]);
// => 有值时执行次数 = 1
Optional<String> ifEmpty = Optional.<String>empty();
ifEmpty.ifPresent(v -> {
    ifCalls[0]++;
    System.out.println("不该出现");
// => 空值时执行次数仍为 = 1
});
System.out.println("空值时执行次数仍为 = " + ifCalls[0]);
// => 有值且 consumer 为 null 抛 NullPointerException
try {
    Optional.of("有值").ifPresent(null);
} catch (NullPointerException e) {
    System.out.println("有值且 consumer 为 null 抛 " + e.getClass().getSimpleName());
// => 空值时 consumer 为 null 不抛异常
}
try {
    ifEmpty.ifPresent(null);
    System.out.println("空值时 consumer 为 null 不抛异常");
} catch (NullPointerException e) {
    System.out.println("不应该抛异常");
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#ifPresent}}

## 参见

- {{Jref java.util.Optional#isPresent}} —— 只想判断有没有值
- {{Jref java.util.Optional#map}} —— 有值时转换成另一个值
- [`Optional`](../index.md) —— 这个类型的全部成员
