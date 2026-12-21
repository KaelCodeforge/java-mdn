---
title: toArray()
compat: java.util.stream.Stream#toArray
---

# toArray()

```java
public abstract Object[] toArray()
public abstract A[] toArray(java.util.function.IntFunction<A[]> generator)
```

## 描述

`Stream` 的 **`toArray`** 是终结操作，把流中的元素收集到一个新数组里：无参重载返回 `Object[]`，带 `generator` 的重载按指定类型分配数组（例如 `String[]::new`）并返回 `A[]`。

无参重载不需要知道元素类型，得到的是 `Object[]`，元素本身仍是原来的运行时类型。如果需要具体类型的数组，用带生成器的重载：生成器接收数组长度、返回该长度的新数组，通常直接写数组构造器引用如 `Person[]::new`；除了最终结果，管道内部在并行分区或扩容时也可能会调用它分配额外数组。

数组与流不共享内部存储，调用方可自由修改。两者都消费掉原流，不返回原流。

## 参数

<dl class="api-list">
<dt><code>generator</code></dt>
<dd>带生成器的重载使用，接收目标数组长度并返回该长度新数组的函数（<code>IntFunction&lt;A[]&gt;</code>），通常写成 <code>String[]::new</code> 这样的数组构造器引用。</dd>
</dl>

## 返回值

两条重载都返回一个**新分配的数组**，按流中遭遇顺序包含全部元素；流为空时返回长度为 0 的数组：无参重载返回 `Object[0]`，带生成器重载返回由 `generator` 创建的对应类型空数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 带生成器重载中，生成器返回的数组运行时类型不是流中每个元素运行时类型的父类型（元素放不进该数组） | `ArrayStoreException` |

## 示例

**无参重载：得到 `Object[]`**

<!-- doctest java/util/stream/Stream/StreamJob034.java#toArray-basic -->
```java
Object[] objects = Stream.of("a", "b", "c").toArray();
System.out.println("长度 -> " + objects.length);
// => 长度 -> 3
System.out.println("内容 -> " + Arrays.toString(objects));
// => 内容 -> [a, b, c]
System.out.println("元素类型 -> " + objects[0].getClass().getName());
// => 元素类型 -> java.lang.String
```
<!-- /doctest -->

**带生成器重载：得到具体类型的数组**

<!-- doctest java/util/stream/Stream/StreamJob034.java#toArray-generator -->
```java
String[] strings = Stream.of("a", "b", "c").toArray(String[]::new);
System.out.println("类型 -> " + strings.getClass().getName());
// => 类型 -> [Ljava.lang.String;
System.out.println("内容 -> " + Arrays.toString(strings));
// => 内容 -> [a, b, c]
Integer[] empty = Stream.<Integer>empty().toArray(Integer[]::new);
System.out.println("空流长度 -> " + empty.length);
// => 空流长度 -> 0
try {
    Stream.of("a", 1, true).toArray(Integer[]::new);
} catch (ArrayStoreException ex) {
    System.out.println("元素类型不兼容 -> " + ex.getClass().getName());
// => 元素类型不兼容 -> java.lang.ArrayStoreException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#toArray, java.util.stream.Stream#toArray-IntFunction}}

## 参见

- {{Jref java.util.stream.Stream#collect-CollectorsuperT-T-R}}：收集到集合等容器
- {{Jref java.util.stream.Stream#forEach}}：逐个消费元素
- [`Stream`](../index.md)：这个类型的全部成员
