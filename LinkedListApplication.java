import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    // Insert at beginning
    void insertBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        System.out.println("Inserted successfully");
    }

    // Insert at end
    void insertEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Inserted successfully");
    }

    // Insert at position
    void insertPosition(int data, int position) {
        Node newNode = new Node(data);

        if (position == 1) {
            newNode.next = head;
            head = newNode;
            System.out.println("Inserted successfully");
            return;
        }

        Node temp = head;

        for (int i = 1; temp != null && i < position - 1; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid position");
            return;
        }

        newNode.next = temp.next;
        temp.next = newNode;

        System.out.println("Inserted successfully");
    }

    // Delete beginning
    void deleteBeginning() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        head = head.next;
        System.out.println("First node deleted");
    }

    // Delete end
    void deleteEnd() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.next == null) {
            head = null;
            System.out.println("Last node deleted");
            return;
        }

        Node temp = head;

        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;

        System.out.println("Last node deleted");
    }

    // Delete by value
    void deleteValue(int value) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.data == value) {
            head = head.next;
            System.out.println("Deleted");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.data != value) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Element not found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Deleted");
        }
    }

    // Search
    void search(int value) {
        Node temp = head;
        int position = 1;

        while (temp != null) {
            if (temp.data == value) {
                System.out.println("Found at position: " + position);
                return;
            }

            temp = temp.next;
            position++;
        }

        System.out.println("Element not found");
    }

    // Update
    void update(int oldValue, int newValue) {
        Node temp = head;

        while (temp != null) {
            if (temp.data == oldValue) {
                temp.data = newValue;
                System.out.println("Updated successfully");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Element not found");
    }

    // Count nodes
    void count() {
        Node temp = head;
        int count = 0;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        System.out.println("Total nodes: " + count);
    }

    // Reverse linked list
    void reverse() {
        Node prev = null;
        Node current = head;
        Node next;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        head = prev;

        System.out.println("List reversed");
    }

    // Display
    void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        System.out.print("Linked List: ");

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }
}

public class LinkedListApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList list = new LinkedList();

        int choice;

        do {
            System.out.println("\n===== LINKED LIST MENU =====");
            System.out.println("1.Insert Beginning");
            System.out.println("2.Insert End");
            System.out.println("3.Insert Position");
            System.out.println("4.Delete Beginning");
            System.out.println("5.Delete End");
            System.out.println("6.Delete By Value");
            System.out.println("7.Search");
            System.out.println("8.Update");
            System.out.println("9.Count Nodes");
            System.out.println("10.Reverse");
            System.out.println("11.Display");
            System.out.println("12.Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.print("Enter value: ");
                    list.insertBeginning(sc.nextInt());
                    break;

                case 2:
                    System.out.print("Enter value: ");
                    list.insertEnd(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter value: ");
                    int val = sc.nextInt();

                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();

                    list.insertPosition(val, pos);
                    break;

                case 4:
                    list.deleteBeginning();
                    break;

                case 5:
                    list.deleteEnd();
                    break;

                case 6:
                    System.out.print("Enter value to delete: ");
                    list.deleteValue(sc.nextInt());
                    break;

                case 7:
                    System.out.print("Enter value to search: ");
                    list.search(sc.nextInt());
                    break;

                case 8:
                    System.out.print("Old value: ");
                    int oldVal = sc.nextInt();

                    System.out.print("New value: ");
                    int newVal = sc.nextInt();

                    list.update(oldVal, newVal);
                    break;

                case 9:
                    list.count();
                    break;

                case 10:
                    list.reverse();
                    break;

                case 11:
                    list.display();
                    break;

                case 12:
                    System.out.println("Program exited");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 12);

        sc.close();
    }
}