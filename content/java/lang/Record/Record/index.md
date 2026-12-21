---
title: Record(...)
compat: java.lang.Record#Record
---

# Record(...)

```java
protected Record()
```

## 描述

`Record` 的构造器，供 record 类调用，声明为 `protected`。record 类自己的规范构造器在入口处会隐式调用它，用户代码通常不需要也不能直接创建 `Record` 实例，而是声明具体的 `record` 类型并调用该类型的规范构造器。

## 返回值

没有返回值。

## 示例

**声明 record 并调用其规范构造器**

<!-- doctest java/lang/Record/RecordBasics.java#constructor-basic -->
```java
Point origin = new Point(0, 0);
System.out.println("规范构造器 new Point(0, 0): " + origin);
// => 规范构造器 new Point(0, 0): Point[x=0, y=0]
System.out.println("隐式构造器初始化全部组件: x=" + origin.x() + ", y=" + origin.y());
// => 隐式构造器初始化全部组件: x=0, y=0
Record ctorBase = origin;
System.out.println("实例由 Record 基类持有: " + ctorBase);
// => 实例由 Record 基类持有: Point[x=0, y=0]
```
<!-- /doctest -->

**在规范构造器（紧凑形式）里校验参数、规范化组件**

<!-- doctest java/lang/Record/RecordBasics.java#constructor-validate -->
```java
Positive ok = new Positive(7);
System.out.println("校验通过: " + ok);
// => 校验通过: Positive[value=7]
System.out.println("是 Record 的实例: " + (ok instanceof Record));
// => 是 Record 的实例: true
try {
    new Positive(-1);
} catch (IllegalArgumentException e) {
    System.out.println("校验失败抛出: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 校验失败抛出: IllegalArgumentException: value 必须为正数: -1
}
Normalized half = new Normalized(2, -4);
System.out.println("构造器里规范化组件: " + half + "，equals 对照: " + half.equals(new Normalized(-1, 2)));
// => 构造器里规范化组件: Normalized[num=-1, den=2]，equals 对照: true
```
<!-- /doctest -->

`Positive` 与 `Normalized` 都使用紧凑构造器：参数先经过校验或规范化，再隐式用这些参数初始化组件字段。`Normalized` 把 `(2, -4)` 规范化成 `(-1, 2)`，因此与直接构造的 `Normalized(-1, 2)` 相等。

## 版本兼容性

{{Compat java.lang.Record#Record}}

## 参见

- {{Jref java.lang.Record#equals}} —— 隐式生成的相等比较
- {{Jref java.lang.Record#hashCode}} —— 隐式生成的哈希
- {{Jref java.lang.Record#toString}} —— 隐式生成的字符串表示
- [`Record`](../index.md) —— 这个类型的全部成员
