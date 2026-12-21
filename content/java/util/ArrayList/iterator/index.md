---
title: iterator()
compat: java.util.ArrayList#iterator
---

# iterator()

```java
public Iterator<E> iterator()
```

## 描述

`ArrayList` 的 **`iterator`** 返回一个从头开始的正向迭代器。增强 `for` 循环、Stream、`forEach` 这些写法背后用的都是它。

它值得单独学一个方法的原因只有一个：**边遍历边删**。这是唯一"合法修改列表却不触发 `ConcurrentModificationException`"的入口。

返回的迭代器只有三个方法：

| 方法 | 作用 |
|---|---|
| `hasNext()` | 后面还有元素吗 |
| `next()` | 取出下一个，游标后移；没有下一个时抛 `NoSuchElementException` |
| `remove()` | 删掉刚才 `next()` 返回的那个元素 |

`ArrayList` 的迭代器是 **fail-fast** 的：创建之后只要列表被外部结构性地改过（增、删、扩容），下一次 `next()` 就抛 `ConcurrentModificationException`。它靠的是一个 `modCount` 计数器，改了就比不过。

## 返回值

返回一个 `Iterator<E>`，从列表开头开始正向遍历。

## 示例

**标准遍历**

<!-- doctest java/util/ArrayList/Iterate.java#iterator -->
```java
ArrayList<String> list = new ArrayList<String>(Arrays.asList("甲", "乙", "丙"));
Iterator<String> it = list.iterator();
StringBuilder picked = new StringBuilder();
while (it.hasNext()) {
    picked.append(it.next());
}
System.out.println("依次取到: " + picked + "，取完 hasNext: " + it.hasNext());
// => 依次取到: 甲乙丙，取完 hasNext: false
```
<!-- /doctest -->

`while (it.hasNext())` 而不是 `for`——迭代器没有下标概念，推进靠调 `next()`。

**边遍历边删**

```java
Iterator<String> it = list.iterator();
while (it.hasNext()) {
    if (it.next().isEmpty()) {
        it.remove();          // 安全：通过迭代器自己删
    }
}
```

这里的 `it.remove()` 会同步更新 `modCount`，所以不触发保护。换成 `list.remove(...)` 就会抛异常——那个例子在 {{Jref java.util.ArrayList#remove}} 页面里能看到实测输出。

**迭代器只能往前，且每个元素只取一次**

```java
Iterator<String> it = list.iterator();
it.next();          // 取第一个
it.remove();        // 删掉刚才那个
// 再 next() 拿到的就是原列表的第二元素，已前移到现在的位置
```

## 版本兼容性

{{Compat java.util.ArrayList#iterator}}

## 参见

- {{Jref java.util.ArrayList#listIterator}} —— 能往回走、能就地改的加强版
- {{Jref java.util.ArrayList#removeIf}} —— 按条件删时不用手写迭代器
- {{Jref java.util.ArrayList#forEach}} —— 只读遍历的最短写法
- {{Jref java.util.ArrayList#spliterator}} —— 并行遍历用的那个
