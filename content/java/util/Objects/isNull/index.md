---
title: isNull()
compat: java.util.Objects#isNull
---

# isNull()

```java
public static boolean isNull(Object object)
```

## 描述

`Objects` 的 **`isNull`** 判断一个引用是不是 `null`，等价于 `object == null`，但可以作为方法引用传递。

单独写 `== null` 完全够用；`isNull` 的用处主要在**函数式场景**——`filter(Objects::isNull)`、`removeIf(Objects::isNull)` 这种地方，一个方法引用比 lambda 更短。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要检查的引用，可以是任何类型，包括 <code>null</code> 本身。</dd>
</dl>

## 返回值

| 情况 | 返回值 |
|---|---|
| `object` 是 `null` | `true` |
| 否则 | `false` |

## 示例

**直接判断**

<!-- doctest java/util/Objects/Utility.java#is-null -->
```java
System.out.println("null: " + Objects.isNull(null));
// => null: true
System.out.println("非 null: " + Objects.isNull("有东西"));
// => 非 null: false
```
<!-- /doctest -->

结果和 `object == null` 完全一致，它是个语义化包装。

**作为方法引用**

```java
List<String> withNull = new ArrayList<>(Arrays.asList("a", null, "b"));
withNull.removeIf(Objects::isNull);          // 删掉所有 null
long nulls = stream.filter(Objects::isNull).count();
```

这里不能把 `Objects::isNull` 换成 `Objects::nonNull` 除非你确实要反过来——这两个方法高度对称，读代码时要看清楚。

## 版本兼容性

{{Compat java.util.Objects#isNull}}

## 参见

- {{Jref java.util.Objects#nonNull}} —— 反向判断
- {{Jref java.util.Objects#requireNonNull}} —— 不是判断，而是「为 null 就抛」
- {{Jref java.util.Objects#toString}} —— 处理 `null` 的另一种方式：给个默认字符串
