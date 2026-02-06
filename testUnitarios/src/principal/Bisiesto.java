package principal;
public class Bisiesto{

public static boolean isBisiesto(int year) {
    return (year % 4 == 0) && ((year % 100 != 0) || (year % 400 == 0));
}
}