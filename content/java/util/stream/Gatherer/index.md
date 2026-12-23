---
title: Gatherer
compat: java.util.stream.Gatherer
---

# Gatherer

**`Gatherer`** 是流上的中间操作：把上游的输入元素按自定义规则逐个整合成下游的输出元素，可以是有状态的，并能在输入结束时执行终结动作。

## 描述

```java
public interface Gatherer<T, A, R>
```

`Gatherer<T, A, R>` 把一串输入元素流变换成输出元素流，可选地在到达上游末尾时执行一个最终动作。变换可以无状态也可以有状态，还可以先缓冲输入再产生输出。三个类型参数：

- `T`：输入元素的类型；
- `A`：中间状态的类型（通常是实现细节）；
- `R`：输出元素的类型。

配合 `Stream.gather(Gatherer)` 使用，它是一个中间操作；`Gatherers` 类提供了常用 gathering 操作的现成实现，例如分组窗口、折叠、前缀扫描等。

### 四个函数

一个 `Gatherer` 由四个协同工作的函数定义：

| 函数 | 成员 | 作用 |
|---|---|---|
| 初始化 | {{Jref java.util.stream.Gatherer#initializer}} | 创建（可能是可变的）中间状态 `A` |
| 整合 | {{Jref java.util.stream.Gatherer#integrator}} | 接收一个新元素，处理它，并可选地把结果推到下游 |
| 合并 | {{Jref java.util.stream.Gatherer#combiner}} | 把两个中间状态合并成一个 |
| 终结 | {{Jref java.util.stream.Gatherer#finisher}} | 输入结束时执行的可选动作 |

每次调用这四个方法都必须返回语义上相同的结果。实现不得把状态实例或 `Downstream` 的引用捕获、保留超过方法调用期间，也不得暴露给其他线程。

把 `Gatherer` 用于一次 gathering 操作，结果等价于：

```java
Gatherer.Downstream<? super R> downstream = ...;
A state = gatherer.initializer().get();
for (T t : data) {
    gatherer.integrator().integrate(state, t, downstream);
}
gatherer.finisher().accept(state, downstream);
```

不过库可以自由地切分输入、在各分区上整合，再用合并函数把各部分结果合起来——这只有在提供了合并函数时才能并行化。

### 三种默认语义

接口为后三个函数各提供了一个默认实现，用来表达"没有这一步"：

- {{Jref java.util.stream.Gatherer#defaultInitializer}}：该 `Gatherer` **无状态**，调用初始化器是可选的；
- {{Jref java.util.stream.Gatherer#defaultCombiner}}：该 `Gatherer` **只能顺序求值**；
- {{Jref java.util.stream.Gatherer#defaultFinisher}}：该 `Gatherer` 没有输入结束时的钩子。

整合函数返回 `false` 表示短路：效果等同于后面不再有元素传给它。

### 工厂与组合

静态工厂按函数的完整程度提供多个重载：

- {{Jref java.util.stream.Gatherer#of}}：返回**可并行、无状态**的 `Gatherer`，接受一个整合函数，或整合函数加终结函数；
- {{Jref java.util.stream.Gatherer#ofSequential}}：返回**仅顺序**求值的 `Gatherer`，接受整合函数，或初始化器加整合函数，再带上可选的终结函数，或初始化器、整合函数加终结函数。

例如，用 `of` 构造一个等价于 `map` 的 `Gatherer`：

```java
public static <T, R> Gatherer<T, ?, R> map(Function<? super T, ? extends R> mapper) {
    return Gatherer.of(
        (unused, element, downstream) -> downstream.push(mapper.apply(element))
    );
}
```

`Gatherer` 天然可以**组合**：{{Jref java.util.stream.Gatherer#andThen}} 返回一个新的 `Gatherer`，把当前 `Gatherer` 的输出接到另一个 `Gatherer` 的输入上。

### 嵌套接口

- {{Jref java.util.stream.Gatherer#Downstream}}：流水线中的下一级，元素被发送给它（例如通过 `push`）；
- {{Jref java.util.stream.Gatherer#Integrator-nested}}：接收元素、使用中间状态并向下游发送增量结果的函数接口。

{{Members java.util.stream.Gatherer}}

## 版本兼容性

{{Compat java.util.stream.Gatherer}}

{{MemberCompat java.util.stream.Gatherer}}

## 参见

- [`java.util.stream`](../index.md) —— 本包全部类型
- [`Gatherers`](../Gatherers/index.md) —— 常用 `Gatherer` 的内置实现
- [`Stream`](../Stream/index.md) —— `gather(Gatherer)` 所在的流接口
