import java.util.LinkedList;
import java.util.LinkedList;
import java.util.Queue;
    public class Examles{

// =====================================================
// EXAMPLE 1: PRINTER QUEUE
// =====================================================
class PrinterQueue {
    public static void main(String[] args) {
        Queue<String> printer = new LinkedList<>();

        // Documents are sent to the printer
        printer.add("Report.pdf");
        printer.add("Notes.docx");
        printer.add("Photo.png");

        System.out.println("Jobs waiting: " + printer);
        System.out.println("Next to print: " + printer.peek());

        // Print the first job
        System.out.println("Printing: " + printer.remove());

        System.out.println("Jobs left: " + printer.size());
        System.out.println("Queue now: " + printer);
    }
}


        // =====================================================
// EXAMPLE 2: WHATSAPP OFFLINE MESSAGES
// =====================================================
        class WhatsAppMessages {
            public static void main(String[] args) {
                Queue<String> messages = new LinkedList<>();

                // Messages wait while the friend is offline
                messages.offer("Salaam!");
                messages.offer("Are you coming to class?");
                messages.offer("The lab starts at 10.");

                System.out.println("Messages waiting: " + messages.size());

                // Deliver messages in the same order
                String msg;
                while ((msg = messages.poll()) != null) {
                    System.out.println("Delivered: " + msg);
                }

                System.out.println("Is the queue empty? " + messages.isEmpty());
            }
        }


        // =====================================================
// EXAMPLE 3: QUEUE OF NUMBERS
// =====================================================
        class NumberQueue {
            public static void main(String[] args) {
                Queue<Integer> numbers = new LinkedList<>();

                numbers.add(5);
                numbers.add(10);
                numbers.add(15);
                numbers.add(20);

                System.out.println("Queue: " + numbers);

                // Remove two numbers from the front
                int a = numbers.remove();
                int b = numbers.remove();

                System.out.println("Removed: " + a + " and " + b);

                numbers.add(25);
                System.out.println("Queue: " + numbers);

                // Add up the remaining numbers
                int sum = 0;
                while (!numbers.isEmpty()) {
                    sum += numbers.remove();
                }

                System.out.println("Sum of remaining: " + sum);
            }
        }


        // =====================================================
// EXAMPLE 4: CLINIC PATIENTS (EMPTY QUEUE SAFETY)
// =====================================================
        class ClinicQueue {
            public static void main(String[] args) {
                Queue<String> patients = new LinkedList<>();

                patients.add("Farah");
                patients.add("Sahra");

                // The doctor tries to see 3 patients
                for (int i = 1; i <= 3; i++) {
                    if (!patients.isEmpty()) {
                        System.out.println("Doctor sees: " + patients.remove());
                    } else {
                        System.out.println("No patients waiting.");
                    }
                }

                // Safe methods on an empty queue
                System.out.println("peek(): " + patients.peek());
                System.out.println("poll(): " + patients.poll());
            }
        }


        // =====================================================
// MAIN CLASS
// Run this class to execute all four examples.
// Each example above is also a separate class with
// its own main() method.
// =====================================================
        public class QueueExamples {
            public static void main(String[] args) {
                System.out.println("===== EXAMPLE 1: PRINTER QUEUE =====");
                PrinterQueue.main(args);

                System.out.println("\n===== EXAMPLE 2: WHATSAPP MESSAGES =====");
                WhatsAppMessages.main(args);

                System.out.println("\n===== EXAMPLE 3: NUMBER QUEUE =====");
                NumberQueue.main(args);

                System.out.println("\n===== EXAMPLE 4: CLINIC PATIENTS =====");
                ClinicQueue.main(args);
            }

            }