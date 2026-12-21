---
title: equals()
compat: java.lang.Double#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

把这个对象与指定对象比较。结果为 `true` 当且仅当参数非 `null`、是一个 `Double` 对象，并且它表示的 `double` 值与本对象表示的 `double` 值相同。

这里的「相同」有严格定义：当且仅当对两个值分别调用 `doubleToLongBits(double)` 得到**完全相同**的 `long` 值时，两个 `double` 值才被视为相同。因此它和 `doubleValue() ==` 运算符在绝大多数情况下一致，但有两处例外：

- 如果两个对象都表示 `Double.NaN`，`equals` 返回 `true`，而 `Double.NaN == Double.NaN` 是 `false`。
- 如果一个是 `+0.0`、另一个是 `-0.0`，`equals` 返回 `false`，而 `+0.0 == -0.0` 是 `true`。

这样的定义保证了哈希表能正确工作：与 `hashCode()` 的约定一致，相等的对象哈希值相同。另需注意参数必须是 `Double` 对象，`new Double(1.0).equals(1)` 或与 `String` 比较都返回 `false`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与之比较的对象；可以是任意类型，不是 <code>Double</code> 或为 <code>null</code> 时结果为 <code>false</code>。</dd>
</dl>

## 返回值

如果两个对象表示相同的 `double` 值，返回 `true`；否则返回 `false`（包括参数为 `null` 或不是 `Double` 的情况）。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#equals-basic -->
```java
Double one2 = new Double(1.0);
System.out.println("1.0 equals 1.0 = " + one2.equals(new Double(1.0)));
// => 1.0 equals 1.0 = true
System.out.println("1.0 equals 2.0 = " + one2.equals(new Double(2.0)));
// => 1.0 equals 2.0 = false
System.out.println("与 null 比较 = " + one2.equals(null));
// => 与 null 比较 = false
System.out.println("与 String 比较 = " + one2.equals("1.0"));
// => 与 String 比较 = false
```
<!-- /doctest -->

`NaN` 与带符号零：`equals` 与 `==` 恰好相反：

<!-- doctest java/lang/Double/DoubleJob31.java#equals-special -->
```java
System.out.println("NaN equals NaN = " + new Double(Double.NaN).equals(new Double(Double.NaN)));
// => NaN equals NaN = true
System.out.println("+0.0 equals -0.0 = " + new Double(0.0).equals(new Double(-0.0)));
// => +0.0 equals -0.0 = false
System.out.println("NaN == NaN（运算符）= " + (Double.NaN == Double.NaN));
// => NaN == NaN（运算符）= false
System.out.println("+0.0 == -0.0（运算符）= " + (0.0 == -0.0));
// => +0.0 == -0.0（运算符）= true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#equals}}

## 参见

- {{Jref java.lang.Double#hashCode}}：与 `equals` 配套的哈希实现
- {{Jref java.lang.Double#compare}} / {{Jref java.lang.Double#compareTo}}：与 `equals` 一致的比较方法
- {{Jref java.lang.Double#doubleToLongBits}}：`equals` 判定「相同」的依据
- [`Double`](../index.md) —— 这个类型的全部成员
