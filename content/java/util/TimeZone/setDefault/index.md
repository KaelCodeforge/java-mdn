---
title: setDefault()
compat: java.util.TimeZone#setDefault
---

# setDefault()

```java
public static void setDefault(java.util.TimeZone zone)
```

## 描述

`TimeZone` 的 **`setDefault`** 是静态方法，用来设置 {{Jref java.util.TimeZone#getDefault}} 返回的默认时区。传入的 `zone` 会被缓存；传入 `null` 则清除缓存的默认时区，下次 `getDefault` 时重新检测。

它**不会**修改系统属性 `user.timezone`。注意缓存的是传入对象本身（`getDefault` 返回它的克隆），如果之后继续修改这个对象，默认时区的规则也会跟着变，如果不希望如此请先克隆再传入。

## 参数

<dl class="api-list">
<dt><code>zone</code></dt>
<dd>新的默认时区；传 <code>null</code> 表示清除缓存，让下次 <code>getDefault</code> 重新按系统属性、平台时区和 GMT 的顺序确定默认时区。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器且其 `checkPermission` 拒绝 `PropertyPermission("user.timezone", "write")` | `SecurityException` |

## 示例

<!-- doctest java/util/TimeZone/TimeZoneJob055.java#setDefault-basic -->
```java
TimeZone saved = TimeZone.getDefault();
TimeZone.setDefault(TimeZone.getTimeZone("GMT+08:00"));
System.out.println("设置后 getDefault().getID(): " + TimeZone.getDefault().getID());
// => 设置后 getDefault().getID(): GMT+08:00
TimeZone.setDefault(null);
TimeZone afterClear = TimeZone.getDefault();
System.out.println("setDefault(null) 清空缓存后重新得到非 null: " + (afterClear != null));
// => setDefault(null) 清空缓存后重新得到非 null: true
TimeZone.setDefault(saved);
System.out.println("恢复后 ID 与原来一致: " + TimeZone.getDefault().getID().equals(saved.getID()));
// => 恢复后 ID 与原来一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TimeZone#setDefault}}

## 参见

- {{Jref java.util.TimeZone#getDefault}} —— 读取默认时区（返回克隆）
- {{Jref java.util.TimeZone#getTimeZone}} —— 按 ID 构造要设置的时区
- {{Jref java.util.TimeZone#clone}} —— 不想影响原对象时先克隆
- [`TimeZone`](../index.md) —— 这个类型的全部成员
