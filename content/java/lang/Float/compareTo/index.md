---
title: compareTo()
compat: java.lang.Float#compareTo
---

# compareTo()

```java
public int compareTo(Float anotherFloat)
```

## 描述

`Float.compareTo(Float)` 把当前 `Float` 对象与另一个 `Float` 对象按数值比较大小，返回 -1、0 或正数。实现直接委托给 `Float.compare(this.value, anotherFloat.value)`，也是 `Comparable<Float>` 接口的实现。

与直接用 `<`、`<=`、`==`、`>=`、`>` 比较原始 `float` 有两点不同：

- `Float.NaN` 被视为**等于自身**，并且**大于其他任何 `float` 值**（包括 `Float.POSITIVE_INFINITY`）。
- `0.0f` 被视为**大于** `-0.0f`。

因此 `compareTo` 给出的自然顺序与 `equals` 一致：`compareTo == 0` 当且仅当 `equals` 为 `true`。这才保证了 `Float` 在 `TreeSet`、`TreeMap`、`Arrays.sort` 等依赖自然顺序的结构里行为正确。`anotherFloat` 为 `null` 时访问其内部值会抛出 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>anotherFloat</code></dt>
<dd>要与之比较的 <code>Float</code> 对象，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `int`：`anotherFloat` 与本对象数值相等时为 `0`；本对象数值更小时为负数（实现返回 `-1`）；本对象数值更大时为正数（实现返回 `1`）。`NaN` 等于自身且大于一切非 `NaN` 值，`0.0f` 大于 `-0.0f`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `anotherFloat` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#compareTo-basic -->
```java
System.out.println("1.5f compareTo 2.5f = " + Float.valueOf(1.5f).compareTo(Float.valueOf(2.5f)));
// => 1.5f compareTo 2.5f = -1
System.out.println("2.5f compareTo 1.5f = " + Float.valueOf(2.5f).compareTo(Float.valueOf(1.5f)));
// => 2.5f compareTo 1.5f = 1
System.out.println("1.5f compareTo 1.5f = " + Float.valueOf(1.5f).compareTo(Float.valueOf(1.5f)));
// => 1.5f compareTo 1.5f = 0
System.out.println("new Float(NaN) compareTo new Float(NaN) = "
        + new Float(Float.NaN).compareTo(new Float(Float.NaN)));
// => new Float(NaN) compareTo new Float(NaN) = 0
System.out.println("NaN compareTo Infinity = "
        + new Float(Float.NaN).compareTo(new Float(Float.POSITIVE_INFINITY)));
// => NaN compareTo Infinity = 1
System.out.println("+0.0f compareTo -0.0f = "
        + new Float(0.0f).compareTo(new Float(-0.0f)));
// => +0.0f compareTo -0.0f = 1
try {
    new Float(1.0f).compareTo(null);
} catch (NullPointerException ex) {
    System.out.println("compareTo(null) -> " + ex.getClass().getName());
// => compareTo(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#compareTo}}

## 参见

- {{Jref java.lang.Float#compare}}：静态版本，直接比较两个原始 `float`
- {{Jref java.lang.Float#equals}}：判断相等（与 `compareTo == 0` 口径一致）
- {{Jref java.lang.Comparable#compareTo}}：接口定义的比较契约
- [`Float`](../index.md) —— 这个类型的全部成员
