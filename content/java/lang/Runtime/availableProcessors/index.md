---
title: availableProcessors()
compat: java.lang.Runtime#availableProcessors
---

# availableProcessors()

```java
public int availableProcessors()
```

## 描述

`Runtime` 的 **`availableProcessors()`** 返回 Java 虚拟机可用的处理器数量，常用于按硬件并行度决定线程池大小或并行任务拆分。

返回的是 JVM 认为可供使用的处理器数目（例如受容器配额或处理器亲和性影响时不一定等于机器的物理核数），**永远不会小于 1**。在一次虚拟机运行期间这个值可能变化，对处理器数量敏感的应用应该偶尔重新查询它，并相应调整资源使用。

## 返回值

返回 `int`，即可供虚拟机使用的最大处理器数量，至少为 `1`。

## 示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#availableProcessors-basic -->
```java
int processors = Runtime.getRuntime().availableProcessors();
System.out.println("availableProcessors() >= 1 -> " + (processors >= 1));
// => availableProcessors() >= 1 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#availableProcessors}}

## 参见

- {{Jref java.lang.Runtime#freeMemory}}：查询可用内存
- {{Jref java.lang.Runtime#maxMemory}}：查询最大可用内存
- [`Runtime`](../index.md)：这个类型的全部成员
