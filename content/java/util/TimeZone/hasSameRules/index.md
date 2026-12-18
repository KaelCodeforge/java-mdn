---
title: hasSameRules()
compat: java.util.TimeZone#hasSameRules
---

# hasSameRules()

```java
public boolean hasSameRules(java.util.TimeZone other)
```

## 描述

`TimeZone` 的 **`hasSameRules`** 判断当前时区与另一个时区是否有相同的规则和偏移：也就是说，两者最多只有 ID 不同。

默认实现比较原始偏移和是否使用夏令时（`getRawOffset()` 与 `useDaylightTime()`）。内置的规则实现还会比较完整的夏令时规则历史，因此即使两个时区当前的原始偏移和"是否使用夏令时"看起来相同，只要规则来源不同也可能返回 `false`；而要判断同一时区只改了 ID 的情况，结果通常是 `true`。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要与之比较的 <code>TimeZone</code> 对象。为 <code>null</code> 时返回 <code>false</code>。</dd>
</dl>

## 返回值

返回 `boolean`：`other` 不为 `null` 且与本时区规则、偏移一致时返回 `true`，否则返回 `false`。`other` 为 `null` 一律返回 `false`。

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#hasSameRules-basic -->
```java
TimeZone shBase = TimeZone.getTimeZone("Asia/Shanghai");
TimeZone sameRules = (TimeZone) shBase.clone();
sameRules.setID("Asia/Chongqing");
System.out.println("只有 ID 不同: " + shBase.hasSameRules(sameRules));
// => 只有 ID 不同: true
System.out.println("GMT+08:00 与 GMT+08:00 的两个实例: "
        + TimeZone.getTimeZone("GMT+08:00").hasSameRules(TimeZone.getTimeZone("GMT+08:00")));
// => GMT+08:00 与 GMT+08:00 的两个实例: true
System.out.println("原始偏移不同: "
        + TimeZone.getTimeZone("GMT+08:00").hasSameRules(TimeZone.getTimeZone("GMT+09:00")));
// => 原始偏移不同: false
TimeZone phoenix = TimeZone.getTimeZone("America/Phoenix");
TimeZone denver = TimeZone.getTimeZone("America/Denver");
System.out.println("Phoenix 与 Denver 原始偏移相同但夏令时规则不同: " + phoenix.hasSameRules(denver));
// => Phoenix 与 Denver 原始偏移相同但夏令时规则不同: false
System.out.println("参数为 null: " + shBase.hasSameRules(null));
// => 参数为 null: false
SimpleTimeZone s1 = new SimpleTimeZone(8 * 3600000, "ZoneA");
SimpleTimeZone s2 = new SimpleTimeZone(8 * 3600000, "ZoneB");
System.out.println("SimpleTimeZone 同规则不同 ID: " + s1.hasSameRules(s2));
// => SimpleTimeZone 同规则不同 ID: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#hasSameRules}}

## 参见

- {{Jref java.util.TimeZone#getRawOffset}} —— 参与比较的原始偏移
- {{Jref java.util.TimeZone#useDaylightTime}} —— 参与比较的夏令时使用标记
- {{Jref java.util.TimeZone#clone}} —— 克隆后只改 ID，`hasSameRules` 仍为 `true`
- [`TimeZone`](../index.md) —— 这个类型的全部成员
