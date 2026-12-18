---
title: Cloneable
compat: java.lang.Cloneable
---

# Cloneable

**`Cloneable`** 是一个标记接口：类实现它，就是告诉 `Object.clone()` 允许对该类的实例做逐字段复制。

```java
public interface Cloneable
```

## 描述

一个类实现 `Cloneable` 接口，表示允许对象自身的 `clone()` 方法对该类的实例做逐字段的复制（field-for-field copy）。

**不实现会抛异常。** 对没有实现 `Cloneable` 接口的实例调用 `Object` 的 `clone` 方法，会抛出 `CloneNotSupportedException`。这也是 `Cloneable` 存在的唯一作用：它自己不声明任何方法，`Object.clone` 在复制前检查 `this instanceof Cloneable`，检查通过才放行。

**按约定应公开重写 `clone()`。** 按惯例，实现该接口的类应当用一个 `public` 方法重写 `Object.clone`（后者是 `protected` 的）。重写时通常直接调用 `super.clone()` 得到逐字段复制的新对象，再按需要做后续处理。`Object.clone()` 的详细约定见 {{Jref java.lang.Object#clone}}。

**接口本身不提供 `clone` 方法。** 注意 `Cloneable` 接口里**没有** `clone` 方法，因此仅仅实现这个接口并不能直接调用 `clone`：新对象上可访问的仍是 `Object` 的那个 `protected` 方法。即使通过反射调用 `clone`，也不保证一定成功。

**复制是浅拷贝。** `Object.clone()` 逐字段赋值：基本类型字段复制值，引用类型字段只复制引用，原对象与副本会共享被引用的可变对象。需要独立的内部状态时，要在重写 `clone()` 里把可变字段也复制一份（深拷贝），或者改用拷贝构造器等其他方式。

**数组也实现它。** 数组类型实现了 `Cloneable`，数组的 `clone()` 会复制出一个包含相同元素的新数组。

## 示例

**标记接口本身没有方法**

<!-- doctest java/lang/Cloneable/CloneableJob113.java#marker-only -->
```java
Point point = new Point(1, 2);
System.out.println("point instanceof Cloneable: " + (point instanceof Cloneable));
// => point instanceof Cloneable: true
System.out.println("Cloneable 自己声明的方法数: " + Cloneable.class.getDeclaredMethods().length);
// => Cloneable 自己声明的方法数: 0
Object array = new int[]{1, 2, 3};
System.out.println("int[] instanceof Cloneable: " + (array instanceof Cloneable));
// => int[] instanceof Cloneable: true
```
<!-- /doctest -->

**公开重写 `clone()`**

<!-- doctest java/lang/Cloneable/CloneableJob113.java#override-clone -->
```java
Point copy = point.clone();
System.out.println("copy != point: " + (copy != point));
// => copy != point: true
System.out.println("copy 字段: (" + copy.x + ", " + copy.y + ")");
// => copy 字段: (1, 2)
```
<!-- /doctest -->

**逐字段复制是浅拷贝**

<!-- doctest java/lang/Cloneable/CloneableJob113.java#shallow-copy -->
```java
int[] data = {1, 2, 3};
Box box = new Box(data);
Box boxCopy = box.clone();
System.out.println("boxCopy != box: " + (boxCopy != box));
// => boxCopy != box: true
System.out.println("共享同一个 int[] 引用: " + (boxCopy.data == box.data));
// => 共享同一个 int[] 引用: true
boxCopy.data[0] = 99;
System.out.println("修改副本后原对象: " + Arrays.toString(box.data));
// => 修改副本后原对象: [99, 2, 3]
```
<!-- /doctest -->

**数组的 `clone()`**

<!-- doctest java/lang/Cloneable/CloneableJob113.java#array-clone -->
```java
int[] numbers = {10, 20, 30};
int[] numbersCopy = numbers.clone();
numbersCopy[0] = 99;
System.out.println("numbers: " + Arrays.toString(numbers));
// => numbers: [10, 20, 30]
System.out.println("numbersCopy: " + Arrays.toString(numbersCopy));
// => numbersCopy: [99, 20, 30]
```
<!-- /doctest -->

**未实现接口时抛 `CloneNotSupportedException`**

<!-- doctest java/lang/Cloneable/CloneableJob113.java#not-cloneable -->
```java
Plain plain = new Plain();
try {
    plain.copy();
} catch (CloneNotSupportedException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName());
// => 捕获: CloneNotSupportedException
}
```
<!-- /doctest -->

{{Members java.lang.Cloneable}}

## 版本兼容性

{{Compat java.lang.Cloneable}}

{{MemberCompat java.lang.Cloneable}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- {{Jref java.lang.Object#clone}} —— 实际执行逐字段复制的方法及重写约定
- [`CloneNotSupportedException`](../CloneNotSupportedException/index.md) —— 未实现 `Cloneable` 时 `clone` 抛出的受检异常
