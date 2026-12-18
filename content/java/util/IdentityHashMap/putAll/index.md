---
title: putAll()
compat: java.util.IdentityHashMap#putAll
---

# putAll()

```java
public void putAll(java.util.Map<? extends K, ? extends V> map)
```

## 描述

把指定 map 中的所有键值映射复制到当前 map。当前 map 中与参数 map 键引用相同的那些映射会被参数里的值替换；只复制键和值的引用，不复制对象本身。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要复制进当前 map 的键值映射所在的 map。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的 `map` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#put-all -->
```java
String pk = new String("k");
Map<String, String> source = new HashMap<String, String>();
source.put(pk, "from-src");
IdentityHashMap<String, String> target = new IdentityHashMap<String, String>();
target.put(pk, "old");
target.putAll(source);
System.out.println("同引用键被覆盖: " + target.get(pk) + ", size: " + target.size());
// => 同引用键被覆盖: from-src, size: 1
try {
    target.putAll(null);
} catch (NullPointerException e) {
    System.out.println("null map 抛: " + e.getClass().getSimpleName());
// => null map 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#putAll}}

## 参见

- {{Jref java.util.IdentityHashMap#put}}：写入单个键值映射
- {{Jref java.util.IdentityHashMap#IdentityHashMap}}：从已有 map 构造新的 identity hash map
- [`IdentityHashMap`](../index.md)：这个类的全部成员
