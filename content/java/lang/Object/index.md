---
title: Object
compat: java.lang.Object
---

# Object

**`Object`** 是 Java 类层次结构的根：每个类都直接或间接继承它。所有引用类型与生俱来的行为——`equals`、`hashCode`、`toString`、`getClass`、`clone`，以及线程间协作的 `wait` / `notify`——都在这里定义。

## 描述

`Object` 类是类层次结构的根：每个类都以 `Object` 作为超类，包括数组在内的所有对象都实现这个类的方法。

`Object` 的成员不多，但每一个都是「所有 Java 对象共享的约定」。理解它们分三层：

- **身份与相等**：`equals` / `hashCode` / `toString` 默认实现都基于「对象身份」（是不是同一个对象），需要「按内容比较」的类自己覆写——覆写就必须三个一起考虑，这是全 Java 最重要的一条约定。
- **类型与复制**：`getClass()` 告诉你对象运行时的真实类型，`clone()` 提供按位复制的浅拷贝，两者都是 `final` / `protected`，后者几乎只给框架用。
- **线程协作**：`wait` / `notify` / `notifyAll` 是监视器模型的底层原语，必须在 `synchronized` 里调用；日常代码应该优先用 `java.util.concurrent` 里的工具。

### 通用约定：equals / hashCode / toString 一起覆写

下面这个 `Point` 类是「标准姿势」：`equals` 按内容比较，`hashCode` 用同一个字段算（保证相等的对象哈希相等），`toString` 给出可读形式。后面三个小节都会用它：

<!-- doctest java/lang/Object/ObjectBasics.java#point -->
```java
final class Point {
    final int x, y;
    Point(int x, int y) { this.x = x; this.y = y; }
    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Point)) return false;
        Point p = (Point) other;
        return x == p.x && y == p.y;
    }
    @Override public int hashCode() { return 31 * x + y; }
    @Override public String toString() { return "Point(" + x + ", " + y + ")"; }
}
System.out.println("Point 定义好了，equals / hashCode / toString 三个小节都用它");
// => Point 定义好了，equals / hashCode / toString 三个小节都用它
```
<!-- /doctest -->

### Object.clone / Object.finalize 是 protected

`clone` 和 `finalize` 不在公开成员里：它们是**写给子类看的约定**——`clone` 要子类实现 `Cloneable` 并自己放开访问级别才能用，`finalize` 只允许子类在回收前做清理（已废弃）。兼容表里用 `protected` 徽标标出这两条。

{{Members java.lang.Object}}

## 版本兼容性

下表逐行列出全部 12 个成员的兼容情况：

{{Compat java.lang.Object}}

{{MemberCompat java.lang.Object}}

## 参见

- [equals](equals/) / [hashCode](hashCode/) / [toString](toString/) —— 必须一起理解的三个约定
- [wait](wait/) / [notify](notify/) / [notifyAll](notifyAll/) —— 监视器原语，日常优先 `java.util.concurrent`
- [String](../String/index.md) —— 把 `equals` / `hashCode` / `toString` 全部覆写的标准示范
- [`java.lang`](../index.md) —— 本包全部类型
