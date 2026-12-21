---
title: setEmptyValue()
compat: java.util.StringJoiner#setEmptyValue
---

# setEmptyValue()

```java
public StringJoiner setEmptyValue(CharSequence emptyValue)
```

## 描述

`StringJoiner.setEmptyValue(CharSequence)` 设定在没有添加任何元素（即为空）时，字符串表示所使用的文本。

内部会保存 `emptyValue` 的副本。需要注意：只要调用过一次 `add`，`StringJoiner` 就不再被视为空，即使添加的元素是空字符串 `""`，此时也不会再返回 `emptyValue`。

## 参数

<dl class="api-list">
<dt><code>emptyValue</code></dt>
<dd>空的 <code>StringJoiner</code> 所返回的文本。会复制保存，后续修改原字符序列不影响结果。</dd>
</dl>

## 返回值

返回**这个 `StringJoiner` 本身**（同一个对象引用），因此可以链式调用其他方法。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `emptyValue` 为 `null` | `NullPointerException` |

## 示例

**空状态下返回指定文本；添加空字符串之后不再为空**

<!-- doctest java/util/StringJoiner/StringJoinerJob084.java#setEmptyValue-basic -->
```java
StringJoiner emptySet = new StringJoiner(", ", "{", "}");
StringJoiner self = emptySet.setEmptyValue("{}");
System.out.println("setEmptyValue 返回自身 -> " + (self == emptySet));
// => setEmptyValue 返回自身 -> true
System.out.println("空时 toString: " + emptySet + "，length: " + emptySet.length());
// => 空时 toString: {}，length: 2
emptySet.add("");
System.out.println("add(\"\") 之后不再为空: [" + emptySet + "]");
// => add("") 之后不再为空: [{}]
try {
    emptySet.setEmptyValue(null);
} catch (NullPointerException e) {
    System.out.println("setEmptyValue(null) -> " + e.getClass().getSimpleName());
// => setEmptyValue(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.StringJoiner#setEmptyValue}}

## 参见

- {{Jref java.util.StringJoiner#StringJoiner-CharSequence-CharSequence-CharSequence}} —— 指定前缀和后缀
- {{Jref java.util.StringJoiner#toString}} —— 读取空状态或非空状态的值
- [`StringJoiner`](../index.md) —— 这个类型的全部成员
