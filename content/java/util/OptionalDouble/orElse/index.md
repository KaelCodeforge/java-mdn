---
title: orElse()
compat: java.util.OptionalDouble#orElse
---

# orElse()

```java
public double orElse(double other)
```

## 描述

`OptionalDouble` 的 **`orElse`** 在有值时返回保存的值，空实例则返回调用方传来的 `other`。它把「取值 + 兜底」合成一行，不需要先调 `isPresent()`。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>空实例时要返回的默认值。它是普通的 <code>double</code> 参数，调用时总会先求值，即使实例里有值也一样；默认值的计算代价高、或依赖的状态不该被提前访问时，改用 <code>orElseGet</code>。</dd>
</dl>

## 返回值

有值时返回实例保存的 `double` 值；空实例返回 `other`。返回的是基本类型 `double`，不存在原对象身份的问题。

## 示例

**有值取本值，空值取默认值**

<!-- doctest java/util/OptionalDouble/OptionalDoubleOps.java#or-else -->
```java
OptionalDouble orPresent = OptionalDouble.of(7.5);
OptionalDouble orAbsent = OptionalDouble.empty();
System.out.println("有值: " + orPresent.orElse(0.0));
// => 有值: 7.5
System.out.println("空值: " + orAbsent.orElse(0.0));
// => 空值: 0.0
System.out.println("空值时换一个默认值: " + orAbsent.orElse(-1.0));
// => 空值时换一个默认值: -1.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalDouble#orElse}}

## 参见

- {{Jref java.util.OptionalDouble#orElseGet}} —— 默认值需要现算时用它
- {{Jref java.util.OptionalDouble#orElseThrow}} —— 空值时直接抛异常
- {{Jref java.util.OptionalDouble#getAsDouble}} —— 确定有值、直接取
- [`OptionalDouble`](../index.md) —— 这个类型的全部成员
