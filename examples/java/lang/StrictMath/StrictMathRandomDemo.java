public class StrictMathRandomDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("random-range");
        int count = 1000;
        int inRange = 0;
        for (int i = 0; i < count; i++) {
            double v = StrictMath.random();
            if (v >= 0.0 && v < 1.0) {
                inRange++;
            }
        }
        System.out.println("1000 次全部落在 [0.0, 1.0) -> " + (inRange == count));

        section("random-mapping");
        int draws = 100;
        boolean allBucketsValid = true;
        for (int i = 0; i < draws; i++) {
            int roll = (int) (StrictMath.random() * 6) + 1;
            if (roll < 1 || roll > 6) {
                allBucketsValid = false;
            }
        }
        System.out.println("映射到 1 到 6 的骰子点数后都在合法范围内 -> " + allBucketsValid);
        System.out.println("StrictMath.random() 的返回值永不为负 -> " + (StrictMath.random() >= 0.0));
        System.out.println("StrictMath.random() 的返回值永不为 1.0 -> " + (StrictMath.random() < 1.0));
    }
}
