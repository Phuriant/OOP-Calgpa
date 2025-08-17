public class StringArguments {
    public static void main(String[] args) {
        if (args.length != 5) {
            System.out.println("Please enter exactly 5 numbers.");
            return;
        }

        int[] numbers = new int[5];

        // รับค่าและคูณด้วย 10
        for (int i = 0; i < 5; i++) {
            numbers[i] = Integer.parseInt(args[i]) * 10;
        }

        // แสดงค่าหลังคูณ
        System.out.println("Values after multiplying by 10:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // หาค่าสูงสุด ต่ำสุด และผลรวม
        int max = numbers[0];
        int min = numbers[0];
        int sum = 0;

        for (int num : numbers) {
            if (num > max) max = num;
            if (num < min) min = num;
            sum += num;
        }

        double avg = sum / 5.0;
        double median = (max + min) / 2.0;

        System.out.println("Max = " + max);
        System.out.println("Min = " + min);
        System.out.println(" [A]]Average = " + avg);
        System.out.println("[B]Median (Max + Min)/2 = " + median);

        // เปรียบเทียบค่าเฉลี่ยกับ median
        if (avg > median) {
            System.out.println("Average is greater than Median");
        } else if (avg < median) {
            System.out.println("Average is less than Median");
        } else {
            System.out.println("Average equals Median");
        }
    }
}
