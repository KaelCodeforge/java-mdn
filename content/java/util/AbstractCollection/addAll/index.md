---
title: addAll()
compat: java.util.AbstractCollection#addAll
---

# addAll()

```java
public boolean addAll(java.util.Collection<? extends E> collection)
```

## 描述

把指定集合里的元素逐个加入本集合。`AbstractCollection` 的默认实现遍历参数集合，把迭代器返回的每个对象依次交给本集合的 `add`。

默认实现能否成功，完全取决于 `add` 有没有被重写：如果沿用 `AbstractCollection` 的默认 `add`，那么只要参数集合非空，就会在加入第一个元素时抛 `UnsupportedOperationException`。

默认实现逐元素调用 `add(e)`，只要有一次 `add` 返回 `true` 就把结果记为 `true`。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要加入本集合的元素的集合。若操作进行中修改了这个集合，行为是未定义的；因此把集合自己传给自己（且非空）时结果也未定义。</dd>
</dl>

## 返回值

返回 `boolean`：本集合因为这次调用发生了变化就返回 `true`，否则返回 `false`。

- 参数集合为空时一定返回 `false`（默认实现此时一次 `add` 都不会调用，只读集合也不会因此抛异常）；
- 子类的 `add` 可能拒绝元素（例如去重集合对已存在的元素返回 `false`），这种情况下即使参数非空也可能返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本集合不支持 `addAll`（默认实现下即 `add` 未重写，且参数集合非空） | `UnsupportedOperationException` |
| 参数集合中某个元素的类型不允许加入本集合 | `ClassCastException` |
| 参数集合含有 `null` 元素且本集合不允许 `null`，或参数集合本身为 `null` | `NullPointerException` |
| 参数集合中某个元素的属性不允许加入本集合 | `IllegalArgumentException` |
| 因插入限制当前无法加入全部元素 | `IllegalStateException` |

对于默认实现，`NullPointerException` 在遍历 `collection` 时就会抛出；而 `UnsupportedOperationException` 只会在参数集合非空、真正调用 `add` 时才抛。

## 示例

**加入可修改集合**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#addAll-modified -->
```java
SimpleList<String> target = new SimpleList<String>();
boolean changed = target.addAll(Arrays.asList("甲", "乙", "丙"));
System.out.println("addAll 返回: " + changed + "，内容: " + target);
// => addAll 返回: true，内容: [甲, 乙, 丙]
System.out.println("全部重复时 addAll 返回: " + target.addAll(Arrays.asList("甲", "乙")) + "，内容: " + target);
// => 全部重复时 addAll 返回: true，内容: [甲, 乙, 丙, 甲, 乙]
```
<!-- /doctest -->

**部分元素被 `add` 拒绝**

`UniqueList` 重写了 `add`：已存在的元素返回 `false`。`addAll` 只看是否至少有一个元素真的加入成功：

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#addAll-partial -->
```java
UniqueList<String> unique = new UniqueList<String>();
unique.add("甲");
System.out.println("有新增时返回: " + unique.addAll(Arrays.asList("甲", "乙", "甲")) + "，内容: " + unique);
// => 有新增时返回: true，内容: [甲, 乙]
System.out.println("全被 add 拒绝时返回: " + unique.addAll(Arrays.asList("甲", "乙")) + "，内容: " + unique);
// => 全被 add 拒绝时返回: false，内容: [甲, 乙]
```
<!-- /doctest -->

**只读集合：空参数不抛异常，非空才抛**

默认实现在参数为空时一次 `add` 都不会调用：

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#addAll-readonly -->
```java
ReadOnly<String> readOnly = new ReadOnly<String>(new ArrayList<String>());
System.out.println("只读集合加空集合返回: " + readOnly.addAll(Collections.<String>emptyList()));
// => 只读集合加空集合返回: false
try {
    readOnly.addAll(Arrays.asList("甲"));
} catch (UnsupportedOperationException e) {
    System.out.println("只读集合加非空集合抛: " + e.getClass().getSimpleName());
// => 只读集合加非空集合抛: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#addAll}}

## 参见

- {{Jref java.util.AbstractCollection#add}}：默认实现逐个调用的方法
- {{Jref java.util.AbstractCollection#removeAll}}：批量删除本集合中也在参数集合里的元素
- {{Jref java.util.AbstractCollection#retainAll}}：只保留本集合中也在参数集合里的元素
- [`AbstractCollection`](../index.md)：这个类型的全部成员
