---
title: trimToSize()
compat: java.util.ArrayList#trimToSize
---

# trimToSize()

`ArrayList` 的 **`trimToSize`** 把底层数组缩到刚好装下现有元素，把预留的空位还给内存。

```java
public void trimToSize()
```

它只动容量，不动内容：`size()` 和元素顺序完全不变，只是「还能再放几个而不扩容」变成 0。下一次 `add` 会重新触发扩容。

## 什么时候用

| 场景 | 说明 |
|---|---|
| 列表装了很多次、之后长期只读 | 容量常常比 `size()` 大 1.5 倍甚至更多，缩一下能省下可观内存 |
| 一次性大列表处理完并 `clear()` | `clear()` 只把元素置 `null`，数组还在；`trimToSize()` 才能真正还内存 |
| 列表还在频繁增删 | 不要用，每次 `add` 都要重新扩容，反而更慢 |

## 返回值

没有返回值，也不抛异常。当前容量已经等于 `size()` 时什么都不做。

## 示例

**缩掉多余容量**

<!-- doctest java/util/ArrayList/Iterate.java#trim-to-size -->
```java
ArrayList<Integer> trimmed = new ArrayList<Integer>(1000);
trimmed.add(1);
trimmed.add(2);
trimmed.trimToSize();
System.out.println("扔掉多余容量后: " + trimmed + "，size 不变 " + trimmed.size());
// => 扔掉多余容量后: [1, 2]，size 不变 2
```
<!-- /doctest -->

用 `new ArrayList<>(1000)` 造出来的列表只装了 2 个元素，`trimToSize()` 之后底层数组缩到 2 个位置，内容和 `size()` 都没变。

**清空后还内存**

```java
list.clear();
list.trimToSize();   // 只剩 clear 的话，底层数组还占着
```

## 版本兼容性

{{Compat java.util.ArrayList#trimToSize}}

## 参见

- {{Jref java.util.ArrayList#ensureCapacity}} —— 反方向：提前把容量撑大
- {{Jref java.util.ArrayList#clear}} —— 只删元素，不缩数组
- {{Jref java.util.ArrayList#size}} —— 缩到的目标就是它
