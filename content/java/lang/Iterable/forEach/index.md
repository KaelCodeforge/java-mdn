---
title: forEach()
compat: java.lang.Iterable#forEach
---

# forEach()

```java
public void forEach(java.util.function.Consumer<? super T> action)
```

## 描述

`Iterable` 的 **`forEach`** 默认方法对每个元素执行给定的操作，直到所有元素都处理完，或操作抛出异常为止。

默认实现等价于对自身做一次 for-each 并逐个调用 `action.accept(t)`：

```java
for (T t : this)
    action.accept(t);
```

因此，除非实现类另有规定，元素按迭代顺序传给 `action`；如果迭代顺序有定义，动作就按这个顺序执行。`action` 抛出的异常会原样传给调用方，并在抛出的元素处中止后续遍历。默认实现在开始遍历前先检查 `action` 是否为 `null`，所以即使 `Iterable` 为空，传入 `null` 也会抛出 `NullPointerException`。实现类可以重写它以提供更高效的遍历（例如按下标循环），但应保持相同的语义。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对每个元素执行的操作，类型为 <code>Consumer&lt;? super T&gt;</code>：接收单个元素、不返回值，通常用 lambda 或方法引用传入；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |
| `action` 自身抛出异常 | 原样传给调用方，遍历在抛出元素处中止 |

## 示例

**遍历列表，按顺序处理每个元素**

<!-- doctest java/lang/Iterable/IterableJob092.java#forEach-basic -->
```java
List<String> fruits = Arrays.asList("apple", "banana", "cherry");
fruits.forEach(fruit -> System.out.println("元素: " + fruit));
// => 元素: apple
// => 元素: banana
// => 元素: cherry
```
<!-- /doctest -->

**执行顺序取决于迭代顺序**

<!-- doctest java/lang/Iterable/IterableJob092.java#forEach-order -->
```java
Set<String> sorted = new TreeSet<String>(Arrays.asList("banana", "apple", "cherry"));
sorted.forEach(item -> System.out.println("按迭代顺序处理: " + item));
// => 按迭代顺序处理: apple
// => 按迭代顺序处理: banana
// => 按迭代顺序处理: cherry
```
<!-- /doctest -->

**action 为 null 时抛 NullPointerException，空集合也一样**

<!-- doctest java/lang/Iterable/IterableJob092.java#forEach-null -->
```java
List<String> empty = Collections.<String>emptyList();
try {
    empty.forEach(null);
} catch (NullPointerException e) {
    System.out.println("空集合传入 null action 也抛 -> " + e.getClass().getSimpleName());
// => 空集合传入 null action 也抛 -> NullPointerException
}
try {
    Arrays.asList("a", "b").forEach(null);
} catch (NullPointerException e) {
    System.out.println("非空集合传入 null action 同样抛 -> " + e.getClass().getSimpleName());
// => 非空集合传入 null action 同样抛 -> NullPointerException
}
```
<!-- /doctest -->

**action 抛出的异常原样传播并提前结束遍历**

<!-- doctest java/lang/Iterable/IterableJob092.java#forEach-exception -->
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
List<Integer> visited = new ArrayList<Integer>();
try {
    numbers.forEach(n -> {
        visited.add(n);
        if (n == 3) {
            throw new IllegalStateException("遇到 3 停止");
        }
    });
} catch (IllegalStateException e) {
    System.out.println("动作抛出的异常原样传给调用方: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 动作抛出的异常原样传给调用方: IllegalStateException: 遇到 3 停止
}
System.out.println("异常前已处理的元素: " + visited);
// => 异常前已处理的元素: [1, 2, 3]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Iterable#forEach}}

## 参见

- {{Jref java.lang.Iterable#iterator}}：`forEach` 的默认实现通过它遍历元素
- {{Jref java.lang.Iterable#spliterator}}：并行遍历场景的入口
- [`Iterable`](../index.md)：这个类型的全部成员
