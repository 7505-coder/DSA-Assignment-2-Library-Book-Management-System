import java.util.*;

// Node class for Linked List
class Book {
    int id;
    String title;
    String author;
    boolean isIssued;
    Book next;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
        this.next = null;
    }
}

// Linked List to manage books
class BookList {
    Book head;

    void addBook(int id, String title, String author) {
        Book newBook = new Book(id, title, author);
        if (head == null) {
            head = newBook;
        } else {
            Book temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newBook;
        }
        System.out.println("Book added successfully!");
    }

    void deleteBook(int id) {
        if (head == null) return;
        if (head.id == id) {
            head = head.next;
            System.out.println("Book deleted successfully!");
            return;
        }
        Book prev = head, temp = head.next;
        while (temp != null && temp.id != id) {
            prev = temp;
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Book not found!");
            return;
        }
        prev.next = temp.next;
        System.out.println("Book deleted successfully!");
    }

    Book searchBook(int id) {
        Book temp = head;
        while (temp != null) {
            if (temp.id == id) return temp;
            temp = temp.next;
        }
        return null;
    }

    void displayBooks() {
        if (head == null) {
            System.out.println("No books available!");
            return;
        }
        Book temp = head;
        System.out.println("\nLibrary Books:");
        while (temp != null) {
            System.out.println("ID: " + temp.id + ", Title: " + temp.title +
                    ", Author: " + temp.author + ", Issued: " + (temp.isIssued ? "Yes" : "No"));
            temp = temp.next;
        }
    }
}

// Transaction and Stack
class Transaction {
    String type;
    int bookId;
    Transaction(String type, int bookId) {
        this.type = type;
        this.bookId = bookId;
    }
}

class TransactionStack {
    Stack<Transaction> stack = new Stack<>();

    void push(String type, int bookId) {
        stack.push(new Transaction(type, bookId));
    }

    Transaction pop() {
        if (stack.isEmpty()) return null;
        return stack.pop();
    }

    void displayStack() {
        if (stack.isEmpty()) {
            System.out.println("No transactions to undo.");
            return;
        }
        System.out.println("Recent Transactions:");
        for (Transaction t : stack) {
            System.out.println(t.type + " Book ID: " + t.bookId);
        }
    }
}

// Main driver
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookList list = new BookList();
        TransactionStack stack = new TransactionStack();

        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display Books");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Undo Last Transaction");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    list.addBook(id, title, author);
                    break;

                case 2:
                    System.out.print("Enter Book ID to delete: ");
                    int delId = sc.nextInt();
                    list.deleteBook(delId);
                    break;

                case 3:
                    System.out.print("Enter Book ID to search: ");
                    int sid = sc.nextInt();
                    Book b = list.searchBook(sid);
                    if (b != null)
                        System.out.println("Book found: " + b.title + " by " + b.author);
                    else
                        System.out.println("Book not found!");
                    break;

                case 4:
                    list.displayBooks();
                    break;

                case 5:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();
                    Book bookToIssue = list.searchBook(issueId);
                    if (bookToIssue != null && !bookToIssue.isIssued) {
                        bookToIssue.isIssued = true;
                        stack.push("Issued", issueId);
                        System.out.println("Book issued successfully!");
                    } else {
                        System.out.println("Book not found or already issued!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    Book bookToReturn = list.searchBook(returnId);
                    if (bookToReturn != null && bookToReturn.isIssued) {
                        bookToReturn.isIssued = false;
                        stack.push("Returned", returnId);
                        System.out.println("Book returned successfully!");
                    } else {
                        System.out.println("Book not found or not issued!");
                    }
                    break;

                case 7:
                    Transaction last = stack.pop();
                    if (last == null) {
                        System.out.println("No transaction to undo!");
                    } else {
                        Book target = list.searchBook(last.bookId);
                        if (target != null) {
                            if (last.type.equals("Issued")) {
                                target.isIssued = false;
                                System.out.println("Undo successful — Book unissued!");
                            } else {
                                target.isIssued = true;
                                System.out.println("Undo successful — Book reissued!");
                            }
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
