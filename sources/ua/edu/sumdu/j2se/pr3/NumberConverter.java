package ua.edu.sumdu.j2se.pr3;

/**
 * Клас для перетворення цілих чисел у їхнє текстове представлення.
 */
public class NumberConverter {

    /**
     * Конвертує ціле число у діапазоні від -999 до 999 у текстовий формат.
     *
     * @param number ціле число для конвертації
     * @return текстове представлення числа або повідомлення про помилку
     */
    public String convert(int number) {
        if (number < -999 || number > 999) {
            return "Помилка: число " + number + " поза діапазоном [-999, 999].";
        }

        if (number == 0) {
            return "нуль";
        }

        String result = "";

        if (number < 0) {
            result += "мінус ";
            number = Math.abs(number);
        }

        int hundreds = number / 100;
        int tens = (number % 100) / 10;
        int units = number % 10;

        // Сотні
        switch (hundreds) {
            case 1: result += "сто "; break;
            case 2: result += "двісті "; break;
            case 3: result += "триста "; break;
            case 4: result += "чотириста "; break;
            case 5: result += "п'ятсот "; break;
            case 6: result += "шістсот "; break;
            case 7: result += "сімсот "; break;
            case 8: result += "вісімсот "; break;
            case 9: result += "дев'ятсот "; break;
        }

        // Десятки та Одиниці
        if (tens == 1) {
            switch (units) {
                case 0: result += "десять"; break;
                case 1: result += "одинадцять"; break;
                case 2: result += "дванадцять"; break;
                case 3: result += "тринадцять"; break;
                case 4: result += "чотирнадцять"; break;
                case 5: result += "п'ятнадцять"; break;
                case 6: result += "шістнадцять"; break;
                case 7: result += "сімнадцять"; break;
                case 8: result += "вісімнадцять"; break;
                case 9: result += "дев'ятнадцять"; break;
            }
        } else {
            switch (tens) {
                case 2: result += "двадцять "; break;
                case 3: result += "тридцять "; break;
                case 4: result += "сорок "; break;
                case 5: result += "п'ятдесят "; break;
                case 6: result += "шістдесят "; break;
                case 7: result += "сімдесят "; break;
                case 8: result += "вісімдесят "; break;
                case 9: result += "дев'яносто "; break;
            }
            switch (units) {
                case 1: result += "один"; break;
                case 2: result += "два"; break;
                case 3: result += "три"; break;
                case 4: result += "чотири"; break;
                case 5: result += "п'ять"; break;
                case 6: result += "шість"; break;
                case 7: result += "сім"; break;
                case 8: result += "вісім"; break;
                case 9: result += "дев'ять"; break;
            }
        }

        return result.trim();
    }
}