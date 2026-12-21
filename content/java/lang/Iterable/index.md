---
title: Iterable
compat: java.lang.Iterable
---

# Iterable

**`Iterable<T>`** 是实现后即可作为 for-each 循环目标的接口：只要实现它的 `iterator()` 方法，对象就能被增强 `for` 语句和 `forEach` 遍历。

## 语法

```java
public interface Iterable<T>
```

### 类型参数

- `T`：迭代器返回的元素的类型。

## 描述

实现 `Iterable` 接口后，对象就可以作为 `for-each` 循环语句（增强 `for` 语句）的目标。例如，如果 `bag` 是一个 `Iterable<String>`，就可以直接写：

```java
for (String word : bag) {
    System.out.println(word);
}
```

编译器会把 `for (T t : iterable)` 展开为调用 `iterable.iterator()`，再用 `hasNext()` 和 `next()` 逐个取出元素。因此实现 `Iterable` 的最小工作量就是提供一个 `iterator()` 实现。

官方的语言规范依据是 JLS 14.14.2「增强 `for` 语句（The enhanced for statement）」，其中规定了 `for-each` 循环对数组和 `Iterable` 的确切展开方式。

### 必须实现的成员

{{Jref java.lang.Iterable#iterator}} 是接口中唯一的抽象方法：返回遍历本对象元素的 `Iterator<T>`。接口的另外两个方法都有默认实现：

- {{Jref java.lang.Iterable#forEach}}：对每个元素执行给定的 `Consumer` 动作。默认实现等价于 `for (T t : this) action.accept(t);`，除非实现类另有规定，动作按迭代顺序执行；`action` 抛出的异常会原样传给调用方。
- {{Jref java.lang.Iterable#spliterator}}：返回覆盖本对象元素的 `Spliterator<T>`。默认实现从 `iterator()` 创建一个提前绑定的 Spliterator，并继承该迭代器的 fail-fast 特性；它的分片能力较差、不报告大小，也不报告任何特征，实现类通常应当重写它以提供更好的实现。

### 与 Iterator、Collection 的关系

`Iterator` 是一次性的遍历游标：`hasNext()`、`next()`、`remove()` 都作用在同一个遍历过程中的当前位置。`Iterable` 则是「可以被遍历」的来源：每次调用 `iterator()` 得到一个迭代器。`java.util.Collection` 继承自 `Iterable`，所以所有集合都可以直接用于 for-each，也可以调用继承来的默认 `forEach` 与 `spliterator`。

### 实现注意

- `iterator()` 返回的迭代器如果在遍历过程中检测到集合被结构性修改，可以抛出 `ConcurrentModificationException`（fail-fast）；`spliterator()` 的默认实现说明会继承该迭代器的 fail-fast 特性。
- 需要支持重复遍历的实现，应让 `iterator()` 每次调用都返回从头开始的新迭代器，这样 for-each 与 `forEach` 才能反复使用。
- `spliterator()` 的默认实现通常应被重写；例如 `List` 和集合类会返回报告 `ORDERED`、`SIZED` 等特征的实现，以支持更好的切分与并行遍历。

## 示例

**只实现 iterator() 就能用于 for-each**

<!-- doctest java/lang/Iterable/IterableJob092.java#Iterable-class-overview -->
```java
class WordBag implements Iterable<String> {
    private final String[] words;

    WordBag(String... words) {
        this.words = words;
    }

    @Override
    public Iterator<String> iterator() {
        return new Iterator<String>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < words.length;
            }

            @Override
            public String next() {
                return words[index++];
            }
        };
    }
}
WordBag bag = new WordBag("for", "each", "loop");
StringBuilder joined = new StringBuilder();
for (String word : bag) {
    joined.append(word).append(' ');
}
System.out.println("实现了 Iterable，就能用于 for-each: " + joined.toString().trim());
// => 实现了 Iterable，就能用于 for-each: for each loop
```
<!-- /doctest -->

{{Members java.lang.Iterable}}

## 版本兼容性

{{Compat java.lang.Iterable}}

{{MemberCompat java.lang.Iterable}}

## 参见

- {{Jref java.lang.Iterable#iterator}}：抽象方法，返回遍历元素的迭代器
- {{Jref java.lang.Iterable#forEach}}：默认方法，对每个元素执行动作
- {{Jref java.lang.Iterable#spliterator}}：默认方法，创建用于遍历与分片的 Spliterator
- [`java.util.Collection`](../../util/Collection/index.md)：继承 `Iterable` 的集合接口
- [`java.lang`](../index.md)：本包全部类型
