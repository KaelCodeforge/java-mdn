---
title: putAll()
compat: java.util.AbstractMap#putAll
---

# putAll()

```java
public void putAll(java.util.Map<? extends K, ? extends V> map)
```

## 描述

把指定 map 的**全部映射**复制到当前 map 中（可选操作）。本次调用的效果等价于：对指定 map 中从键 `k` 到值 `v` 的每个映射，在本 map 上调用一次 `put(k, v)`。如果操作进行期间指定 map 被修改，则本操作的行为未定义。`AbstractMap` 的默认实现遍历参数 map 的 `entrySet()`，对每个条目调用一次本 map 的 {{Jref java.util.AbstractMap#put}}。

因此：如果子类没有重写 `put`（即 map 是只读的），而传入的 map 非空，这个调用就会抛 `UnsupportedOperationException`；传入的 map 为空时，循环一次也不执行，不会抛异常。如果参数 map 中有与当前 map 相同的键，对应的值会被覆盖。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要复制进来的映射集合；其中的键和值类型必须是本 map 键值类型的子类型。不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本 map 不支持 `put` 且参数 map 非空 | `UnsupportedOperationException` |
| 参数 map 中某个键或值的类不允许存入本 map | `ClassCastException` |
| 参数 map 为 `null`，或其中包含本 map 不允许的 `null` 键或值 | `NullPointerException` |
| 参数 map 中某个键或值的属性不允许存入本 map | `IllegalArgumentException` |

## 示例

可修改的 `ModifiableMap` 复制后覆盖了同名键；只读的 `FixedMap` 传入非空 map 时抛异常，传入空 map 则什么都不发生：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#putAll -->
```java
ModifiableMap<String, Integer> pa = new ModifiableMap<String, Integer>();
pa.put("a", 1);
Map<String, Integer> more = new LinkedHashMap<String, Integer>();
more.put("a", 10);
more.put("b", 20);
pa.putAll(more);
System.out.println("putAll 后: " + pa);
// => putAll 后: {a=10, b=20}
FixedMap<String, Integer> fixed = new FixedMap<String, Integer>();
fixed.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
try {
    fixed.putAll(more);
} catch (UnsupportedOperationException e) {
    System.out.println("只读 map putAll 非空 map 抛: " + e.getClass().getSimpleName());
// => 只读 map putAll 非空 map 抛: UnsupportedOperationException
}
try {
    fixed.putAll(new LinkedHashMap<String, Integer>());
    System.out.println("putAll 空 map 不抛异常，仍是: " + fixed);
// => putAll 空 map 不抛异常，仍是: {a=1}
} catch (UnsupportedOperationException e) {
    System.out.println("不该出现");
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#putAll}}

## 参见

- {{Jref java.util.AbstractMap#put}} —— 写入单个映射，`putAll` 默认实现逐个调用它
- {{Jref java.util.AbstractMap#clear}} —— 清空全部映射
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
