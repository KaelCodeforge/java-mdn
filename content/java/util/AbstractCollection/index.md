---
title: AbstractCollection
compat: java.util.AbstractCollection
---

# AbstractCollection

**`AbstractCollection`** 是 `Collection` 接口的**骨架实现**：它把绝大多数通用方法都用 `iterator()` 和 `size()` 两个抽象方法实现好了，自定义集合只需继承它并补上这两个方法，不用从零实现整个 `Collection` 接口。

## 描述

它存在的意义是把实现 `Collection` 需要写的样板代码降到最少。按你要实现的是只读集合还是可修改集合，需要做的工作分两档：

| 想实现的集合 | 子类必须做的事 |
|---|---|
| 不可修改的集合 | 继承 `AbstractCollection`，实现 `iterator()` 和 `size()`；`iterator()` 返回的迭代器必须实现 `hasNext` 和 `next` |
| 可修改的集合 | 在上面基础上额外重写 `add(E)`（默认实现总是抛 `UnsupportedOperationException`），并且 `iterator()` 返回的迭代器还要额外实现 `remove()` |

按照 `Collection` 接口规范的建议，实现类通常应当提供两个构造器：一个无参构造器创建一个空集合，一个接收 `Collection` 参数的构造器用同样的元素创建新集合。`AbstractCollection` 提供了一个 `protected` 无参构造器 {{Jref java.util.AbstractCollection#AbstractCollection}} 供子类调用，自身不做任何初始化。

类中每个**非抽象方法**的文档都详细描述了它的默认实现：它们几乎都建立在 `iterator()`（以及 `size()`）之上，例如：

- 查询：{{Jref java.util.AbstractCollection#isEmpty}} 返回 `size() == 0`；{{Jref java.util.AbstractCollection#contains}} / {{Jref java.util.AbstractCollection#containsAll}} 逐个用 `equals` 比较迭代器返回的元素。
- 修改：{{Jref java.util.AbstractCollection#remove}} / {{Jref java.util.AbstractCollection#removeAll}} / {{Jref java.util.AbstractCollection#retainAll}} / {{Jref java.util.AbstractCollection#clear}} 都通过迭代器的 `remove()` 删除元素，因此要求迭代器支持删除；{{Jref java.util.AbstractCollection#add}} 默认抛 `UnsupportedOperationException`，{{Jref java.util.AbstractCollection#addAll}} 逐个调用 `add`。
- 数组与字符串：{{Jref java.util.AbstractCollection#toArray}} 用 `size()` 估算数组长度（仅作优化提示）并从迭代器收集元素；{{Jref java.util.AbstractCollection#toString}} 按迭代器顺序把元素拼成 `[a, b, c]` 的形式。

如果某个具体集合能用更高效的方式实现这些方法，**都可以重写**。比如内部本来就是数组的集合可以重写 `toArray` 直接复制数组，而不必走迭代器。

`AbstractCollection` 是 Java Collections Framework 的一员；JDK 里的 `ArrayList`、`HashSet` 等集合类都间接继承自它，日常很少直接接触这个类，但自定义集合时它是最省事的起点。

```java
public abstract class AbstractCollection<E> implements java.util.Collection<E>
```

## 示例

下面的 `SimpleList` 只实现了 `iterator()` 和 `size()` 并重写了 `add`，就自动拥有了 `contains`、`remove`、`addAll`、`toArray`、`toString` 等全部方法；`ReadOnly` 少重写一个 `add`，于是成了只读集合：

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#AbstractCollection-subclass -->
```java
AbstractCollection<String> simple = new SimpleList<String>();
simple.add("甲");
System.out.println("可改集合 size: " + simple.size() + "，toString: " + simple);
// => 可改集合 size: 1，toString: [甲]
ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("乙", "丙"));
System.out.println("只读集合 size: " + readOnly.size() + "，toString: " + readOnly);
// => 只读集合 size: 2，toString: [乙, 丙]
AbstractCollection<String> anonymous = new AbstractCollection<String>() {
    public Iterator<String> iterator() {
        return Collections.<String>emptyList().iterator();
    }

    public int size() {
        return 0;
    }
};
System.out.println("匿名子类 isEmpty: " + anonymous.isEmpty() + "，toString: " + anonymous);
// => 匿名子类 isEmpty: true，toString: []
```
<!-- /doctest -->

## 成员一览

{{Members java.util.AbstractCollection}}

## 版本兼容性

{{Compat java.util.AbstractCollection}}

{{MemberCompat java.util.AbstractCollection}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- {{Jref java.util.Collection#iterator}}：本类实现所围绕的核心接口
- [`ArrayList`](../ArrayList/index.md)：间接继承本类的常用可修改集合
- [`WeakHashMap`](../WeakHashMap/index.md)：同样位于 `java.util` 的另一个集合实现
