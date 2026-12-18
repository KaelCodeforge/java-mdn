---
title: hashCode()
compat: java.lang.Object#hashCode
---

# hashCode()

```java
public native int hashCode()
```

## 描述

返回本对象的哈希值。规矩只有一条，但必须守：**`equals` 判断为相等的两个对象，`hashCode` 必须给出同一个数**。反过来不要求——哈希相同不代表内容相同，两个不同的对象撞上同一个数是允许的。

默认实现是**身份哈希**：按对象地址算，两个内容相同的对象也是两个不同的数。这也正是默认语义能自洽的原因——默认 `equals` 比的本来就是「是不是同一个对象」。可一旦覆写 `equals`、把「内容相同」当成相等，就必须同时覆写 `hashCode`，否则两者的结论不一致：

## 返回值

`int` 哈希值，默认实现按对象身份算。同一个对象在同一次运行里反复调用，必须返回同一个值；但**不保证下次运行还是这个数**。

## 示例

<!-- doctest java/lang/Object/ObjectBasics.java#hashcode -->
```java
Point q1 = new Point(1, 2);
Point q2 = new Point(1, 2);
System.out.println("Point(1, 2).hashCode() -> " + q1.hashCode() + "（31 * x + y）");
// => Point(1, 2).hashCode() -> 33（31 * x + y）
System.out.println("equals 相等则 hashCode 必须相等：" + (q1.hashCode() == q2.hashCode()));
// => equals 相等则 hashCode 必须相等：true

final class BadPoint {
    final int x, y;
    BadPoint(int x, int y) { this.x = x; this.y = y; }
    @Override public boolean equals(Object other) {
        if (!(other instanceof BadPoint)) return false;
        BadPoint p = (BadPoint) other;
        return x == p.x && y == p.y;
    }
}
BadPoint b1 = new BadPoint(1, 2);
BadPoint b2 = new BadPoint(1, 2);
System.out.println("BadPoint 只覆写了 equals：" + b1.equals(b2));
// => BadPoint 只覆写了 equals：true
System.out.println("但两个哈希不相等：" + (b1.hashCode() != b2.hashCode()) + " —— 破坏了这条规矩，不能当 HashMap 的键");
// => 但两个哈希不相等：true —— 破坏了这条规矩，不能当 HashMap 的键
```
<!-- /doctest -->

`BadPoint` 这种只覆写 `equals` 的类放进 `HashMap` 会直接失踪：两个相等的键被算到不同的哈希桶里，用一个存、用另一个取，根本查不到。

## 版本兼容性

{{Compat java.lang.Object#hashCode}}

## 参见

- [equals](../equals/) —— 另一半规矩，两者要成对覆写
- {{Jref java.lang.String#hashCode}} —— `h = 31 * h + c` 的标准多项式哈希
