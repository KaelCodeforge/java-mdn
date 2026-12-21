---
title: addAll()
compat: java.util.Collection#addAll
---

# addAll()

```java
public abstract boolean addAll(java.util.Collection<? extends E> collection)
```

## 描述

把指定集合中的所有元素都添加进当前集合（可选操作）。如果在操作进行期间修改了参数集合，这次调用的行为是未定义的（因此把非空的当前集合自己作为参数传入时，行为同样未定义）。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要添加进当前集合的元素的集合。</dd>
</dl>

## 返回值

调用导致当前集合发生变化时返回 `true`；参数集合为空、或没有新增任何元素时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前集合不支持 `addAll` 操作 | `UnsupportedOperationException` |
| 参数集合中某个元素的类型不允许加入当前集合 | `ClassCastException` |
| 参数集合包含 `null` 而当前集合不允许 `null`，或参数集合本身为 `null` | `NullPointerException` |
| 参数集合中某个元素的属性不允许它加入当前集合 | `IllegalArgumentException` |
| 由于插入限制，当前无法添加全部元素 | `IllegalStateException` |

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#add-all -->
```java
Collection<String> target = new ArrayList<String>(Arrays.asList("a"));
System.out.println("addAll [b, c]: " + target.addAll(Arrays.asList("b", "c")) + ", 结果 " + target);
// => addAll [b, c]: true, 结果 [a, b, c]
System.out.println("addAll 空集合: " + target.addAll(Collections.<String>emptyList()));
// => addAll 空集合: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#addAll}}

## 参见

- {{Jref java.util.Collection#add}}：只添加一个元素
- {{Jref java.util.Collection#removeAll}}：批量移除
- [`Collection`](../index.md)：这个接口的全部成员
