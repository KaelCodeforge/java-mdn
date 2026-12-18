---
title: compareTo()
compat: java.lang.Enum#compareTo
---

# compareTo()

```java
public final int compareTo(E element)
```

## 描述

`Enum` 的 `compareTo` 按枚举常量的声明顺序比较大小：本常量小于、等于或大于指定常量时，分别返回负数、零或正数。

枚举的自然顺序就是声明的先后顺序，序号小的排在前面。实现上直接返回两个常量 `ordinal()` 的差值；方法被声明为 `final`，枚举类不能改变比较规则。枚举常量只能和**同一个枚举类型**的常量比较，跨枚举类型比较会抛 `ClassCastException`。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要与之比较的枚举常量，必须是同一个枚举类型的常量。</dd>
</dl>

## 返回值

返回 `int`：本常量的序号小于参数时返回负数，相等时返回 `0`，大于时返回正数。例如 `RED.compareTo(BLUE)` 在 `RED` 排在前面的前提下返回负数。排序时可直接交给 `Collections.sort`、`Arrays.sort`、`TreeSet`、`TreeMap` 等使用自然顺序的 API。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 参数不是同一个枚举类型的常量 | `ClassCastException` |

## 示例

<!-- doctest java/lang/Enum/EnumJob068.java#compareTo-order -->
```java
System.out.println("RED.compareTo(RED) -> " + Color.RED.compareTo(Color.RED));
// => RED.compareTo(RED) -> 0
System.out.println("RED.compareTo(GREEN) < 0 -> " + (Color.RED.compareTo(Color.GREEN) < 0));
// => RED.compareTo(GREEN) < 0 -> true
System.out.println("BLUE.compareTo(RED) > 0 -> " + (Color.BLUE.compareTo(Color.RED) > 0));
// => BLUE.compareTo(RED) > 0 -> true
System.out.println("结果等于 ordinal 之差 -> " + (Color.RED.compareTo(Color.BLUE) == Color.RED.ordinal() - Color.BLUE.ordinal()));
// => 结果等于 ordinal 之差 -> true
Enum rawRed = Color.RED;
try {
    rawRed.compareTo(Status.TODO);
} catch (ClassCastException e) {
    System.out.println("不同枚举类型比较 -> ClassCastException");
// => 不同枚举类型比较 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Enum#compareTo}}

## 参见

- {{Jref java.lang.Enum#ordinal}} —— 比较所依据的声明序号
- {{Jref java.lang.Enum#equals}} —— 判断是不是同一个常量
- [`Enum`](../index.md) —— 这个类型的全部成员
