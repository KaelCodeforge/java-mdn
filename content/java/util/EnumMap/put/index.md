---
title: put()
compat: java.util.EnumMap#put
---

# put()

```java
public V put(K key, V value)
```

## 描述

`EnumMap` 的 **`put`** 把指定值与指定键关联起来；如果原本已有该键的映射，就用新值替换旧值。

键必须属于创建 map 时指定的枚举类型，且不能为 `null`；值可以为 `null`。写入按枚举常量的序号直接定位到数组下标，是常数时间操作。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>与值关联的键，必须是本表枚举类型的常量，不能为 <code>null</code>。</dd>
<dt><code>value</code></dt>
<dd>与键关联的值，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回该键之前关联的值；如果之前没有该键的映射，返回 `null`。返回 `null` 也可能是之前该键就映射到 `null`，此时无法仅凭返回值区分新增与覆盖，需要时先查 {{Jref java.util.EnumMap#containsKey}}。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 键为 `null` | `NullPointerException` |
| 键不是本表的枚举类型（通过原始类型调用时可能出现） | `ClassCastException` |

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#put-basic -->
```java
EnumMap<Day, String> p = new EnumMap<Day, String>(Day.class);
System.out.println("首次 put 返回 = " + p.put(Day.MON, "写代码"));
// => 首次 put 返回 = null
System.out.println("覆盖 put 返回旧值 = " + p.put(Day.MON, "开会"));
// => 覆盖 put 返回旧值 = 写代码
System.out.println("值可以为 null, 返回 = " + p.put(Day.TUE, null));
// => 值可以为 null, 返回 = null
System.out.println("覆盖 null 值返回 = " + p.put(Day.TUE, "评审"));
// => 覆盖 null 值返回 = null
try {
    p.put(null, "x");
} catch (NullPointerException e) {
    System.out.println("null 键抛 " + e.getClass().getSimpleName());
// => null 键抛 NullPointerException
}
try {
    Map raw = p;
    raw.put(Color.RED, "x");
} catch (ClassCastException e) {
    System.out.println("别的枚举类型抛 " + e.getClass().getSimpleName());
// => 别的枚举类型抛 ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#put}}

## 参见

- {{Jref java.util.EnumMap#get}} —— 按键取值
- {{Jref java.util.EnumMap#putAll}} —— 批量写入
- {{Jref java.util.EnumMap#remove}} —— 删除映射
- [`EnumMap`](../index.md) —— 这个类型的全部成员
