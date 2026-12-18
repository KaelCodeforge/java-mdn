---
title: equals()
compat: java.util.OptionalDouble#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`OptionalDouble` 的 **`equals`** 判断另一个对象是否与本实例「相等」。比较的是有没有值以及值本身，而不是引用身份。

因为比较用的是 `Double.compare`，有两个容易踩到的结论：两个 `NaN` 被认为相等；而 `0.0` 与 `-0.0` 被认为不相等。该实现与 {{Jref java.util.OptionalDouble#hashCode}} 保持一致：`equals` 为 `true` 的两个实例哈希码相同。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要测试相等性的对象，可以是任意类型，也可以是 <code>null</code>；只有它本身也是 <code>OptionalDouble</code> 时才可能相等。</dd>
</dl>

## 返回值

另一个对象被认为是相等的，当且仅当它也是 `OptionalDouble`，并且满足以下条件之一：

- 两个实例都没有值；
- 两个实例都有值，且 `Double.compare(本实例的值, 另一个实例的值) == 0`。

其余情况（包括 `object` 为 `null` 或不是 `OptionalDouble`）返回 `false`。

## 示例

**空值、相同值、不同类型，以及 NaN 与正负零**

<!-- doctest java/util/OptionalDouble/OptionalDoubleOps.java#equals -->
```java
OptionalDouble eqAbsent1 = OptionalDouble.empty();
OptionalDouble eqAbsent2 = OptionalDouble.empty();
System.out.println("两个空值: " + eqAbsent1.equals(eqAbsent2));
// => 两个空值: true
OptionalDouble eqPresent1 = OptionalDouble.of(1.5);
OptionalDouble eqPresent2 = OptionalDouble.of(1.5);
System.out.println("相同值: " + eqPresent1.equals(eqPresent2));
// => 相同值: true
System.out.println("有值与空值: " + eqPresent1.equals(eqAbsent1));
// => 有值与空值: false
System.out.println("与其他类型: " + eqPresent1.equals(Double.valueOf(1.5)));
// => 与其他类型: false
System.out.println("与 null: " + eqPresent1.equals(null));
// => 与 null: false
OptionalDouble eqNaN1 = OptionalDouble.of(Double.NaN);
OptionalDouble eqNaN2 = OptionalDouble.of(Double.NaN);
System.out.println("两个 NaN（Double.compare 相等）: " + eqNaN1.equals(eqNaN2));
// => 两个 NaN（Double.compare 相等）: true
OptionalDouble eqZeroPos = OptionalDouble.of(0.0);
OptionalDouble eqZeroNeg = OptionalDouble.of(-0.0);
System.out.println("0.0 与 -0.0（Double.compare 不相等）: " + eqZeroPos.equals(eqZeroNeg));
// => 0.0 与 -0.0（Double.compare 不相等）: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalDouble#equals}}

## 参见

- {{Jref java.util.OptionalDouble#hashCode}} —— 与 `equals` 配套的哈希约定
- {{Jref java.util.OptionalDouble#of}} —— 创建有值实例
- {{Jref java.util.OptionalDouble#empty}} —— 创建空实例
- [`OptionalDouble`](../index.md) —— 这个类型的全部成员
