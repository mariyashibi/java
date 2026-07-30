import java.util.Scanner;

public class CPUDriver {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter CPU price: ");
        double price = sc.nextDouble();

        System.out.print("Enter number of cores: ");
        int cores = sc.nextInt();

        sc.nextLine(); // buffer clear

        System.out.print("Enter processor manufacturer: ");
        String pman = sc.nextLine();

        System.out.print("Enter RAM size (GB): ");
        int memory = sc.nextInt();

        sc.nextLine(); // buffer clear

        System.out.print("Enter RAM manufacturer: ");
        String rman = sc.nextLine();

        // Object creation
        CPU cpu = new CPU(price);
        CPU.Processor processor = cpu.new Processor(cores, pman);
        CPU.RAM ram = new CPU.RAM(memory, rman);

        // Display
        System.out.println("\n--- CPU DETAILS ---");
        System.out.println("CPU Price: " + cpu.price);
        processor.displayProcessor();
        ram.displayRAM();

        sc.close();
    }
}
