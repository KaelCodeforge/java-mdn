---
title: java.util.function
---

# java.util.function

**`java.util.function`** 是 `java.util` 的子包，集中定义 `Function`、`Consumer`、`Supplier`、`Predicate` 及其各种原始类型特化版本，是 Lambda 表达式与方法引用的目标类型来源。

## 描述

这个包里的 43 个类型全部是函数式接口（通常带 `@FunctionalInterface`）：每个接口只有一个抽象方法，因此可以直接用 Lambda 表达式或方法引用实现。除最常用的 `Function` / `Consumer` / `Supplier` / `Predicate` 外，还有面向 `int`、`long`、`double` 的特化接口（如 `IntFunction`、`LongUnaryOperator`、`ToDoubleBiFunction`）以及组合用的 `BiFunction`、`UnaryOperator`、`BinaryOperator` 等。`java.util.stream` 的流式操作大量以本包接口作为参数类型。

## 类型清单

本包 43 个类型已全部收录，每个类型都有类页与成员页。按类别列出：

### 接口（43）

[`BiConsumer`](./BiConsumer/index.md)、[`BiFunction`](./BiFunction/index.md)、[`BiPredicate`](./BiPredicate/index.md)、[`BinaryOperator`](./BinaryOperator/index.md)、[`BooleanSupplier`](./BooleanSupplier/index.md)、[`Consumer`](./Consumer/index.md)、[`DoubleBinaryOperator`](./DoubleBinaryOperator/index.md)、[`DoubleConsumer`](./DoubleConsumer/index.md)、[`DoubleFunction`](./DoubleFunction/index.md)、[`DoublePredicate`](./DoublePredicate/index.md)、[`DoubleSupplier`](./DoubleSupplier/index.md)、[`DoubleToIntFunction`](./DoubleToIntFunction/index.md)、[`DoubleToLongFunction`](./DoubleToLongFunction/index.md)、[`DoubleUnaryOperator`](./DoubleUnaryOperator/index.md)、[`Function`](./Function/index.md)、[`IntBinaryOperator`](./IntBinaryOperator/index.md)、[`IntConsumer`](./IntConsumer/index.md)、[`IntFunction`](./IntFunction/index.md)、[`IntPredicate`](./IntPredicate/index.md)、[`IntSupplier`](./IntSupplier/index.md)、[`IntToDoubleFunction`](./IntToDoubleFunction/index.md)、[`IntToLongFunction`](./IntToLongFunction/index.md)、[`IntUnaryOperator`](./IntUnaryOperator/index.md)、[`LongBinaryOperator`](./LongBinaryOperator/index.md)、[`LongConsumer`](./LongConsumer/index.md)、[`LongFunction`](./LongFunction/index.md)、[`LongPredicate`](./LongPredicate/index.md)、[`LongSupplier`](./LongSupplier/index.md)、[`LongToDoubleFunction`](./LongToDoubleFunction/index.md)、[`LongToIntFunction`](./LongToIntFunction/index.md)、[`LongUnaryOperator`](./LongUnaryOperator/index.md)、[`ObjDoubleConsumer`](./ObjDoubleConsumer/index.md)、[`ObjIntConsumer`](./ObjIntConsumer/index.md)、[`ObjLongConsumer`](./ObjLongConsumer/index.md)、[`Predicate`](./Predicate/index.md)、[`Supplier`](./Supplier/index.md)、[`ToDoubleBiFunction`](./ToDoubleBiFunction/index.md)、[`ToDoubleFunction`](./ToDoubleFunction/index.md)、[`ToIntBiFunction`](./ToIntBiFunction/index.md)、[`ToIntFunction`](./ToIntFunction/index.md)、[`ToLongBiFunction`](./ToLongBiFunction/index.md)、[`ToLongFunction`](./ToLongFunction/index.md)、[`UnaryOperator`](./UnaryOperator/index.md)


## 参见

- [`java.util`](../index.md) —— 工具包，本包是它的子包
- [`java.util.stream`](../stream/index.md) —— 流式 API，大量使用方法引用与函数式接口
