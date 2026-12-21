---
title: add()
compat: java.util.AbstractCollection#add
---

# add()

```java
public boolean add(E element)
```

## 描述

`AbstractCollection` 对 `add` 的默认实现**永远抛出 `UnsupportedOperationException`**。也就是说：只实现 `iterator()` 和 `size()` 得到的集合天然是只读的；想让它可修改，子类必须重写 `add`。

这是模版方法模式的约定：`AbstractCollection` 用这个方法表示“要不要支持添加”，而 `addAll` 等批量方法内部都会逐个调用 `add`，所以重写这一个方法就能同时让批量添加生效。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要加入集合的元素。<code>Collection</code> 接口的约定是：集合可以选择拒绝 <code>null</code>，也可以限制元素类型或取值，具体限制由子类说明。</dd>
</dl>

## 返回值

返回 `boolean`。默认实现不会返回：它总是抛出 `UnsupportedOperationException`。重写后按 `Collection.add` 的约定：

- 集合因为这次调用而发生了变化，返回 `true`；
- 集合不允许重复元素、且已经包含该元素，返回 `false`；
- 因为其他原因（不允许 `null`、类型不对、容量或状态限制）拒绝添加时，**必须抛异常**，不能返回 `false`，这样才能保证方法返回后集合里确实含有该元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 默认实现：本类没有重写 `add` | `UnsupportedOperationException`，且不带消息 |
| 指定元素的类型不允许加入此集合 | `ClassCastException` |
| 指定元素为 `null` 且此集合不允许 `null` 元素 | `NullPointerException` |
| 元素的某个属性不允许加入此集合 | `IllegalArgumentException` |
| 因插入限制当前无法添加该元素 | `IllegalStateException` |

后四项是 `Collection.add` 的“可选”异常，是否真的抛出取决于子类的实现。

## 示例

**默认实现：总是抛异常**

示例里的 `ReadOnly` 没有重写 `add`，所以直接调用会得到不带消息的 `UnsupportedOperationException`：

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#add-unsupported -->
```java
ReadOnly<String> unmodifiable = new ReadOnly<String>(new ArrayList<String>());
try {
    unmodifiable.add("丁");
} catch (UnsupportedOperationException e) {
    System.out.println("默认 add 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 默认 add 抛: UnsupportedOperationException，消息: null
}
System.out.println("抛异常后集合仍为空: " + unmodifiable.isEmpty());
// => 抛异常后集合仍为空: true
```
<!-- /doctest -->

**重写后：返回是否发生变化**

`SimpleList` 重写了 `add`，把元素追加到内部列表并返回 `true`。它允许重复元素，所以重复添加同一个值仍然返回 `true`；也允许 `null`：

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#add-supported -->
```java
SimpleList<String> modifiable = new SimpleList<String>();
System.out.println("add 返回: " + modifiable.add("甲") + "，内容: " + modifiable);
// => add 返回: true，内容: [甲]
System.out.println("重复 add 仍返回: " + modifiable.add("甲") + "，内容: " + modifiable);
// => 重复 add 仍返回: true，内容: [甲, 甲]
SimpleList<Object> withNull = new SimpleList<Object>();
System.out.println("add(null) 返回: " + withNull.add(null) + "，size: " + withNull.size());
// => add(null) 返回: true，size: 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#add}}

## 参见

- {{Jref java.util.AbstractCollection#addAll}}：批量添加，默认实现内部逐个调用 `add`
- {{Jref java.util.AbstractCollection#remove}}：默认实现需要迭代器支持 `remove`
- [`AbstractCollection`](../index.md)：这个类型的全部成员
