package assignment_1;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Doubly Linked List lab exercises (Questions 10 to 12).
 */
public class DoublyLinkedListTasks {

    public static class DoublyLinkedList<T> {

        private static class Node<T> {
            T data;
            Node<T> prev;
            Node<T> next;

            Node(T data) {
                this.data = data;
            }
        }

        private Node<T> head;
        private Node<T> tail;
        private int size;

        public void addLast(T data) {
            Node<T> newNode = new Node<>(data);
            if (tail == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
            size++;
        }

        public int size() {
            return size;
        }

        // Question 10: Write a function to remove duplicate elements from a doubly linked list.
        // Uses a HashSet for O(n) time and O(n) space (works on unsorted lists as well).
        // (For O(1) extra space, nested loops can be used at O(n^2) time.)
        public void removeDuplicates() {
            Set<T> seen = new HashSet<>();
            Node<T> current = head;

            while (current != null) {
                Node<T> nextNode = current.next;
                if (!seen.add(current.data)) {
                    Node<T> prevNode = current.prev;
                    if (prevNode != null) {
                        prevNode.next = nextNode;
                    } else {
                        head = nextNode;
                    }
                    if (nextNode != null) {
                        nextNode.prev = prevNode;
                    } else {
                        tail = prevNode;
                    }
                    size--;
                }
                current = nextNode;
            }
        }

        // Question 11: Write a function to traverse a doubly linked list in reverse
        // and print all the elements. Time: O(n), Space: O(1).
        public void printReverse() {
            if (tail == null) {
                System.out.println("[]");
                return;
            }

            StringBuilder sb = new StringBuilder("[");
            Node<T> current = tail;
            while (current != null) {
                sb.append(current.data);
                if (current.prev != null) {
                    sb.append(" <-> ");
                }
                current = current.prev;
            }
            sb.append("]");
            System.out.println(sb);
        }

        // Question 12: Write a function to search for an element in a doubly linked list.
        // Returns the 0-based index of the first matching element, or -1 if not found.
        public int search(T target) {
            Node<T> current = head;
            int index = 0;
            while (current != null) {
                if (Objects.equals(current.data, target)) {
                    return index;
                }
                current = current.next;
                index++;
            }
            return -1;
        }

        @Override
        public String toString() {
            if (head == null) {
                return "[]";
            }
            StringBuilder sb = new StringBuilder("[");
            Node<T> current = head;
            while (current != null) {
                sb.append(current.data);
                if (current.next != null) {
                    sb.append(" <-> ");
                }
                current = current.next;
            }
            sb.append("]");
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        DoublyLinkedList<Integer> dll = new DoublyLinkedList<>();
        dll.addLast(15);
        dll.addLast(42);
        dll.addLast(15);
        dll.addLast(8);
        dll.addLast(42);
        dll.addLast(42);
        dll.addLast(23);

        System.out.println("Original DLL: " + dll);

        // Test Q10
        dll.removeDuplicates();
        System.out.println("[Q10] After removing duplicates: " + dll);

        // Test Q11
        System.out.print("[Q11] Reverse traversal: ");
        dll.printReverse();

        // Test Q12
        System.out.println("[Q12] Index of 8: " + dll.search(8));
        System.out.println("[Q12] Index of 100: " + dll.search(100));
    }
}