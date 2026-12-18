---
title: OfInt
compat: java.util.PrimitiveIterator#OfInt
---

# OfInt

专用于 `int` 值的迭代器：在普通 `Iterator<Integer>` 的基础上增加不装箱的 `nextInt()`，并用 `IntConsumer` 提供不装箱的 `forEachRemaining`。

## 语法

```java
public static interface OfInt extends java.util.PrimitiveIterator<java.lang.Integer, java.util.function.IntConsumer>
```

## 描述

`OfInt` 是 `PrimitiveIterator` 针对 `int` 的特化接口，`PrimitiveIterator<Integer, IntConsumer>` 的类型参数正好对应：

- **需要实现的方法**：`hasNext()`（继承自 `Iterator`）和 `nextInt()`，后者返回下一个 `int`，迭代结束时抛 `NoSuchElementException`；
- **`forEachRemaining(IntConsumer action)`**：默认实现反复调用 `action.accept(nextInt())`，逐个处理剩余元素，不装箱；行为等价于 `while (hasNext()) action.accept(nextInt());`；
- **`next()`**：继承自 `Iterator` 的版本被重写为默认方法，调用 `nextInt()` 再把结果装箱成 `Integer` 返回；
- **`forEachRemaining(Consumer<? super Integer> action)`**：如果传入的动作本身就是 `IntConsumer`，直接转交给 `forEachRemaining(IntConsumer)`；否则把每个元素装箱后再交给它。

日常使用应优先调用 `nextInt()` 和 `forEachRemaining(IntConsumer)`，避免装箱带来的开销；只有需要把迭代器当普通 `Iterator<Integer>` 用时才走 `next()` 和 `forEachRemaining(Consumer)`，而装箱并不影响元素被访问的顺序。

JDK 内部提供了一个诊断开关：将布尔系统属性 `org.openjdk.java.util.stream.tripwire` 设为 `true` 时，在 `OfInt` 这类原始类型特化上发生装箱会打印诊断警告。

## 示例

<!-- doctest java/util/PrimitiveIterator/PrimitiveIteratorBasics.java#of-int -->
```java
PrimitiveIterator.OfInt ints = new IntRange(10, 13);
System.out.println("nextInt: " + ints.nextInt());
// => nextInt: 10
System.out.println("再取两个: " + ints.nextInt() + ", " + ints.nextInt());
// => 再取两个: 11, 12
System.out.println("hasNext: " + ints.hasNext());
// => hasNext: false
try {
    ints.nextInt();
} catch (NoSuchElementException e) {
    System.out.println("取完再取: " + e.getClass().getSimpleName());
// => 取完再取: NoSuchElementException
}
PrimitiveIterator.OfInt single = new IntRange(7, 8);
Integer value = single.next();
System.out.println("next() 返回: " + value + "，类型 " + value.getClass().getSimpleName());
// => next() 返回: 7，类型 Integer
```
<!-- /doctest -->

实现 `PrimitiveIterator.OfInt` 的自定义范围迭代器：用 `nextInt()` 取原始类型值，耗尽后再取抛出 `NoSuchElementException`；用继承来的 `next()` 取到的则是装箱后的 `Integer`。

## 版本兼容性

{{Compat java.util.PrimitiveIterator#OfInt}}

## 参见

- {{Jref java.util.PrimitiveIterator#OfLong}} —— 专用于 `long` 的特化接口
- {{Jref java.util.PrimitiveIterator#OfDouble}} —— 专用于 `double` 的特化接口
- {{Jref java.util.PrimitiveIterator#forEachRemaining}} —— 接口声明的原始类型消费方法
- [`PrimitiveIterator`](../index.md) —— 这个嵌套类型的所属接口
