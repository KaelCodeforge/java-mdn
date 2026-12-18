---
title: clone()
compat: java.util.Vector#clone
---

# clone()

```java
public Object clone()
```

## 描述

`Vector.clone()` 返回这个 `Vector` 的一份克隆。副本持有的是内部数据数组的拷贝，而不是原 `Vector` 的内部数组引用。

也就是说，修改副本的元素（增删、替换槽位）不会影响原对象，反之亦然。这是**浅拷贝**：元素对象本身没有被复制，原表和副本里对应位置指向同一个元素实例。

## 返回值

返回 `Object`，实际运行时类型是 `Vector<E>`，通常需要强转成 `Vector<E>` 才能调用泛型方法。副本与原对象不是同一个实例（`clone == original` 为 `false`），但两者包含相同的元素、顺序相同，所以 `equals` 为 `true`。副本的迭代器从干净的状态开始。

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#clone -->
```java
Vector<String> original = new Vector<String>(Arrays.asList("甲", "乙"));
Vector<String> cloneCopy = (Vector<String>) original.clone();
System.out.println("copy: " + cloneCopy + "，equals: " + cloneCopy.equals(original)
        + "，同一对象: " + (cloneCopy == original));
// => copy: [甲, 乙]，equals: true，同一对象: false
cloneCopy.add("丙");
cloneCopy.set(0, "改");
System.out.println("改 clone 后 copy=" + cloneCopy + "，原 original=" + original);
// => 改 clone 后 copy=[改, 乙, 丙]，原 original=[甲, 乙]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#clone}}

## 参见

- {{Jref java.util.Vector#Vector-Collection}} —— 用另一个集合的内容构造新表，同样得到独立拷贝
- {{Jref java.util.Vector#equals}} —— 判断两个表内容是否相同
- [`Vector`](../index.md) —— 这个类型的全部成员
