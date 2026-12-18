---
title: equals()
compat: java.lang.Float#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`Float.equals(Object)` 判断当前 `Float` 对象与另一个对象是否表示相同的值。当且仅当参数非 `null`、是 `Float` 对象，并且两个对象包装的 `float` 值经 `Float.floatToIntBits(float)` 得到的 `int` 位模式完全相同时返回 `true`。

在大多数情况下，`f1.equals(f2)` 为 `true` 等价于 `f1.floatValue() == f2.floatValue()`，但有两个例外，也是这个方法存在的意义：

- **`NaN` 等于 `NaN`**：两个都表示 `Float.NaN` 时，`equals` 返回 `true`，尽管 `Float.NaN == Float.NaN` 是 `false`。
- **带符号零不相等**：`+0.0f` 与 `-0.0f` 用 `==` 比较是 `true`，但 `equals` 返回 `false`，因为它们的位模式不同。

参数为 `null`、不是 `Float`（例如传入 `Double` 或字符串）时返回 `false`，不会抛异常。这个定义与 `hashCode` 一致（哈希码正是 `floatToIntBits` 的结果），因此 `Float` 可以正确地作为 `HashMap` / `HashSet` 的键。

要按数值比较两个 `Float` 的大小，用 `compareTo`；若只比较原始 `float` 且需要处理 `NaN`、零的符号，用 `Float.compare`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与当前对象比较的对象，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：参数是非 `null` 的 `Float` 且两者的 `floatToIntBits` 位模式相同时返回 `true`，否则返回 `false`。因此 `NaN` 与 `NaN` 相等，`+0.0f` 与 `-0.0f` 不相等。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#equals-basic -->
```java
System.out.println("1.5f equals 1.5f: " + Float.valueOf(1.5f).equals(Float.valueOf(1.5f)));
// => 1.5f equals 1.5f: true
System.out.println("NaN equals NaN: " + new Float(Float.NaN).equals(new Float(Float.NaN)));
// => NaN equals NaN: true
System.out.println("+0.0f equals -0.0f: " + Float.valueOf(0.0f).equals(Float.valueOf(-0.0f)));
// => +0.0f equals -0.0f: false
System.out.println("1.0f equals null: " + new Float(1.0f).equals(null));
// => 1.0f equals null: false
System.out.println("Float 1.0f equals Double 1.0: " + new Float(1.0f).equals(Double.valueOf(1.0)));
// => Float 1.0f equals Double 1.0: false
System.out.println("1.0f equals 字符串: " + new Float(1.0f).equals("1.0"));
// => 1.0f equals 字符串: false
System.out.println("0.1f equals Float.valueOf(0.1f): " + new Float(0.1f).equals(Float.valueOf(0.1f)));
// => 0.1f equals Float.valueOf(0.1f): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#equals}}

## 参见

- {{Jref java.lang.Float#hashCode}}：与 `equals` 保持一致的哈希码
- {{Jref java.lang.Float#compareTo}}：自然顺序比较
- {{Jref java.lang.Float#floatToIntBits}}：`equals` 判定所用的位模式转换
- {{Jref java.lang.Float#NaN}}：`NaN` 常量
- [`Float`](../index.md) —— 这个类型的全部成员
