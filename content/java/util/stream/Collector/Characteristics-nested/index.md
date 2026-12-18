---
title: Characteristics
compat: java.util.stream.Collector#Characteristics-nested
---

# Characteristics

`Collector` 里声明的嵌套枚举，列出收集器可以声明的一组特性，作为归约实现做优化时的提示。

## 语法

```java
public static final enum Characteristics
```

## 描述

每个枚举常量描述收集器的一种性质：

| 常量 | 含义 |
|---|---|
| `CONCURRENT` | 收集器是并发的：结果容器支持多个线程用同一个容器并发调用 `accumulator`。如果带 `CONCURRENT` 的收集器没有同时带 `UNORDERED`，那么只应在源数据无序时才并发求值。 |
| `UNORDERED` | 收集操作不承诺保留输入元素的遇到顺序。结果容器本身没有固有顺序（如 `Set`）时就属于这种情况。 |
| `IDENTITY_FINISH` | finisher 函数是恒等函数，可以省略。设置该特性时，必须保证从中间类型 `A` 到结果类型 `R` 的未经检查的强转能够成功。 |

这些常量通过收集器的 `characteristics()` 方法返回的不可变集合暴露给归约实现；用 `Collector.of` 构造收集器时，可以在参数列表末尾显式传入它们。

## characteristics() 方法

`Collector` 的实例方法 `characteristics()` 返回本收集器具备的特性集合：

```java
public abstract Set<Collector.Characteristics> characteristics()
```

### 返回类型与含义

返回 `Set<Collector.Characteristics>`，表示收集器的特性集合。这个集合**应当是不可修改的**：`Collector.of` 返回的收集器会在构造时把特性复制进 `EnumSet` 并包上不可修改视图，尝试 `add` 会抛出 `UnsupportedOperationException`。

集合里可能出现三种特性：`CONCURRENT`、`UNORDERED`、`IDENTITY_FINISH`。通过 `Collector.of` 的四参数重载构造的收集器总是带 `IDENTITY_FINISH`；五参数重载则只带调用方显式传入的那些特性，不传就是空集合。

## 示例

枚举常量的遍历与 `Collector.of` 默认特性的对照：

<!-- doctest java/util/stream/Collector/CollectorJob081.java#Characteristics-values -->
```java
System.out.println("values() -> " + Arrays.toString(Collector.Characteristics.values()));
// => values() -> [CONCURRENT, UNORDERED, IDENTITY_FINISH]
System.out.println("valueOf(\"UNORDERED\") -> " + Collector.Characteristics.valueOf("UNORDERED"));
// => valueOf("UNORDERED") -> UNORDERED
System.out.println("CONCURRENT 序号 -> " + Collector.Characteristics.CONCURRENT.ordinal());
// => CONCURRENT 序号 -> 0
System.out.println("IDENTITY_FINISH 名称 -> " + Collector.Characteristics.IDENTITY_FINISH.name());
// => IDENTITY_FINISH 名称 -> IDENTITY_FINISH
Collector<String, StringBuilder, StringBuilder> defaultCollector = Collector.of(
        StringBuilder::new, StringBuilder::append,
        (left, right) -> {
            left.append(right);
            return left;
        });
System.out.println("四参 of 默认特性 -> " + defaultCollector.characteristics());
// => 四参 of 默认特性 -> [IDENTITY_FINISH]
System.out.println("是否含 IDENTITY_FINISH -> "
        + defaultCollector.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH));
// => 是否含 IDENTITY_FINISH -> true
```
<!-- /doctest -->

通过 `characteristics()` 查询收集器的特性：

<!-- doctest java/util/stream/Collector/CollectorJob081.java#characteristics-basic -->
```java
Collector<String, StringBuilder, String> withCs = makeJoiner(Collector.Characteristics.UNORDERED);
Set<Collector.Characteristics> cs = withCs.characteristics();
System.out.println("characteristics() -> " + cs);
// => characteristics() -> [UNORDERED]
System.out.println("包含 UNORDERED -> " + cs.contains(Collector.Characteristics.UNORDERED));
// => 包含 UNORDERED -> true
System.out.println("包含 IDENTITY_FINISH -> " + cs.contains(Collector.Characteristics.IDENTITY_FINISH));
// => 包含 IDENTITY_FINISH -> false
Collector<String, StringBuilder, String> none = makeJoiner();
System.out.println("不传特性 -> " + none.characteristics());
// => 不传特性 -> []
System.out.println("Collectors.joining 的特性 -> " + Collectors.joining().characteristics());
// => Collectors.joining 的特性 -> []
Set<Collector.Characteristics> immutable = Collector.of(
        StringBuilder::new, StringBuilder::append,
        (left, right) -> left, Collector.Characteristics.CONCURRENT).characteristics();
try {
    immutable.add(Collector.Characteristics.UNORDERED);
} catch (UnsupportedOperationException ex) {
    System.out.println("特性集合不可修改 -> " + ex.getClass().getSimpleName());
// => 特性集合不可修改 -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collector#Characteristics-nested}}

`characteristics()` 方法：

{{Compat java.util.stream.Collector#characteristics}}

## 参见

- {{Jref java.util.stream.Collector#of}} —— 构造收集器时传入特性
- {{Jref java.util.stream.Collector#finisher}} —— 是否带 `IDENTITY_FINISH` 决定它能否省略
- [`Collector`](../index.md) —— 这个接口的全部成员
