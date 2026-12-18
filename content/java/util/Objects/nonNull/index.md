---
title: nonNull()
compat: java.util.Objects#nonNull
---

# nonNull()

```java
public static boolean nonNull(Object object)
```

## 描述

`Objects` 的 **`nonNull`** 判断一个引用不是 `null`，等价于 `object != null`。

和 {{Jref java.util.Objects#isNull}} 完全对称，主要价值是能写成方法引用：`filter(Objects::nonNull)` 比 `filter(x -> x != null)` 短，而且意思一样清楚。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要检查的引用，可以是任何类型，包括 <code>null</code>。</dd>
</dl>

## 返回值

| 情况 | 返回值 |
|---|---|
| `object` 不是 `null` | `true` |
| `object` 是 `null` | `false` |

## 示例

**直接判断**

<!-- doctest java/util/Objects/Utility.java#non-null -->
```java
System.out.println("有东西: " + Objects.nonNull("有东西"));
// => 有东西: true
System.out.println("null: " + Objects.nonNull(null));
// => null: false
```
<!-- /doctest -->

`Objects.nonNull(x)` 和 `x != null` 在任何情况下结果都一样。

**过滤掉 null**

```java
List<String> cleaned = list.stream()
        .filter(Objects::nonNull)
        .collect(Collectors.toList());
```

这是最常见的用法：从可能含 `null` 的集合里捞出一个干净的集合。

## 版本兼容性

{{Compat java.util.Objects#nonNull}}

## 参见

- {{Jref java.util.Objects#isNull}} —— 反向判断
- {{Jref java.util.Objects#requireNonNull}} —— 「不是 null」作为前置条件强制检查
- {{Jref java.util.Objects#toString}} —— 不筛掉 `null`，而是给它一个默认值
