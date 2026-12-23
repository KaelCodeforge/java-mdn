---
title: Gatherers
compat: java.util.stream.Gatherers
---

# Gatherers

**`Gatherers`** 是 `Gatherer` 的内置实现集合，提供窗口、折叠、前缀扫描与并发映射等常用的中间操作。

## 描述

```java
public final class Gatherers
```

`Gatherers` 是只含静态工厂的最终类，每个方法返回一个可直接传给 `Stream.gather(Gatherer)` 的 `Gatherer`：

| 方法 | 作用 |
|---|---|
| {{Jref java.util.stream.Gatherers#windowFixed}} | 把元素按固定大小切成**互不重叠**的窗口，每个窗口是一个列表；最后一个窗口可能不足指定大小 |
| {{Jref java.util.stream.Gatherers#windowSliding}} | 把元素切成**滑动**窗口：每个后续窗口去掉最旧的一个元素、加入下一个元素；流长度小于窗口大小时只产生一个包含全部元素的窗口 |
| {{Jref java.util.stream.Gatherers#fold}} | 按顺序**折叠**全部元素，只产生一个结果；适用于无法写合并函数或本质上依赖顺序的归约 |
| {{Jref java.util.stream.Gatherers#scan}} | **前缀扫描**：从初始值出发，每处理一个元素就应用一次累积函数并把当前结果发送到下游 |
| {{Jref java.util.stream.Gatherers#mapConcurrent}} | 用**虚拟线程**以限定的最大并发度并发地对元素应用映射函数，并保持流的顺序 |

### 窗口

`windowFixed` 与 `windowSliding` 产出的每个窗口都是**不可变列表**，调用任何修改方法都会抛出 `UnsupportedOperationException`；实现类型与可序列化性没有保证。流为空时不产生任何窗口。窗口大小为参数，小于 `1` 时抛出 `IllegalArgumentException`。

```java
// 结果：[[1, 2, 3], [4, 5, 6], [7, 8]]
Stream.of(1, 2, 3, 4, 5, 6, 7, 8).gather(Gatherers.windowFixed(3)).toList();

// 结果：[[1, 2], [2, 3], [3, 4], [4, 5], [5, 6], [6, 7], [7, 8]]
Stream.of(1, 2, 3, 4, 5, 6, 7, 8).gather(Gatherers.windowSliding(2)).toList();
```

出于效率考虑，窗口可能被连续且急切地分配：对短流使用很大的窗口大小，会在该操作求值期间占用过多内存。

### 折叠与前缀扫描

`fold(initial, folder)` 的 `initial` 是折叠的单位元（`Supplier` 延迟给出），`folder` 是 `(累积值, 元素) -> 新累积值`。如果没有异常，它只会产生**一个**元素，相当于依赖顺序的 `reduce`。

`scan(initial, scanner)` 使用同一组参数，但每处理一个元素就输出一次当前累积值：

```java
// 结果：["1", "12", "123", ..., "123456789"]
Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9)
    .gather(Gatherers.scan(() -> "", (string, number) -> string + number))
    .toList();
```

### 并发映射

`mapConcurrent(maxConcurrency, mapper)` 用虚拟线程并发执行 `mapper` 并保持流的顺序；`maxConcurrency` 小于 `1` 时抛出 `IllegalArgumentException`，`mapper` 为 `null` 时抛出 `NullPointerException`。当下游不再接收元素时，进行中的任务会被尽力取消；若某个函数异常完成，异常会以 `RuntimeException` 的形式重新抛出，随后取消剩余任务。

{{Members java.util.stream.Gatherers}}

## 版本兼容性

{{Compat java.util.stream.Gatherers}}

{{MemberCompat java.util.stream.Gatherers}}

## 参见

- [`java.util.stream`](../index.md) —— 本包全部类型
- [`Gatherer`](../Gatherer/index.md) —— 自定义 gathering 操作的接口
- [`Collectors`](../Collectors/index.md) —— 终结操作一侧的现成归约
