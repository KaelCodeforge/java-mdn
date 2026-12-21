---
title: walk()
compat: java.lang.StackWalker#walk
---

# walk()

```java
public T walk(java.util.function.Function<? super java.util.stream.Stream<java.lang.StackWalker.StackFrame>, ? extends T> function)
```

## 描述

为当前线程打开一个 `StackFrame` 顺序流，把给定函数应用到这个流上并返回函数的结果。遍历从栈顶开始，而栈顶的第一帧就是调用 `walk` 的那个方法。

`walk` 返回时流会被关闭；如果之后试图复用这条已关闭的流，会抛出 `IllegalStateException`。流上的并行执行是关闭的，流水线只在当前线程中执行。

之所以接收一个函数而不是直接把流交给调用方，是因为虚拟机可以重排线程的控制栈（例如反优化）；把访问限定在回调内，才能保证看到的是一个稳定的栈视图。回调里可以随意使用流的操作，例如跳过某些包、只取前十帧：

```java
List<StackFrame> frames = StackWalker.getInstance().walk(s ->
        s.dropWhile(f -> f.getClassName().startsWith("com.foo."))
         .limit(10)
         .collect(Collectors.toList()));
```

## 参数

<dl class="api-list">
<dt><code>function</code></dt>
<dd>接收栈帧流并返回结果的函数。流只在本次调用期间有效，不要把它保存到回调之外；函数为 <code>null</code> 时抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回把 `function` 应用到当前线程的 `StackFrame` 流之后得到的结果，类型为 `T`。`function` 返回什么就原样返回什么；如果 `function` 返回 `null`，`walk` 也返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 在 `function` 返回之后复用那条已关闭的流 | `IllegalStateException` |
| `function` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/StackWalker/StackWalkerBasics.java#walk -->
```java
int depth = StackWalker.getInstance().walk(stream -> (int) stream.count());
System.out.println("在 main 中直接调用时只有 1 帧以上: " + (depth >= 1));
// => 在 main 中直接调用时只有 1 帧以上: true
List<String> firstTwo = outerWalk().subList(0, 2);
System.out.println("只看前两帧: " + firstTwo);
// => 只看前两帧: [StackWalkerBasics.innerWalk, StackWalkerBasics.outerWalk]
AtomicReference<Stream<StackFrame>> leaked = new AtomicReference<>();
StackWalker.getInstance().walk(stream -> {
    leaked.set(stream);
    return null;
});
try {
    leaked.get().count();
} catch (IllegalStateException e) {
    System.out.println("复用已关闭的流: " + e.getClass().getSimpleName());
// => 复用已关闭的流: IllegalStateException
}
```
<!-- /doctest -->

`stream.count()` 说明当前线程至少有一帧；借助 `outerWalk()` 里的嵌套调用，流的前两帧从深到浅是 `innerWalk` 和 `outerWalk`。把流保存到 `walk` 外面再调用 `count()`，因为流已经关闭，得到的是 `IllegalStateException`。

## 版本兼容性

{{Compat java.lang.StackWalker#walk}}

## 参见

- {{Jref java.lang.StackWalker#forEach}} —— 只逐帧执行动作、不需要结果时的简化写法
- {{Jref java.lang.StackWalker#getInstance}} —— 创建带选项的遍历器
- [`StackFrame`](../StackFrame/index.md) —— 流里的元素类型
- [`StackWalker`](../index.md) —— 这个类型的全部成员
