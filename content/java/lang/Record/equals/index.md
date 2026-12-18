---
title: equals()
compat: java.lang.Record#equals
---

# equals()

```java
public abstract boolean equals(Object object)
```

## 描述

`Record` 的抽象方法 `equals` 判断另一个对象是否与本 record「相等」。除了遵守 `Object.equals` 的一般契约之外，record 类还必须满足一条额外的不变量：把 record 各组件的访问器结果传回规范构造器「复制」出实例时，复制品必须与原件相等。

record 的隐式实现按以下规则判断：

- 只有参数是**同一个 record 类**的实例，并且本 record 的每个组件都与参数的对应组件相等时，才返回 `true`；否则返回 `false`。
- 引用类型的组件：当且仅当 `Objects.equals(this.c, r.c)` 返回 `true` 时视为相等。注意这包括数组组件时按**引用**比较，内容相同的两个不同数组不相等。
- 基本类型的组件：用对应的包装类 `PW`（例如 `int` 对应 `java.lang.Integer`），当且仅当 `PW.compare(this.c, r.c)` 返回 `0` 时视为相等。

除上述语义外，隐式实现采用的具体算法未作规定，可能变化；实现不一定调用上面列出的具体方法，也不一定按组件声明顺序比较。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与之比较的引用对象。</dd>
</dl>

## 返回值

返回 `boolean`：本 record 与参数相等时返回 `true`，否则返回 `false`。参数为 `null`、或属于不同的 record 类或其他类型时返回 `false`。

## 示例

**按组件逐个比较**

<!-- doctest java/lang/Record/RecordBasics.java#equals-basic -->
```java
Point a = new Point(3, 4);
Point b = new Point(3, 4);
Point c = new Point(3, 5);
System.out.println("组件相同: " + a.equals(b));
// => 组件相同: true
System.out.println("组件不同: " + a.equals(c));
// => 组件不同: false
System.out.println("复制构造出的实例与原件相等: " + a.equals(new Point(a.x(), a.y())));
// => 复制构造出的实例与原件相等: true
System.out.println("自身比较: " + a.equals(a));
// => 自身比较: true
```
<!-- /doctest -->

**类型不同时返回 false**

<!-- doctest java/lang/Record/RecordBasics.java#equals-different-type -->
```java
Point diffP = new Point(1, 1);
Box box = new Box("x");
System.out.println("不同 record 类: " + diffP.equals(box));
// => 不同 record 类: false
System.out.println("与普通字符串: " + diffP.equals("Point[x=1, y=1]"));
// => 与普通字符串: false
```
<!-- /doctest -->

**与 `null` 比较返回 false**

<!-- doctest java/lang/Record/RecordBasics.java#equals-null -->
```java
Point nullP = new Point(1, 1);
System.out.println("equals(null): " + nullP.equals(null));
// => equals(null): false
```
<!-- /doctest -->

**数组组件按引用比较**

<!-- doctest java/lang/Record/RecordBasics.java#equals-array-component -->
```java
Ints i1 = new Ints(new int[] {1, 2});
Ints i2 = new Ints(new int[] {1, 2});
int[] shared = new int[] {1, 2};
Ints i3 = new Ints(shared);
Ints i4 = new Ints(shared);
System.out.println("两个内容相同但不同的数组: " + i1.equals(i2));
// => 两个内容相同但不同的数组: false
System.out.println("共享同一个数组引用: " + i3.equals(i4));
// => 共享同一个数组引用: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Record#equals}}

## 参见

- {{Jref java.lang.Record#hashCode}} —— 相等的 record 必须有相同的哈希
- {{Jref java.lang.Record#toString}} —— 相等的 record 必须产生相等的字符串
- {{Jref java.lang.Object#equals}} —— 一般的相等契约
- [`Record`](../index.md) —— 这个类型的全部成员
