---
title: clone()
compat: java.lang.Object#clone
---

# clone()

创建并返回本对象的一份拷贝。字段是**按位复制**的"浅拷贝"：字段里的引用（数组、别的对象）只复制引用本身，副本和原对象共享它们。

```java
protected Object clone() throws CloneNotSupportedException
```

## 返回值

拷贝出来的新对象，与 `this` 不是同一个引用；字段是浅复制。类没实现 `Cloneable` 时抛 `CloneNotSupportedException`。

**protected：默认只能在类内部用**

`Object.clone` 的访问级别是 `protected`，外部代码调不了 `obj.clone()`。想对外提供克隆的类必须自己覆写、放开成 `public`，并实现标记接口 `Cloneable`——没实现它，`super.clone()` 直接抛 `CloneNotSupportedException`。这套机制比构造器复制脆弱得多（不经过构造器、浅拷贝坑、`Cloneable` 与 `clone` 分离），现代代码更多用"复制构造器"或静态工厂替代。

**浅拷贝：引用字段还是同一个**

`super.clone()` 按位复制字段，数组这种引用字段在两份对象里指向同一个：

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
