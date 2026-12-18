import java.util.Arrays;

/** Cloneable：标记接口，允许 Object.clone 做逐字段复制 */
public class CloneableJob113 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Point implements Cloneable {
        int x;
        int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public Point clone() {
            try {
                return (Point) super.clone();
            } catch (CloneNotSupportedException e) {
                throw new AssertionError(e);
            }
        }
    }

    static class Box implements Cloneable {
        int[] data;

        Box(int[] data) {
            this.data = data;
        }

        @Override
        public Box clone() {
            try {
                return (Box) super.clone();
            } catch (CloneNotSupportedException e) {
                throw new AssertionError(e);
            }
        }
    }

    static class Plain {
        protected Object copy() throws CloneNotSupportedException {
            return super.clone();
        }
    }

    public static void main(String[] args) {
        section("marker-only");
        Point point = new Point(1, 2);
        System.out.println("point instanceof Cloneable: " + (point instanceof Cloneable));
        System.out.println("Cloneable 自己声明的方法数: " + Cloneable.class.getDeclaredMethods().length);
        Object array = new int[]{1, 2, 3};
        System.out.println("int[] instanceof Cloneable: " + (array instanceof Cloneable));

        section("override-clone");
        Point copy = point.clone();
        System.out.println("copy != point: " + (copy != point));
        System.out.println("copy 字段: (" + copy.x + ", " + copy.y + ")");

        section("shallow-copy");
        int[] data = {1, 2, 3};
        Box box = new Box(data);
        Box boxCopy = box.clone();
        System.out.println("boxCopy != box: " + (boxCopy != box));
        System.out.println("共享同一个 int[] 引用: " + (boxCopy.data == box.data));
        boxCopy.data[0] = 99;
        System.out.println("修改副本后原对象: " + Arrays.toString(box.data));

        section("array-clone");
        int[] numbers = {10, 20, 30};
        int[] numbersCopy = numbers.clone();
        numbersCopy[0] = 99;
        System.out.println("numbers: " + Arrays.toString(numbers));
        System.out.println("numbersCopy: " + Arrays.toString(numbersCopy));

        section("not-cloneable");
        Plain plain = new Plain();
        try {
            plain.copy();
        } catch (CloneNotSupportedException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName());
        }
    }
}
