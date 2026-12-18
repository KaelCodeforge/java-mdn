---
title: BiConsumer
compat: java.util.function.BiConsumer
---

# BiConsumer

**`BiConsumer<T, U>`** 是接收两个参数、不返回结果的函数式接口：它把「对两个输入做点有副作用的事」表示成一个对象，是 `Consumer` 的双参数特化版本。

## 描述

`BiConsumer<T, U>` 表示一个接受两个输入参数、不返回结果的操作，是 `Consumer` 的二元特化。与大多数其他函数式接口不同，`BiConsumer` 预期通过**副作用**来工作：它通常不产出值，而是修改外部状态、打印、记录或写入某个容器。

```java
public interface BiConsumer<T, U>
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.BiConsumer#accept}}，调用它就是对给定的两个参数执行一次操作。类型参数 `T` 是操作的第一个参数类型，`U` 是第二个参数类型。因为只有一个抽象方法，可以直接用 lambda 表达式或方法引用创建实例，例如 `BiConsumer<String, Integer> record = (key, count) -> log.add(key + "=" + count);`。`Map.forEach` 接收的正是 `BiConsumer`：遍历映射时把每个键和值一起交给它。

除了抽象方法，接口还提供一个默认方法用于串联：

| 成员 | 含义 |
|---|---|
| {{Jref java.util.function.BiConsumer#accept}} | 对两个参数执行一次操作，没有返回值 |
| {{Jref java.util.function.BiConsumer#andThen}} | 返回新的 `BiConsumer`，先执行自己，再把同一对参数交给传入的 `BiConsumer` |

`andThen` 返回的是**新的**组合对象，不会修改原对象；传入的 `BiConsumer` 为 `null` 时，调用 `andThen` 当场抛出 `NullPointerException`。

## 示例

<!-- doctest java/util/function/BiConsumer/BiConsumerJob096.java#class-basics -->
```java
Map<String, Integer> scores = new LinkedHashMap<String, Integer>();
scores.put("alice", 90);
scores.put("bob", 85);
List<String> printed = new ArrayList<String>();
BiConsumer<String, Integer> printer = (name, score) -> printed.add(name + "=" + score);
scores.forEach(printer);
System.out.println("forEach 结果: " + printed);
// => forEach 结果: [alice=90, bob=85]
System.out.println("printer 是 BiConsumer 实例: " + (printer instanceof BiConsumer));
// => printer 是 BiConsumer 实例: true
```
<!-- /doctest -->

把统计逻辑写成 `BiConsumer` 后，可以反复对不同的「映射 + 词」组合调用 `accept`：

<!-- doctest java/util/function/BiConsumer/BiConsumerJob096.java#accept-side-effect -->
```java
Map<String, Integer> counts = new LinkedHashMap<String, Integer>();
BiConsumer<Map<String, Integer>, String> countWord = (map, word) -> map.merge(word, 1, Integer::sum);
for (String word : new String[] {"a", "b", "a", "c", "a"}) {
    countWord.accept(counts, word);
}
System.out.println("统计结果: " + counts);
// => 统计结果: {a=3, b=1, c=1}
```
<!-- /doctest -->

{{Members java.util.function.BiConsumer}}

## 版本兼容性

{{Compat java.util.function.BiConsumer}}

{{MemberCompat java.util.function.BiConsumer}}

## 参见

- [`Consumer`](../Consumer/index.md) —— 只接收一个参数的消费型接口
- [`BiFunction`](../BiFunction/index.md) —— 接收两个参数并返回结果的函数
- [`BiPredicate`](../BiPredicate/index.md) —— 接收两个参数并返回 `boolean` 的谓词
- [`Function`](../Function/index.md) —— 接收一个参数并返回结果的函数
- [`java.util`](../../index.md) —— 上层包 `java.util`
