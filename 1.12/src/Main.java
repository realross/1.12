import java.util.Scanner;

class Program {


    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("ГОНИ имя ");
        String name = in.nextLine();

        System.out.println("привет, "+ name + "!");
        in.close();

    }
}
