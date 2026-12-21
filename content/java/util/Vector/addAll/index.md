---
title: addAll()
compat: java.util.Vector#addAll
---

# addAll()

```java
public boolean addAll(java.util.Collection<? extends E> collection)
public boolean addAll(int index, java.util.Collection<? extends E> collection)
```

## 描述

`Vector.addAll` 有两个重载：`addAll(Collection)` 把集合的全部元素按迭代器顺序追加到末尾，`addAll(int, Collection)` 把全部元素插入到指定下标处。

插入时，原下标处的元素及之后的所有元素整体右移；新元素按集合迭代器返回的顺序排列。如果在操作进行期间修改了传入的集合，行为未定义；`addAll(this)` 就是这种情况的典型，因此不要把自己加给自己。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要插入到本 <code>Vector</code> 中的元素集合。</dd>
<dt><code>index</code></dt>
<dd>插入集合第一个元素的下标，合法范围是 <code>0</code> 到 <code>size()</code>（含两端），只用于 <code>addAll(int, Collection)</code>。</dd>
</dl>

## 返回值

两个重载都返回 `boolean`：本次调用使 `Vector` 发生变化时返回 `true`。传入空集合时没有元素加入，返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 传入的集合为 `null` | `NullPointerException` |
| `index < 0` 或 `index > size()`（只针对 `addAll(int, Collection)`） | `ArrayIndexOutOfBoundsException` |

## 示例

**追加到末尾**

<!-- doctest java/util/Vector/VectorJob017.java#addAll-append -->
```java
Vector<String> target = new Vector<String>(Arrays.asList("甲"));
System.out.println("addAll 返回: " + target.addAll(Arrays.asList("乙", "丙")) + "，内容: " + target);
// => addAll 返回: true，内容: [甲, 乙, 丙]
System.out.println("addAll 空集合返回: " + target.addAll(new ArrayList<String>()));
// => addAll 空集合返回: false
```
<!-- /doctest -->

**按索引插入**

<!-- doctest java/util/Vector/VectorJob017.java#addAll-at -->
```java
Vector<String> mixed = new Vector<String>(Arrays.asList("甲", "丁"));
System.out.println("addAll(1, ...) 返回: " + mixed.addAll(1, Arrays.asList("乙", "丙"))
        + "，内容: " + mixed);
// => addAll(1, ...) 返回: true，内容: [甲, 乙, 丙, 丁]
try {
    mixed.addAll(99, Arrays.asList("X"));
} catch (IndexOutOfBoundsException e) {
    System.out.println("index > size: " + e.getClass().getSimpleName());
// => index > size: ArrayIndexOutOfBoundsException
}
try {
    mixed.addAll(null);
} catch (NullPointerException e) {
    System.out.println("集合为 null: " + e.getClass().getSimpleName());
// => 集合为 null: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#addAll-Collection, java.util.Vector#addAll-int-Collection}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 添加单个元素
- {{Jref java.util.Vector#addElement}} —— 老式单个追加方法
- [`Vector`](../index.md) —— 这个类型的全部成员
