---
title: OfPrimitive
compat: java.util.Spliterator#OfPrimitive
---

# OfPrimitive

`Spliterator.OfPrimitive` 是 `Spliterator` 里声明的嵌套接口，表示**面向基本类型值**的特化 Spliterator 的通用形状：它把元素类型、消费者类型和自身分片返回的 Spliterator 类型都参数化，供 `OfInt`、`OfLong`、`OfDouble` 共用。

## 语法

```java
public static interface OfPrimitive<T, T_CONS, T_SPLITR> extends java.util.Spliterator<T>
```

## 描述

类型参数：

| 类型参数 | 含义 |
|---|---|
| `T` | 这个 Spliterator 返回的元素类型，必须是某个基本类型对应的包装类，例如基本类型 `int` 对应 `Integer` |
| `T_CONS` | 基本类型消费者类型，必须是 `T` 对应的 `java.util.function.Consumer` 基本类型特化，例如 `Integer` 对应 `IntConsumer` |
| `T_SPLITR` | 基本类型 Spliterator 类型，必须是 `T` 对应的 `Spliterator` 基本类型特化，例如 `Integer` 对应 `Spliterator.OfInt` |

源码里 `T_SPLITR` 还有一个递归上界 `T_SPLITR extends Spliterator.OfPrimitive<T, T_CONS, T_SPLITR>`，保证 `trySplit()` 返回的仍是同一种特化类型。

它重新声明了两类方法：`trySplit()` 的返回类型收窄为 `T_SPLITR`；`tryAdvance(T_CONS)` 接收基本类型消费者；`forEachRemaining(T_CONS)` 的默认实现反复调用 `tryAdvance` 直到返回 `false`，具体实现应尽可能重写。`OfInt`、`OfLong`、`OfDouble` 分别是对 `int`、`long`、`double` 的具体特化。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#OfPrimitive-basic -->
```java
{
Spliterator.OfInt intSp = Arrays.spliterator(new int[]{1, 2, 3});
Spliterator.OfPrimitive<Integer, IntConsumer, Spliterator.OfInt> asPrimitive = intSp;
Spliterator<Integer> asSpliterator = asPrimitive;
System.out.println("OfInt 赋给 OfPrimitive 再赋给 Spliterator<T> -> " + (asSpliterator != null));
// => OfInt 赋给 OfPrimitive 再赋给 Spliterator<T> -> true
int[] sum = {0};
asPrimitive.tryAdvance((IntConsumer) v -> sum[0] += v);
System.out.println("tryAdvance 用 IntConsumer 消费一个 -> " + sum[0]);
// => tryAdvance 用 IntConsumer 消费一个 -> 1
Spliterator.OfInt prefix = asPrimitive.trySplit();
List<Integer> prefixItems = new ArrayList<Integer>();
prefix.forEachRemaining((IntConsumer) v -> prefixItems.add(v));
List<Integer> restItems = new ArrayList<Integer>();
asPrimitive.forEachRemaining((IntConsumer) v -> restItems.add(v));
System.out.println("trySplit() 返回 OfInt：前缀 -> " + prefixItems + "，剩余 -> " + restItems);
// => trySplit() 返回 OfInt：前缀 -> [2]，剩余 -> [3]
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#OfPrimitive}}

## 参见

- {{Jref java.util.Spliterator#OfInt}}：`int` 值的特化
- {{Jref java.util.Spliterator#OfLong}}：`long` 值的特化
- {{Jref java.util.Spliterator#OfDouble}}：`double` 值的特化
- {{Jref java.util.Spliterator#trySplit}}：分片方法，特化版返回 `T_SPLITR`
- {{Jref java.util.Spliterator#tryAdvance}}：逐个遍历，特化版接收 `T_CONS`
- [`Spliterator`](../index.md)：这个接口的全部成员
