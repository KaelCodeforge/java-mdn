---
title: Collectors
compat: java.util.stream.Collectors
---

# Collectors

**`Collectors`** 是 `Collector` 的静态工厂集合，把常见的可变归约操作预设成现成的收集器：收集到集合、拼接字符串、计数、求和与求平均、汇总统计、分组、分区、映射与归约都在这里，通常作为 `Stream.collect(...)` 的参数使用。

## 描述

```java
public final class Collectors
```

`Collectors` 是 `Collector` 的实现集合，提供执行各种有用归约操作的收集器，例如把元素累积到集合中、按各种条件汇总元素等。

`Collector` 描述“怎样把元素累积进一个可变容器，以及最后怎样把容器变成结果”。手写一个 `Collector` 要同时实现 supplier、accumulator、combiner、finisher 四部分；`Collectors` 把最常用的那些提前实现好了，所以绝大多数场景只需要一行：

```java
List<String> names = people.stream()
        .map(Person::getName)
        .collect(Collectors.toList());
```

它是 `final` 类、构造器私有，全部是静态方法，只用来生产收集器实例，本身不持有数据。按用途可以把这些工厂分成几类：

| 用途 | 收集器 | 结果 |
|---|---|---|
| 收集到集合 | {{Jref java.util.stream.Collectors#toList}} | `List<T>`，按遇到顺序 |
| | {{Jref java.util.stream.Collectors#toCollection}} | 由工厂决定的 `Collection`（如 `TreeSet`） |
| | {{Jref java.util.stream.Collectors#toConcurrentMap}} | `ConcurrentMap<K, U>`，并发、无序 |
| 拼接字符串 | {{Jref java.util.stream.Collectors#joining}} | 把 `CharSequence` 连成 `String`，可加分隔符和前后缀 |
| 计数与极值 | {{Jref java.util.stream.Collectors#counting}} | 元素个数，类型为 `Long` |
| | {{Jref java.util.stream.Collectors#maxBy}} / {{Jref java.util.stream.Collectors#minBy}} | 按比较器选出最大/最小元素，`Optional<T>` |
| 求和与平均 | {{Jref java.util.stream.Collectors#summingInt}} / `summingLong` / {{Jref java.util.stream.Collectors#summingDouble}} | 映射后的总和 |
| | {{Jref java.util.stream.Collectors#averagingInt}} / `averagingLong` / {{Jref java.util.stream.Collectors#averagingDouble}} | 映射后的算术平均，`Double` |
| 汇总统计 | {{Jref java.util.stream.Collectors#summarizingInt}} / `summarizingLong` / {{Jref java.util.stream.Collectors#summarizingDouble}} | 个数、总和、最小、最大、平均 |
| 分组与分区 | {{Jref java.util.stream.Collectors#groupingBy}} | 按分类函数分成 `Map<K, List<T>>` 或 `Map<K, D>` |
| | {{Jref java.util.stream.Collectors#groupingByConcurrent}} | 并发、无序的分组，结果为 `ConcurrentMap` |
| | {{Jref java.util.stream.Collectors#partitioningBy}} | 按谓词分成 `true` / `false` 两个分区 |
| 适配与归约 | {{Jref java.util.stream.Collectors#mapping}} | 先把元素映射后再交给下游收集器 |
| | {{Jref java.util.stream.Collectors#collectingAndThen}} | 收集完成后对结果再做一次变换 |
| | {{Jref java.util.stream.Collectors#reducing}} | 用 `BinaryOperator` 做自定义归约 |

**组合是 `Collectors` 最核心的用法。** 分组、分区、映射、过滤这类“结构型”收集器都可以接收另一个收集器作为下游：外层决定怎么分桶，下游决定每个桶怎么归约。例如按部门分组后统计每组的工资总和，就是 `groupingBy(部门, summingInt(工资))`；按部门分组后收集每个人的姓名，就是 `groupingBy(部门, mapping(姓名, toList()))`。同样，`mapping` 也可以套在 `mapping` 或 `collectingAndThen` 里面，组合出更复杂的多级归约。

几个写代码时容易忽略的约定：

- **`counting` 的结果是 `Long`**，不是 `Integer`；需要 `int` 时用 `collectingAndThen(counting(), Long::intValue)` 转换。
- **`toList` 不保证返回哪种 `List`**，也不保证可变性和线程安全；需要具体类型（有序集合、双端队列等）时用 {{Jref java.util.stream.Collectors#toCollection}} 指定工厂。
- **分组时分类函数不能返回 `null`**，否则会抛 `NullPointerException`。
- **`groupingBy` 与 `groupingByConcurrent` 的选择**：前者不并发，并行流会合并各分片映射，但结果顺序可控；后者并发写入同一个映射，结果无序。
- **`partitioningBy` 的结果永远同时含 `true` 和 `false` 两个键**，某个分区为空时值是对应的空容器。
- **只对单条流做简单归约时**不必绕道收集器，直接用 `Stream.reduce`、`Stream.count`、`Stream.max` 更直接；`reducing`、`counting`、`maxBy` 这类收集器的价值在于作为分组或分区的下游。

下面用一个员工列表演示最常用的几个收集器：

<!-- doctest java/util/stream/Collectors/CollectorsJob045Overview.java#overview-collect -->
```java
List<String> names = employees.stream()
        .map(e -> e.name)
        .collect(Collectors.toList());
System.out.println("收集名字 = " + names);
// => 收集名字 = [张三, 李四, 王五, 赵六, 钱七]

Set<String> sortedDepartments = employees.stream()
        .map(e -> e.department)
        .collect(Collectors.toCollection(TreeSet::new));
System.out.println("部门集合 = " + sortedDepartments);
// => 部门集合 = [产品, 研发, 运营]

String joined = employees.stream()
        .map(e -> e.name)
        .collect(Collectors.joining(", ", "[", "]"));
System.out.println("拼接名字 = " + joined);
// => 拼接名字 = [张三, 李四, 王五, 赵六, 钱七]

int totalSalary = employees.stream()
        .collect(Collectors.summingInt(e -> e.salary));
System.out.println("工资总和 = " + totalSalary);
// => 工资总和 = 90000

Map<String, List<Employee>> byDepartment = employees.stream()
        .collect(Collectors.groupingBy(e -> e.department, TreeMap::new, Collectors.toList()));
System.out.println("按部门分组 = " + byDepartment.keySet()
        + "，研发人数 = " + byDepartment.get("研发").size());
// => 按部门分组 = [产品, 研发, 运营]，研发人数 = 2

Map<String, Integer> salaryByDepartment = employees.stream()
        .collect(Collectors.groupingBy(e -> e.department, TreeMap::new,
                Collectors.summingInt(e -> e.salary)));
System.out.println("按部门统计工资 = " + salaryByDepartment);
// => 按部门统计工资 = {产品=33000, 研发=45000, 运营=12000}

Map<Boolean, List<String>> highSalary = employees.stream()
        .collect(Collectors.partitioningBy(e -> e.salary >= 20000,
                Collectors.mapping(e -> e.name, Collectors.toList())));
System.out.println("高薪 = " + highSalary.get(true) + "，其余 = " + highSalary.get(false));
// => 高薪 = [张三, 李四]，其余 = [王五, 赵六, 钱七]
```
<!-- /doctest -->

汇总统计与平均值同样可以放进分组下游：

<!-- doctest java/util/stream/Collectors/CollectorsJob045Overview.java#overview-summarize -->
```java
Map<String, Double> avgSalaryByDepartment = employees.stream()
        .collect(Collectors.groupingBy(e -> e.department, TreeMap::new,
                Collectors.averagingInt(e -> e.salary)));
System.out.println("按部门平均工资 = " + avgSalaryByDepartment);
// => 按部门平均工资 = {产品=16500.0, 研发=22500.0, 运营=12000.0}
System.out.println("工资统计 = " + employees.stream()
        .collect(Collectors.summarizingInt(e -> e.salary)));
// => 工资统计 = IntSummaryStatistics{count=5, sum=90000, min=12000, average=18000.000000, max=25000}
```
<!-- /doctest -->

{{Members java.util.stream.Collectors}}

## 版本兼容性

{{Compat java.util.stream.Collectors}}

{{MemberCompat java.util.stream.Collectors}}

## 参见

- {{Jref java.util.stream.Collectors#toList}}：最常用的收集器
- {{Jref java.util.stream.Collectors#groupingBy}}：按分类函数分组
- {{Jref java.util.stream.Collectors#joining}}：把字符串拼成一个结果
- [`Collector`](../Collector/index.md)：自定义收集器要实现的接口
- [`Stream`](../Stream/index.md)：`collect` 方法的调用方
