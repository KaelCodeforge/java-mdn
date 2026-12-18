---
title: addAll()
compat: java.util.Set#addAll
---

# addAll()

```java
public abstract boolean addAll(java.util.Collection<? extends E> collection)
```

## 描述

把指定集合里尚未存在于当前 set 的所有元素加入这个 set（可选操作）。如果指定集合本身也是一个 set，那么 `addAll` 的效果就是把当前 set 修改为两个 set 的**并集**。如果在操作进行期间修改了指定的集合，本操作的行为未定义。

重复的元素不会被重复加入：加入集合里已有的元素是空操作，而不是错误。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要加入这个 set 的元素的来源集合。</dd>
</dl>

## 返回值

如果本次调用改变了这个 set（至少加入了一个之前没有的元素），返回 `true`；如果所有元素都已经存在或者来源集合为空，set 不变并返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 set 不支持 `addAll` 操作 | `UnsupportedOperationException` |
| 来源集合中某个元素的类型不允许加入这个 set | `ClassCastException` |
| 来源集合包含 `null` 元素且这个 set 不允许 `null` 元素，或者来源集合本身为 `null` | `NullPointerException` |
| 来源集合中某个元素的属性不允许它加入这个 set | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/Set/SetJob063.java#addAll-union -->
```java
Set<String> target = new LinkedHashSet<String>(Arrays.asList("a", "b"));
System.out.println("addAll [b, c] -> " + target.addAll(Arrays.asList("b", "c")) + "，结果 -> " + target);
// => addAll [b, c] -> true，结果 -> [a, b, c]
System.out.println("addAll 已有元素 [a, b] -> " + target.addAll(Arrays.asList("a", "b")));
// => addAll 已有元素 [a, b] -> false
System.out.println("addAll 空集合 -> " + target.addAll(Collections.<String>emptyList()));
// => addAll 空集合 -> false
try {
    target.addAll(null);
} catch (NullPointerException ex) {
    System.out.println("addAll(null) -> " + ex.getClass().getSimpleName());
// => addAll(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#addAll}}

## 参见

- {{Jref java.util.Set#add}} —— 一次加入一个元素
- {{Jref java.util.Set#removeAll}} —— 差集：删掉来源集合里出现过的元素
- {{Jref java.util.Set#retainAll}} —— 交集：只保留来源集合里也有的元素
- [`Set`](../index.md) —— 这个接口的全部成员
