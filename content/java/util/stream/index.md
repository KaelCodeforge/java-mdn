---
title: java.util.stream
---

# java.util.stream

**`java.util.stream`** 是 `java.util` 的子包，提供基于 Lambda 表达式的流式处理 API：把集合、数组或生成器变成 `Stream` / `IntStream` / `LongStream` / `DoubleStream`，再通过中间操作与终端操作声明式地处理数据。

## 描述

`Stream` 及其原始类型特化版本表示一串元素，操作分为中间操作（`filter`、`map`、`sorted` 等，返回新的流）与终端操作（`collect`、`forEach`、`reduce`、`count` 等，触发计算）。`Collectors` 提供常用的收集器工厂（转集合、分组、统计、拼接字符串等），`StreamSupport` 用于把已有的 `Spliterator` 包装成流，`BaseStream` 是各类流的公共父接口，`Collector` 定义收集器的契约。

## 类型清单

本包 10 个类型已全部收录，每个类型都有类页与成员页。按类别列出：

### 接口（7）

[`BaseStream`](./BaseStream/index.md)、[`Collector`](./Collector/index.md)、[`DoubleStream`](./DoubleStream/index.md)、[`Gatherer`](./Gatherer/index.md)、[`IntStream`](./IntStream/index.md)、[`LongStream`](./LongStream/index.md)、[`Stream`](./Stream/index.md)

### 类（3）

[`Collectors`](./Collectors/index.md)、[`Gatherers`](./Gatherers/index.md)、[`StreamSupport`](./StreamSupport/index.md)


## 参见

- [`java.util`](../index.md) —— 工具包，本包是它的子包
- [`java.util.function`](../function/index.md) —— 函数式接口：`Function`、`Consumer`、`Supplier`、`Predicate`
