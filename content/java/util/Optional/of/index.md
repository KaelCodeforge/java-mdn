---
title: of()
compat: java.util.Optional#of
---

# of()

```java
public static Optional<T> of(T value)
```

## 描述

`Optional` 的静态方法 **`of`** 用指定的非 `null` 值创建一个有值的 `Optional`。

传 `null` 会立刻抛 `NullPointerException`，所以只有确定值非空时才用它；值可能为 `null` 时应改用 {{Jref java.util.Optional#ofNullable}}。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要包装的值，必须非 <code>null</code>；泛型参数 <code>T</code> 由这个值的类型推断。</dd>
</dl>

## 返回值

返回一个包含该值的 `Optional<T>`：`isPresent()` 为 `true`，`get()` 返回存入的同一个对象引用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `value` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#of-basic -->
```java
String ofValue = "abc";
Optional<String> ofOpt = Optional.of(ofValue);
System.out.println("isPresent = " + ofOpt.isPresent() + ", get() = " + ofOpt.get());
// => isPresent = true, get() = abc
System.out.println("get() 返回的就是原对象 = " + (ofOpt.get() == ofValue));
// => get() 返回的就是原对象 = true
try {
    Optional.of(null);
} catch (NullPointerException e) {
    System.out.println("of(null) 抛 " + e.getClass().getSimpleName());
// => of(null) 抛 NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#of}}

## 参见

- {{Jref java.util.Optional#ofNullable}} —— 值可能为 `null` 时使用
- {{Jref java.util.Optional#empty}} —— 创建空 `Optional`
- {{Jref java.util.Optional#get}} —— 取出包装的值
- [`Optional`](../index.md) —— 这个类型的全部成员
