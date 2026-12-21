---
title: iterator()
compat: java.lang.Iterable#iterator
---

# iterator()

```java
public abstract Iterator<T> iterator()
```

## 描述

`Iterable` 的 **`iterator`** 是接口唯一的抽象方法，返回一个遍历本对象元素的迭代器（`Iterator<T>`）。for-each 循环和接口默认的 `forEach` 都依赖它。

实现 `Iterable` 时必须实现这个方法。返回的迭代器通过 `hasNext()` 判断是否还有元素、用 `next()` 取出下一个元素；如果 `hasNext()` 为 `false` 还继续调用 `next()`，会抛出 `NoSuchElementException`。迭代器按什么顺序返回元素由具体实现决定，接口本身不规定顺序。

每次调用 `iterator()` 都返回一个迭代器对象。集合类通常每次返回一个新的、从头开始的迭代器，因此可以重复遍历：先手动取一个 `iterator()` 读一个元素，再用 for-each 从头遍历，两者互不影响。但接口规范只要求返回一个遍历元素的 `Iterator`，是否共享状态由实现决定。返回的迭代器可以选择性支持 `remove()`；不支持时调用会抛 `UnsupportedOperationException`。

## 返回值

返回类型是 `Iterator<T>`，指向本 `Iterable` 的元素。遍历顺序、每次调用是否返回新的独立迭代器、是否支持 `remove`，都由具体实现决定；接口本身只规定它返回一个可用于逐个访问元素的 `Iterator`。

## 示例

**用 while + hasNext/next 手动遍历**

<!-- doctest java/lang/Iterable/IterableJob092.java#iterator-manual -->
```java
class Range implements Iterable<Integer> {
    private final int from;
    private final int to;

    Range(int from, int to) {
        this.from = from;
        this.to = to;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            private int current = from;

            @Override
            public boolean hasNext() {
                return current < to;
            }

            @Override
            public Integer next() {
                return current++;
            }
        };
    }
}
Iterator<Integer> it = new Range(1, 4).iterator();
while (it.hasNext()) {
    System.out.println("next() = " + it.next());
// => next() = 1
// => next() = 2
// => next() = 3
}
```
<!-- /doctest -->

**for-each 与 iterator() 的关系**

<!-- doctest java/lang/Iterable/IterableJob092.java#iterator-for-each -->
```java
Iterable<String> words = Arrays.asList("alpha", "beta");
Iterator<String> iterator = words.iterator();
System.out.println("hasNext() = " + iterator.hasNext() + ", next() = " + iterator.next());
// => hasNext() = true, next() = alpha
StringBuilder all = new StringBuilder();
for (String word : words) {
    all.append('[').append(word).append(']');
}
System.out.println("for-each 遍历结果: " + all);
// => for-each 遍历结果: [alpha][beta]
```
<!-- /doctest -->

**集合实现每次调用返回独立迭代器**

<!-- doctest java/lang/Iterable/IterableJob092.java#iterator-independent -->
```java
List<String> list = Arrays.asList("x", "y");
Iterator<String> first = list.iterator();
Iterator<String> second = list.iterator();
System.out.println("first.next() = " + first.next());
// => first.next() = x
System.out.println("second.next() = " + second.next());
// => second.next() = x
System.out.println("两次调用返回不同迭代器: " + (first != second));
// => 两次调用返回不同迭代器: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Iterable#iterator}}

## 参见

- {{Jref java.lang.Iterable#forEach}}：基于迭代器的默认遍历方法
- {{Jref java.lang.Iterable#spliterator}}：默认实现用 `iterator()` 构造 Spliterator
- [`Iterable`](../index.md)：这个类型的全部成员
