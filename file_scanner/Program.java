package exemplos_2.file_scanner;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class Program {

    public static void main(String[] args) {

            File file = new File("C:\\Users\\Aluno_Tarde\\gb_filho do tiago\\gb.txt");
            Scanner sc = null;

            try {
                sc = new Scanner(file);

                while (sc.hasNextLine()) {
                    System.out.println(sc.nextLine());
                }

            } catch (IOException e) {
                System.out.println("Erro: " + e.getMessage());

            } finally {
                if (sc != null) {
                    sc.close();

                }
            }
        }
    }

