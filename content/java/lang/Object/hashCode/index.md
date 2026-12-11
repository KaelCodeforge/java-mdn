---
title: hashCode()
compat: java.lang.Object#hashCode
---

# hashCode()

返回本对象的哈希值。契约：**`equals` 相等的两个对象，`hashCode` 必须相等**；反过来不相等只是"允许"，不是要求。

```java
public native int hashCode()
```

## 返回值

`int` 哈希值，默认实现基于对象身份。同一对象在同一次运行中多次调用必须返回同一个值，但**不保证跨进程稳定**。

默认实现是**身份哈希**（基于对象地址，每次运行都不一样），所以 `Object` 默认语义下"相等的对象"就是同一个对象，契约自然成立。覆写 `equals` 之后就必须跟着覆写 `hashCode`，否则破坏契约：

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
System.out.println("但两个哈希不相等：" + (b1.hashCode() != b2.hashCode()) + " —— 违反契约，不能当 HashMap 的键");
// => 但两个哈希不相等：true —— 违反契约，不能当 HashMap 的键
```
<!-- /doctest -->

`BadPoint` 这种"只覆写 `equals`"的类放进 `HashMap` 会直接失踪：两个相等的键落在不同哈希桶里，用其中一个存、另一个取，根本查不到。

## 版本兼容性

{{Compat java.lang.Object#hashCode}}

## 参见

- [equals](../equals/) —— 契约的另一半，两者成对覆写
- {{Jref java.lang.String#hashCode}} —— `h = 31 * h + c` 的标准多项式哈希
