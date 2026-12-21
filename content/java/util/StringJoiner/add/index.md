---
title: add()
compat: java.util.StringJoiner#add
---

# add()

```java
public StringJoiner add(CharSequence newElement)
```

## 描述

`StringJoiner.add(CharSequence)` 把给定值的副本作为下一个元素追加到拼接器中；传入 `null` 时会添加字符串 `"null"`。

新元素与前一个元素之间会自动插入分隔符。由于方法返回自身，多个元素可以链式添加：`sj.add("a").add("b")`。

## 参数

<dl class="api-list">
<dt><code>newElement</code></dt>
<dd>要添加的元素。可以为 <code>null</code>，此时加入的是字符串 <code>"null"</code>；空字符串 <code>""</code> 也是一个正常元素。</dd>
</dl>

## 返回值

返回**这个 `StringJoiner` 本身**（同一个对象引用，不是新对象），因此可以继续链式调用 `add`、`merge`、`setEmptyValue` 等方法。

## 示例

**链式添加，以及 null 与空串的处理**

<!-- doctest java/util/StringJoiner/StringJoinerJob084.java#add-basic -->
```java
StringJoiner joiner = new StringJoiner(", ");
StringJoiner returned = joiner.add("one");
System.out.println("add 返回自身 -> " + (returned == joiner));
// => add 返回自身 -> true
joiner.add("two").add(null).add("");
System.out.println("含 null 与空串 -> [" + joiner + "]");
// => 含 null 与空串 -> [one, two, null, ]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.StringJoiner#add}}

## 参见

- {{Jref java.util.StringJoiner#merge}} —— 把另一个 `StringJoiner` 的内容整体作为一个元素并入
- {{Jref java.util.StringJoiner#toString}} —— 查看添加完成后的结果
- [`StringJoiner`](../index.md) —— 这个类型的全部成员
