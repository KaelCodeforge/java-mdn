---
title: clone()
compat: java.lang.Object#clone
---

# clone()

```java
protected Object clone() throws CloneNotSupportedException
```

## 描述

创建并返回本对象的一份拷贝。「拷贝」的精确含义可能取决于对象的类。一般意图是：对任意对象 `x`，表达式 `x.clone() != x` 为 `true`，且 `x.clone().getClass() == x.getClass()` 为 `true`，但这些并不是绝对要求。`x.clone().equals(x)` 通常为 `true`，但这同样不是绝对要求。

按约定，返回的对象应当通过调用 `super.clone()` 获得。如果某个类及其所有超类（`Object` 除外）都遵守这一约定，那么 `x.clone().getClass() == x.getClass()` 就会成立。按约定，返回的对象还应当独立于正在被克隆的对象；要实现这种独立性，可能需要在返回前修改 `super.clone()` 返回对象的一个或多个字段。通常这意味着复制构成被克隆对象内部“深层结构”的任何可变对象，并把对这些对象的引用替换为对副本的引用。如果类只包含基本类型字段或对不可变对象的引用，那么通常不需要修改 `super.clone()` 返回对象的任何字段。

`Object` 类的 `clone` 方法执行特定的克隆操作。首先，如果此对象的类没有实现 `Cloneable` 接口，则抛出 `CloneNotSupportedException`。注意，所有数组都被视为实现了 `Cloneable` 接口；数组类型 `T[]` 的 `clone` 方法返回类型为 `T[]`，其中 `T` 是任意引用类型或基本类型。否则，该方法创建此对象所属类的一个新实例，并把它的所有字段初始化为与此对象相应字段的内容完全相同，如同通过赋值完成一样；字段的内容本身不会被克隆。因此，该方法执行的是此对象的“浅拷贝”，而不是“深拷贝”操作。

`Object` 类本身并不实现 `Cloneable` 接口，因此对一个所属类为 `Object` 的对象调用 `clone` 方法会在运行期抛出异常。

字段是**按位复制**的「浅拷贝」：`super.clone()` 按位复制字段，字段里的引用（数组、别的对象）只复制引用本身，数组这种引用字段在两份对象里指向同一个，副本和原对象共享它们（见下方示例）。

**protected：默认只能在类内部用**

`Object.clone` 的访问级别是 `protected`，外部代码调不了 `obj.clone()`。想对外提供克隆的类必须自己覆写、放开成 `public`，并实现标记接口 `Cloneable`——没实现它，`super.clone()` 直接抛 `CloneNotSupportedException`。这套机制比构造器复制脆弱得多（不经过构造器、浅拷贝坑、`Cloneable` 与 `clone` 分离），现代代码更多用「复制构造器」或静态工厂替代。

## 返回值

返回此实例的克隆：拷贝出来的新对象，与 `this` 不是同一个引用；字段是浅复制。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 此对象的类不支持 `Cloneable` 接口 | `CloneNotSupportedException` |

覆写 `clone` 方法的子类也可以抛出 `CloneNotSupportedException`，表示该实例不能被克隆。

## 示例

<!-- doctest java/lang/Object/ObjectBasics.java#clone-shallow -->
```java
final class Box implements Cloneable {
    int[] data = { 1, 2, 3 };
    @Override public Box clone() {
        try {
            return (Box) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);     // 实现了 Cloneable，永远到不了这里
        }
    }
}
Box box1 = new Box();
Box box2 = box1.clone();
System.out.println("clone 出来的是新对象：" + (box1 != box2));
// => clone 出来的是新对象：true
System.out.println("但数组字段还是同一个引用：" + (box1.data == box2.data) + "（浅拷贝）");
// => 但数组字段还是同一个引用：true（浅拷贝）
box2.data[0] = 99;
System.out.println("改克隆的数组，原对象也跟着变：" + box1.data[0]);
// => 改克隆的数组，原对象也跟着变：99
```
<!-- /doctest -->

**没实现 Cloneable 会怎样**

子类里可以调 `super.clone()`（protected 允许），但运行期要求类实现 `Cloneable`：

<!-- doctest java/lang/Object/ObjectBasics.java#clone-not-cloneable -->
```java
final class NoClone {
    Object copy() throws CloneNotSupportedException {
        return super.clone();      // Object.clone 是 protected，子类里能调
    }
}
boolean threw = false;
try {
    new NoClone().copy();
} catch (CloneNotSupportedException e) {
    threw = true;
}
System.out.println("没实现 Cloneable，super.clone() 抛 CloneNotSupportedException：" + threw);
// => 没实现 Cloneable，super.clone() 抛 CloneNotSupportedException：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Object#clone}}

## 参见

- [equals](../equals/) / [hashCode](../hashCode/) —— 拷贝出来的对象 `equals` 默认不等（新对象有新身份）
- [String](../../String/index.md) —— 不可变类：复制本身没有意义，`String` 不实现 `Cloneable`
