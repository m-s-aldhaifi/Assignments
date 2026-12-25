package assignment_1;

import java.util.Objects;

/**
 * Singly Linked List lab exercises (Questions 5 to 9).
 */
public class SinglyLinkedListTasks {

    public static class SinglyLinkedList<T> {

        private static class Node<T> {
            T data;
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
                tail = newNode;
            }
            size++;
        }

        public int size() {
            return size;
        }

        // Question 5: Write a function to concatenate two linked lists
        // Non-destructive concatenation: returns a new list without mutating either input list
        // (avoids aliasing bugs). Time: O(n + m). Note: in-place splicing via tail is O(1).
        public static <T> SinglyLinkedList<T> concatenate(
                SinglyLinkedList<T> first,
                SinglyLinkedList<T> second) {
            SinglyLinkedList<T> merged = new SinglyLinkedList<>();

            if (first != null) {
                Node<T> current = first.head;
                while (current != null) {
                    merged.addLast(current.data);
                    current = current.next;
                }
            }

            if (second != null) {
                Node<T> current = second.head;
                while (current != null) {
                    merged.addLast(current.data);
                    current = current.next;
                }
            }
            return merged;
        }

        // Question 6: Write a function to rotate a linked list to the right by k places,
        // where k is a non-negative integer. Time: O(n), Space: O(1).
        public void rotateRight(int k) {
            if (k < 0) {
                throw new IllegalArgumentException("k must be a non-negative integer.");
            }
            if (head == null || head.next == null || k == 0) {
                return;
            }

            int effectiveK = k % size;
            if (effectiveK == 0) {
                return;
            }

            int stepsToNewTail = size - effectiveK - 1;
            Node<T> newTail = head;
            for (int i = 0; i < stepsToNewTail; i++) {
                newTail = newTail.next;
            }

            Node<T> newHead = newTail.next;
            tail.next = head;     // Temporarily connect old tail to old head
            newTail.next = null;  // Break link at the new tail
            head = newHead;
            tail = newTail;
        }

        // Question 7: Write a function to search for an element in a singly linked list
        // and return its position (1-based). Returns -1 if not found.
        public int searchPosition(T target) {
            Node<T> current = head;
            int position = 1;
            while (current != null) {
                if (Objects.equals(current.data, target)) {
                    return position;
                }
                current = current.next;
                position++;
            }
            return -1;
        }

        // Question 8: Write a function to find the index of a given data value in a linked list.
        // Uses 0-based indexing; returns -1 if the data value is not found.
        public int indexOf(T value) {
            Node<T> current = head;
            int index = 0;
            while (current != null) {
                if (Objects.equals(current.data, value)) {
                    return index;
                }
                current = current.next;
                index++;
            }
            return -1;
        }

        // Question 9: Write a function to remove a node at a specific position (0-based)
        // from a singly linked list.
        public T removeAt(int position) {
            if (position < 0 || position >= size) {
                throw new IndexOutOfBoundsException(
                        "Position " + position + " is out of bounds for size " + size);
            }

            T removedData;
            if (position == 0) {
                removedData = head.data;
                head = head.next;
                if (head == null) {
                    tail = null;
                }
            } else {
                Node<T> prev = head;
                for (int i = 0; i < position - 1; i++) {
                    prev = prev.next;
                }
                Node<T> target = prev.next;
                removedData = target.data;
                prev.next = target.next;
                if (target == tail) {
                    tail = prev;
                }
            }
            size--;
            return removedData;
        }

        @Override
        public String toString() {
            if (head == null) {
                return "[]";
            }
            StringBuilder sb = new StringBuilder("[");
            Node<T> current = head;
            while (current != null) {
                sb.append(current.data).append(" -> ");
                current = current.next;
            }
            sb.append("null]");
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        SinglyLinkedList<Integer> list1 = new SinglyLinkedList<>();
        list1.addLast(10);
        list1.addLast(20);
        list1.addLast(30);

        SinglyLinkedList<Integer> list2 = new SinglyLinkedList<>();
        list2.addLast(40);
        list2.addLast(50);

        System.out.println("List 1: " + list1);
        System.out.println("List 2: " + list2);

        // Test Q5
        SinglyLinkedList<Integer> combined = SinglyLinkedList.concatenate(list1, list2);
        System.out.println("\n[Q5] Concatenated List: " + combined);

        // Test Q6
        combined.rotateRight(2);
        System.out.println("[Q6] After rotating right by 2: " + combined);

        // Test Q7 (1-based position)
        System.out.println("[Q7] 1-based position of 20: " + combined.searchPosition(20));
        System.out.println("[Q7] 1-based position of 99: " + combined.searchPosition(99));

        // Test Q8 (0-based index)
        System.out.println("[Q8] 0-based index of 20: " + combined.indexOf(20));
        System.out.println("[Q8] 0-based index of 99: " + combined.indexOf(99));

        // Test Q9 (0-based removal)
        Integer removed = combined.removeAt(2);
        System.out.println("[Q9] Removed element at position 2 (" + removed + "): " + combined);
    }
}