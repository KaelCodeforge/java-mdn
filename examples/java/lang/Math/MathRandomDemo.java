public class MathRandomDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("random-range");
        int count = 1000;
        boolean inRange = true;
        double min = Double.POSITIVE_INFINITY;
        double max = Double.NEGATIVE_INFINITY;
        int negativeSign = 0;
        for (int i = 0; i < count; i++) {
            double value = Math.random();
            if (!(value >= 0.0 && value < 1.0)) {
                inRange = false;
            }
            if (Double.doubleToRawLongBits(value) < 0) {
                negativeSign++;
            }
            if (value < min) {
                min = value;
            }
            if (value > max) {
                max = value;
            }
        }
        System.out.println(count + " 次 Math.random() 都在 [0.0, 1.0) 内 -> " + inRange);
        System.out.println("最小的一次 >= 0.0 -> " + (min >= 0.0) + "，最大的一次 < 1.0 -> " + (max < 1.0));
        System.out.println("符号位为负的次数 -> " + negativeSign);

        section("random-dice");
        boolean diceOk = true;
        int[] hits = new int[6];
        for (int i = 0; i < 6000; i++) {
            int die = (int) (Math.random() * 6) + 1;
            if (die < 1 || die > 6) {
                diceOk = false;
            } else {
                hits[die - 1]++;
            }
        }
        System.out.println("6000 次掷骰子结果都在 1..6 -> " + diceOk);
        System.out.println("每个点数都至少出现过一次 -> " + (hits[0] > 0 && hits[1] > 0 && hits[2] > 0
                && hits[3] > 0 && hits[4] > 0 && hits[5] > 0));
    }
}
