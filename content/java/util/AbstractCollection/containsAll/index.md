---
title: containsAll()
compat: java.util.AbstractCollection#containsAll
---

# containsAll()

```java
public boolean containsAll(java.util.Collection<?> collection)
```

## 描述

判断本集合是否包含指定集合里的**全部**元素。`AbstractCollection` 的默认实现遍历参数集合，对迭代器返回的每个元素依次调用本集合的 `contains`。

只要遇到一个不在本集合里的元素就立即返回 `false`（短路），不会把参数集合剩余的元素看完。参数集合为空时，循环体一次都不执行，所以恒返回 `true`。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要检查是否被本集合全部包含的集合。</dd>
</dl>

## 返回值

返回 `boolean`：参数集合里的每个元素都包含在本集合中时返回 `true`，否则返回 `false`。参数集合为空时返回 `true`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 参数集合中一个或多个元素的类型与本集合不兼容 | `ClassCastException`（可选异常） |
| 参数集合含有 `null` 元素且本集合不允许 `null` 元素 | `NullPointerException`（可选异常） |
| 参数集合本身为 `null` | `NullPointerException` |

对于默认实现，参数集合为 `null` 时会在增强 `for` 循环取迭代器时直接抛 `NullPointerException`；元素类型不兼容是否抛异常取决于本集合 `contains` 的实现。

## 示例

**全部包含 / 缺一个 / 空集合**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#containsAll-true -->
```java
ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("甲", "乙", "丙"));
System.out.println("全部包含: " + readOnly.containsAll(Arrays.asList("甲", "丙")));
// => 全部包含: true
System.out.println("空集合恒包含: " + readOnly.containsAll(Collections.<String>emptyList()));
// => 空集合恒包含: true
System.out.println("有一个不包含: " + readOnly.containsAll(Arrays.asList("甲", "丁")));
// => 有一个不包含: false
```
<!-- /doctest -->

**参数为 `null`**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#containsAll-npe -->
```java
ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("甲"));
try {
    readOnly.containsAll(null);
} catch (NullPointerException e) {
    System.out.println("containsAll(null) 抛: " + e.getClass().getSimpleName());
// => containsAll(null) 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#containsAll}}

## 参见

- {{Jref java.util.AbstractCollection#contains}}：默认实现逐个调用的方法
- {{Jref java.util.AbstractCollection#removeAll}}：删除本集合中也在参数集合里的元素
- {{Jref java.util.AbstractCollection#retainAll}}：只保留本集合中也在参数集合里的元素
- [`AbstractCollection`](../index.md)：这个类型的全部成员
