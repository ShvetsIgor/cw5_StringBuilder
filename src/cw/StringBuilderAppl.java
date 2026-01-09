package cw;

public class StringBuilderAppl {
    public static void main(String[] args) {

        StringBuilder sb1 = new StringBuilder(); //capacity - кол-вл символов - по автомату дает 16. Размер (фактическое кол-во символов) - 0
        displaySizeAndCapacity(sb1);

        StringBuilder sb2 = new StringBuilder(120);
        displaySizeAndCapacity(sb2);

        String str = "Hello group 61-31!!!!!";
        StringBuilder sb3 = new StringBuilder(str);
        displaySizeAndCapacity(sb3);

        sb3.append(false); // append - добавляет массив в конец //false добавляется именно как слово
        System.out.println(sb3);
        displaySizeAndCapacity(sb3);

        sb3.append(" ").append(new char[] {'a', 'b', 'c'}).append(23.7890);
        System.out.println(sb3);
        displaySizeAndCapacity(sb3);

        System.out.println(sb3.charAt(8)); // выводит символ по индексу

        sb3.insert(5, "-------------"); //вставка с 5 индекса
        System.out.println(sb3);
        displaySizeAndCapacity(sb3);

        sb3.ensureCapacity(180);
        displaySizeAndCapacity(sb3);

        sb3.replace(5, 15, " ");
        System.out.println(sb3);
        displaySizeAndCapacity(sb3);

        System.out.println(sb3.reverse());

        sb3.trimToSize();
        displaySizeAndCapacity(sb3);

        sb3.append(false);
        displaySizeAndCapacity(sb3);


    }

    public static void displaySizeAndCapacity (StringBuilder s) {
        System.out.println("Size: " + s.length()); //в данном случае это длин ФАКТИЧЕСКОГО заполнения (а не вся длина массива)
        System.out.println("Capacity " + s.capacity()); // а это вместительность, которая увеличивается автоматически при достижении лимита
    }
}
