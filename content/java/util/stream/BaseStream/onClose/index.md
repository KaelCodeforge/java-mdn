---
title: onClose()
compat: java.util.stream.BaseStream#onClose
---

# onClose()

```java
public abstract S onClose(Runnable closeHandler)
```

## 描述

`BaseStream` 的 **`onClose(Runnable)`** 返回一条等价的流，并给它额外注册一个关闭处理器：当流上调用 [`close()`](../close/index.md) 时，这些处理器按注册顺序执行。

这是**中间操作**，可以链式调用多次来叠加多个处理器。处理器按添加顺序依次执行；即使前面的处理器抛出异常，后面的处理器也全部会运行。如果某个处理器抛出异常，第一个异常会转交给 `close()` 的调用方，其余异常作为 suppressed 附加在它上面（如果后续异常与第一个是同一个异常对象，则不重复附加，因为异常不能抑制自己）。规范允许本方法返回流自身。

最常用的场景是把流放进 try-with-resources，离开代码块时自动调用 `close()`，从而保证清理动作一定执行。

## 参数

<dl class="api-list">
<dt><code>closeHandler</code></dt>
<dd>流关闭时要执行的任务，类型为 <code>Runnable</code>。多个处理器按注册顺序运行。</dd>
</dl>

## 返回值

返回 `S`（具体流类型），即带有该关闭处理器的等价流。返回值可能就是这个流对象本身，因此不要依赖「每次调用都产生新对象」的身份判断。处理器只在流真正关闭时运行。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 关闭流时某个处理器抛出异常 | 第一个抛出的异常由 `close()` 转交给调用方，其余异常作为 suppressed 附加 |

## 示例

**多个处理器按注册顺序执行**

<!-- doctest java/util/stream/BaseStream/BaseStreamJob080.java#onClose-order -->
```java
List<String> order = new ArrayList<String>();
Stream<String> piped = Stream.of("a")
        .onClose(() -> order.add("first"))
        .onClose(() -> order.add("second"));
piped.close();
System.out.println("处理器按注册顺序执行 = " + order);
// => 处理器按注册顺序执行 = [first, second]
```
<!-- /doctest -->

先注册的 `first` 先执行，后注册的 `second` 后执行。

**配合 try-with-resources 自动关闭**

<!-- doctest java/util/stream/BaseStream/BaseStreamJob080.java#onClose-try-with-resources -->
```java
List<String> auto = new ArrayList<String>();
try (Stream<String> inBlock = Stream.of("a", "b").onClose(() -> auto.add("closed"))) {
    System.out.println("count = " + inBlock.count());
// => count = 2
}
System.out.println("离开 try 块自动关闭 = " + auto);
// => 离开 try 块自动关闭 = [closed]
```
<!-- /doctest -->

离开 try 块时流会自动关闭，注册的清理任务无需手动调用 `close()` 就会执行。

**处理器抛异常时全部执行并逐级转交**

<!-- doctest java/util/stream/BaseStream/BaseStreamJob080.java#onClose-exception -->
```java
List<String> allRan = new ArrayList<String>();
Stream<String> boom = Stream.of("a")
        .onClose(() -> {
            allRan.add("first-ran");
            throw new IllegalArgumentException("first failed");
        })
        .onClose(() -> {
            allRan.add("second-ran");
            throw new IllegalStateException("second failed");
        });
try {
    boom.close();
} catch (RuntimeException e) {
    System.out.println("所有处理器都执行了 = " + allRan);
// => 所有处理器都执行了 = [first-ran, second-ran]
    System.out.println("抛给调用方的是第一个 = " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 抛给调用方的是第一个 = IllegalArgumentException: first failed
    System.out.println("其余作为 suppressed = " + e.getSuppressed()[0]);
// => 其余作为 suppressed = java.lang.IllegalStateException: second failed
}
```
<!-- /doctest -->

两个处理器都运行了；`close()` 抛出的是第一个处理器抛出的 `IllegalArgumentException`，第二个 `IllegalStateException` 作为 suppressed 挂在它上面。

## 版本兼容性

{{Compat java.util.stream.BaseStream#onClose}}

## 参见

- {{Jref java.util.stream.BaseStream#close}} —— 触发所有关闭处理器
- {{Jref java.util.stream.BaseStream#unordered}} —— 另一个可链式调用的中间操作
- [`BaseStream`](../index.md) —— 这个类型的全部成员
