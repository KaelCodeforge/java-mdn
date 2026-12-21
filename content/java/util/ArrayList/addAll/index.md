---
title: addAll()
compat: java.util.ArrayList#addAll
---

# addAll()

```java
public boolean addAll(java.util.Collection<? extends E> collection)
public boolean addAll(int index, java.util.Collection<? extends E> collection)
```

## 描述

`ArrayList` 的 **`addAll`** 把另一个集合里的元素整批搬进当前列表：不带下标是全部追加到末尾，带下标是从指定位置开始挤进去。

和逐个 `add` 的区别不只是少写循环：`addAll` 一次性把源集合转成数组、一次性确保容量，比循环 `add` 少掉多次扩容与多次方法调用。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要并入的集合。拿来的是它的<strong>元素</strong>，不是它的引用——搬完之后两个集合互不影响。参数类型是 <code>Collection&lt;? extends E&gt;</code>，所以 <code>ArrayList&lt;Number&gt;</code> 可以并入 <code>List&lt;Integer&gt;</code>。</dd>
<dt><code>index</code></dt>
<dd>第一个被插入元素的位置，取值 <code>0..size()</code>。源集合里的元素按迭代顺序占 <code>index</code>、<code>index+1</code>……</dd>
</dl>

## 返回值

| 情况 | 返回值 |
|---|---|
| `collection` 里至少有一个元素 | `true` |
| `collection` 是空集合 | `false`——列表没变 |

返回 `false` 不代表失败，只代表「什么都没变」。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `collection` 为 `null` | `NullPointerException` |
| `index < 0` 或 `index > size()` | `IndexOutOfBoundsException` |

还有一个隐蔽的情况：`list.addAll(list)` 是**合法**的，会把列表复制一份接在自己后面（`addAll(Collection)` 版）。带下标的 `list.addAll(1, list)` 也会按「先取快照再插入」的方式工作，结果是把一段副本插进自己中间、长度翻倍——能跑，但基本没人想要这个效果。

## 示例

**追加到末尾**

<!-- doctest java/util/ArrayList/Basics.java#addall-append -->
```java
ArrayList<String> target = new ArrayList<String>(Arrays.asList("甲"));
boolean changed = target.addAll(Arrays.asList("乙", "丙"));
System.out.println("addAll 返回: " + changed + "，结果 " + target);
// => addAll 返回: true，结果 [甲, 乙, 丙]
System.out.println("传空集合也返回: " + target.addAll(new ArrayList<String>()));
// => 传空集合也返回: false
```
<!-- /doctest -->

返回值是「有没有变」：塞了元素给 `true`，塞空集合给 `false`。

**插到中间**

<!-- doctest java/util/ArrayList/Basics.java#addall-at -->
```java
ArrayList<String> mixed = new ArrayList<String>(Arrays.asList("甲", "乙"));
mixed.addAll(1, Arrays.asList("X", "Y"));
System.out.println("插到下标 1: " + mixed);
// => 插到下标 1: [甲, X, Y, 乙]
```
<!-- /doctest -->

`X`、`Y` 按顺序从下标 1 开始占位，原来的 `乙` 被挤到后面。

## 版本兼容性

{{Compat java.util.ArrayList#addAll-Collection, java.util.ArrayList#addAll-int-Collection}}

## 参见

- {{Jref java.util.ArrayList#add}} —— 只加一个元素时用它
- {{Jref java.util.ArrayList#ArrayList}} —— 如果目标本来就是空的，直接用 `new ArrayList<>(collection)` 更省事
- {{Jref java.util.ArrayList#removeAll}} / {{Jref java.util.ArrayList#retainAll}} —— 反方向的批量操作
