---
title: characteristics()
compat: java.util.stream.Collector#characteristics
---

# characteristics()

```java
public abstract Set<Collector.Characteristics> characteristics()
```

## 描述

`Collector` 的 **`characteristics()`** 返回该收集器声明的特性集合，用来告诉 `Stream.collect`：归约能否并行合并、是否与顺序无关、是否可以直接用容器充当最终结果。

常见取值来自 `Collector.Characteristics` 枚举：`CONCURRENT`（结果容器可被多个线程对同一个容器并发累加）、`UNORDERED`（不承诺保留输入元素的遇到顺序）、`IDENTITY_FINISH`（收尾函数是恒等变换，可省略，此时累加类型 `A` 必须能无检查地转换成结果类型 `R`）。

## 返回值

返回一个 `Set<Collector.Characteristics>`，表示该收集器声明的特性，可能为空。接口约定这个集合应当是**不可变**的，调用方不应尝试修改它（修改会抛 `UnsupportedOperationException`）。

## 示例

**查看内置收集器声明的特性**

<!-- doctest java/util/stream/Collector/CollectorExtra.java#characteristics-basic -->
```java
Collector<String, ?, List<String>> toListCollector = Collectors.toList();
Set<Collector.Characteristics> toListChars = toListCollector.characteristics();
System.out.println("toList 含 IDENTITY_FINISH -> " + toListChars.contains(Collector.Characteristics.IDENTITY_FINISH));
// => toList 含 IDENTITY_FINISH -> true
System.out.println("toList 含 UNORDERED -> " + toListChars.contains(Collector.Characteristics.UNORDERED));
// => toList 含 UNORDERED -> false
System.out.println("toList 含 CONCURRENT -> " + toListChars.contains(Collector.Characteristics.CONCURRENT));
// => toList 含 CONCURRENT -> false
System.out.println("toList 特性个数 -> " + toListChars.size());
// => toList 特性个数 -> 1
Collector<String, ?, Set<String>> toSetCollector = Collectors.toSet();
System.out.println("toSet 含 UNORDERED -> " + toSetCollector.characteristics().contains(Collector.Characteristics.UNORDERED));
// => toSet 含 UNORDERED -> true
System.out.println("toSet 含 IDENTITY_FINISH -> " + toSetCollector.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH));
// => toSet 含 IDENTITY_FINISH -> true
```
<!-- /doctest -->

**自定义收集器时指定特性**

<!-- doctest java/util/stream/Collector/CollectorExtra.java#characteristics-custom -->
```java
Collector<String, StringBuilder, String> custom = Collector.of(
        StringBuilder::new,
        StringBuilder::append,
        StringBuilder::append,
        StringBuilder::toString,
        Collector.Characteristics.UNORDERED,
        Collector.Characteristics.IDENTITY_FINISH);
System.out.println("自定义含 UNORDERED -> " + custom.characteristics().contains(Collector.Characteristics.UNORDERED));
// => 自定义含 UNORDERED -> true
System.out.println("自定义含 IDENTITY_FINISH -> " + custom.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH));
// => 自定义含 IDENTITY_FINISH -> true
System.out.println("自定义特性个数 -> " + custom.characteristics().size());
// => 自定义特性个数 -> 2
```
<!-- /doctest -->

**没有特性的收集器与不可修改性**

<!-- doctest java/util/stream/Collector/CollectorExtra.java#characteristics-join -->
```java
Collector<CharSequence, ?, String> joining = Collectors.joining(",", "[", "]");
System.out.println("joining 含 IDENTITY_FINISH -> " + joining.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH));
// => joining 含 IDENTITY_FINISH -> false
System.out.println("joining 特性为空 -> " + joining.characteristics().isEmpty());
// => joining 特性为空 -> true
```
<!-- /doctest -->

`Collectors.joining` 使用 `StringJoiner` 并带有收尾转换，因此不声明 `IDENTITY_FINISH`，特性集合为空。

<!-- doctest java/util/stream/Collector/CollectorExtra.java#characteristics-unmodifiable -->
```java
try {
    toListChars.add(Collector.Characteristics.CONCURRENT);
} catch (UnsupportedOperationException e) {
    System.out.println("characteristics() 不可修改 -> " + e.getClass().getSimpleName());
// => characteristics() 不可修改 -> UnsupportedOperationException
}
System.out.println("toList 仍不含 CONCURRENT -> " + !toListChars.contains(Collector.Characteristics.CONCURRENT));
// => toList 仍不含 CONCURRENT -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collector#characteristics}}

## 参见

- {{Jref java.util.stream.Collector#Characteristics}}：特性枚举的各个常量
- {{Jref java.util.stream.Collector#of}}：通过工厂方法构造自定义收集器
- {{Jref java.util.stream.Collectors#toList}}：典型的 `IDENTITY_FINISH` 收集器
- [`Collector`](../index.md) —— 这个接口的全部成员
