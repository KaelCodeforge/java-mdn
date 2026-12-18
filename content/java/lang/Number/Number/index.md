---
title: Number(...)
compat: java.lang.Number#Number
---

# Number(...)

```java
public Number()
```

## 描述

`Number` 的**无参构造器**：`Number` 是抽象类，不能直接 `new Number()`，这个构造器只供子类在自身构造器中通过 `super()` 调用。

子类构造器的第一行会隐式或显式地调用 `super()`，完成 `Number` 部分的初始化。`Number` 本身没有需要初始化的实例字段，构造器的作用是让任何继承它的数值类可以正常构造；继承 `Number` 的子类还必须实现 `intValue`、`longValue`、`floatValue`、`doubleValue` 四个抽象方法。

## 返回值

没有返回值。

## 示例

**子类构造器调用 `super()`**

<!-- doctest java/lang/Number/NumberJob080.java#Number-ctor-subclass -->
```java
class Counter extends Number {
    private final int count;

    Counter(int count) {
        super();
        this.count = count;
    }

    @Override
    public int intValue() {
        return count;
    }

    @Override
    public long longValue() {
        return count;
    }

    @Override
    public float floatValue() {
        return count;
    }

    @Override
    public double doubleValue() {
        return count;
    }
}
Number counter = new Counter(5);
System.out.println("子类构造器调用 super() 即 Number(): count = " + counter.intValue());
// => 子类构造器调用 super() 即 Number(): count = 5
```
<!-- /doctest -->

局部类 `Counter` 继承 `Number`，构造器里显式写出 `super()` 调用 `Number()`，并实现了全部四个抽象转换方法，于是可以定义 `Number counter = new Counter(5)` 并正常读取数值。

## 版本兼容性

{{Compat java.lang.Number#Number}}

## 参见

- {{Jref java.lang.Number#intValue}} —— 子类必须实现的抽象方法之一
- {{Jref java.lang.Number#doubleValue}} —— 子类必须实现的抽象方法之一
- [`Number`](../index.md) —— 这个类型的全部成员
