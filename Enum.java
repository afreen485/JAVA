/*In Java, enum (short for enumeration) is a special data type that defines a collection of constants. 
Enums are used to represent a fixed set of constants or predefined values, such as days of the week, months of the year, directions, etc.

Enums are more powerful than simple constants (i.e., public static final) because they provide a type-safe way to work with a fixed set of values.
 They can also have methods, fields, and constructors.*/
 public class Enum 
{
    enum Day 
    {
        SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY
    }

    public static void main(String[] args) 
    {
        Day today = Day.WEDNESDAY;

        System.out.println("Today is: " + today);

        switch (today) {
            case MONDAY:
                System.out.println("Start of the work week.");
                break;
            case WEDNESDAY:
                System.out.println("Midweek!");
                break;
            case FRIDAY:
                System.out.println("Almost weekend.");
                break;
            case SATURDAY:
                System.out.println("It's the weekend!");
                break;
            case SUNDAY:
                System.out.println("Holiday");
                break;
            default:
                System.out.println("Just another day.");
        }

        System.out.println("Days of the week:");
        for (Day day : Day.values()) {
            System.out.println(day);
        }
    }
}