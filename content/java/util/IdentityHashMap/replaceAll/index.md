---
title: replaceAll()
compat: java.util.IdentityHashMap#replaceAll
---

# replaceAll()

```java
public void replaceAll(java.util.function.BiFunction<? super K, ? super V, ? extends V> function)
```

## 描述

对 map 中每个条目的值执行给定的函数，并用函数的返回值替换原来的值，直到所有条目处理完毕或函数抛出异常为止。函数抛出的异常会原样传给调用方。`IdentityHashMap` 覆写了这个默认方法，直接遍历内部表；遍历期间如果 map 被结构修改，会抛出 `ConcurrentModificationException`。条目处理顺序没有保证。

官方默认实现（`Map` 接口）对此 map 等价于：

```java
// IdentityHashMap.replaceAll 的默认实现（Map 接口）等价于：
for (Map.Entry<K, V> entry : map.entrySet()) {
    entry.setValue(function.apply(entry.getKey(), entry.getValue()));
}
```

默认实现不保证此方法的同步性或原子性；任何提供原子性保证的实现都必须重写此方法并说明其并发性质。

## 参数

<dl class="api-list">
<dt><code>function</code></dt>
<dd>应用于每个条目的函数，接收键和当前值，返回要写入的新值；返回 <code>null</code> 会把值替换为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的 `function` 为 `null`，或替换值为 `null` 且此 map 不允许 `null` 值 | `NullPointerException` |
| 此 map 的条目集合迭代器不支持 `set` 操作 | `UnsupportedOperationException` |
| 替换值的类不允许存入此 map | `ClassCastException` |
| 替换值的类型不适合此 map（可选） | `ClassCastException` |
| 替换值或 `function` 为 `null` 且此 map 不允许 `null` 键或值（可选） | `NullPointerException` |
| 替换值的某个属性不允许存入此 map（可选） | `IllegalArgumentException` |
| 遍历过程中发现条目被移除 | `ConcurrentModificationException` |

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#replace-all -->
```java
String ra1 = new String("a");
String ra2 = new String("b");
IdentityHashMap<String, Integer> ram = new IdentityHashMap<String, Integer>();
ram.put(ra1, 1);
ram.put(ra2, 2);
ram.replaceAll((k, val) -> val * 10);
System.out.println("乘 10 后 ra1 -> " + ram.get(ra1) + ", ra2 -> " + ram.get(ra2));
// => 乘 10 后 ra1 -> 10, ra2 -> 20
ram.replaceAll((k, val) -> null);
System.out.println("全改为 null 后 ra1 -> " + ram.get(ra1) + ", containsKey: " + ram.containsKey(ra1));
// => 全改为 null 后 ra1 -> null, containsKey: true
try {
    ram.replaceAll(null);
} catch (NullPointerException e) {
    System.out.println("function 为 null 抛: " + e.getClass().getSimpleName());
// => function 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#replaceAll}}

## 参见

- {{Jref java.util.IdentityHashMap#forEach}}：只读遍历每个条目
- {{Jref java.util.IdentityHashMap#put}}：替换单个键的值
- [`IdentityHashMap`](../index.md)：这个类的全部成员
