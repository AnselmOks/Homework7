public class Main {
    public static void main(String[] args) {

        //Задача 1
        System.out.println("Задача 1");
        int firstFriday = 2;
        for (int i = 1; i <= 31; i++) {
            if ((i - firstFriday) % 7 == 0)
                System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет");
        }

        //Задача 2
        System.out.println("Задача 2");
        int distance = 42195;

        System.out.println("Вариант 1");
        int passDistance = 0;
        do {
            passDistance += 500;
            if ((distance - passDistance) > 0)
                System.out.println("Держитесь, осталось " + (distance - passDistance) + " метров");
        } while (passDistance <= distance);

        System.out.println("Вариант 2");
        for (passDistance = 0; passDistance <= distance; passDistance += 500) {
            if ((distance - passDistance) > 0 && passDistance > 0)
                System.out.println("Держитесь, осталось " + (distance - passDistance) + " метров");
        }

        //Задача 3
        System.out.println("Задача 3");

        System.out.println("Вариант 1");
        int budget = 1000;
        int daysCount = 1;
        while (budget >= 100) {
            if (daysCount % 5 == 0) {
                daysCount++;
                continue;
            }
            budget -= 100;
            if (budget >= 100) daysCount++;
        }
        System.out.println("Бюджета хватит на " + daysCount + " дней");

        System.out.println("Вариант 2");
        budget = 1000;
        for (daysCount = 1; budget >= 100; daysCount++) {
            if (daysCount % 5 == 0) continue;
            budget -= 100;
            if (budget < 100) break;
        }
        System.out.println("Бюджета хватит на " + daysCount + " дней");

        //Задача 4
        System.out.println("Задача 4");
        int month = 0;
        double total = 0;
        while (true) {
            total += 15000;
            if (month > 0 && (month % 6 == 0)) {
                total = total + total * 0.07;
            }
            System.out.printf("Месяц %d, накопления %.2f", month, total);
            System.out.println();
            if (total >= 12000000) break;
            month++;
        }

        //Задача 5
        System.out.println("Задача 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;

        while (charge < 100 && overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                System.out.println("Перегрев");
                overheats++;
                if (overheats > 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд " + charge + "%");
                    break;
                }
                minute++;
                continue;
            }
            charge += 2;
        }
        System.out.println("Время зарядки " + minute + " минут");

    }
}