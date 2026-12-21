---
title: equals()
compat: java.util.OptionalInt#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`OptionalInt` 的 **`equals`** 判断另一个对象是否与本实例「相等」。比较的是有没有值以及值本身，而不是引用身份。

持有 `0` 的实例与空实例不相等：前者有值，后者没有值。该实现与 {{Jref java.util.OptionalInt#hashCode}} 保持一致：`equals` 为 `true` 的两个实例哈希码相同。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要测试相等性的对象，可以是任意类型，也可以是 <code>null</code>；只有它本身也是 <code>OptionalInt</code> 时才可能相等。</dd>
</dl>

## 返回值

另一个对象被认为是相等的，当且仅当它也是 `OptionalInt`，并且满足以下条件之一：

- 两个实例都没有值；
- 两个实例都有值，且两个 `int` 值用 `==` 比较相等。

其余情况（包括 `object` 为 `null` 或不是 `OptionalInt`）返回 `false`。

## 示例

**空值、相同值、值为 0 与空值的区别，以及不同类型**

<!-- doctest java/util/OptionalInt/OptionalIntOps.java#equals -->
```java
OptionalInt eqAbsent1 = OptionalInt.empty();
OptionalInt eqAbsent2 = OptionalInt.empty();
System.out.println("两个空值: " + eqAbsent1.equals(eqAbsent2));
// => 两个空值: true
OptionalInt eqPresent1 = OptionalInt.of(42);
OptionalInt eqPresent2 = OptionalInt.of(42);
System.out.println("相同值: " + eqPresent1.equals(eqPresent2));
// => 相同值: true
System.out.println("不同值: " + eqPresent1.equals(OptionalInt.of(43)));
// => 不同值: false
System.out.println("有值与空值: " + eqPresent1.equals(eqAbsent1));
// => 有值与空值: false
System.out.println("值为 0 与空值: " + OptionalInt.of(0).equals(eqAbsent1));
// => 值为 0 与空值: false
System.out.println("与其他类型: " + eqPresent1.equals(Integer.valueOf(42)));
// => 与其他类型: false
System.out.println("与 null: " + eqPresent1.equals(null));
// => 与 null: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalInt#equals}}

## 参见

- {{Jref java.util.OptionalInt#hashCode}} —— 与 `equals` 配套的哈希约定
- {{Jref java.util.OptionalInt#of}} —— 创建有值实例
- {{Jref java.util.OptionalInt#empty}} —— 创建空实例
- [`OptionalInt`](../index.md) —— 这个类型的全部成员
