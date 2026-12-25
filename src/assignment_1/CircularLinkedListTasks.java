package assignment_1;

import java.util.Objects;

/**
 * Circular Linked List lab exercises (Questions 13 to 16).
 * Implemented with a single tail pointer where head is always tail.next.
 */
public class CircularLinkedListTasks {

    public static class CircularLinkedList<T> {

        private static class Node<T> {
            T data;
            Node<T> next;

            Node(T data) {
                this.data = data;
            }
        }

        public static final class SplitResult<T> {
            public final CircularLinkedList<T> firstHalf;
            public final CircularLinkedList<T> secondHalf;

            public SplitResult(CircularLinkedList<T> firstHalf, CircularLinkedList<T> secondHalf) {
                this.firstHalf = firstHalf;
                this.secondHalf = secondHalf;
            }
        }

        private Node<T> tail;
        private int size;

        public void addLast(T data) {
            insertAt(size, data);
        }

        public int size() {
            return size;
        }

        // Question 13: Write a function to insert a node at a specific position (0-based)
        // in a circular linked list. Valid positions: [0, size].
        public void insertAt(int position, T data) {
            if (position < 0 || position > size) {
                throw new IndexOutOfBoundsException(
                        "Position " + position + " is out of bounds for size " + size);
            }

            Node<T> newNode = new Node<>(data);
            if (tail == null) {
                newNode.next = newNode;
                tail = newNode;
            } else if (position == 0) {
                newNode.next = tail.next;
                tail.next = newNode;
            } else if (position == size) {
                newNode.next = tail.next;
                tail.next = newNode;
                tail = newNode;
            } else {
                Node<T> prev = tail.next;
                for (int i = 0; i < position - 1; i++) {
                    prev = prev.next;
                }
                newNode.next = prev.next;
                prev.next = newNode;
            }
            size++;
        }

        // Question 14: Write a function to delete a node from a specific position (0-based)
        // in a circular linked list. Valid positions: [0, size - 1].
        public T deleteAt(int position) {
            if (position < 0 || position >= size) {
                throw new IndexOutOfBoundsException(
                        "Position " + position + " is out of bounds for size " + size);
            }

            T removedData;
            if (size == 1) {
                removedData = tail.data;
                tail = null;
            } else if (position == 0) {
                Node<T> head = tail.next;
                removedData = head.data;
                tail.next = head.next;
            } else {
                Node<T> prev = tail.next;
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

        // Question 15: Write a function to search for an element in a circular linked list.
        // Returns 0-based index, or -1 if not found.
        public int search(T target) {
            if (tail == null) {
                return -1;
            }

            Node<T> head = tail.next;
            Node<T> current = head;
            int index = 0;

            do {
                if (Objects.equals(current.data, target)) {
                    return index;
                }
                current = current.next;
                index++;
            } while (current != head);

            return -1;
        }

        // Question 16: Write a function to split a circular linked list into two halves.
        // Uses slow & fast pointers (O(n) time, O(1) extra space).
        // When size is odd, the extra node goes into the first half.
        // Clears the original list afterward to avoid shared mutable nodes.
        public SplitResult<T> splitIntoTwoHalves() {
            CircularLinkedList<T> firstHalf = new CircularLinkedList<>();
            CircularLinkedList<T> secondHalf = new CircularLinkedList<>();

            if (tail == null) {
                return new SplitResult<>(firstHalf, secondHalf);
            }

            Node<T> head = tail.next;
            if (size == 1) {
                firstHalf.tail = head;
                head.next = head;
                firstHalf.size = 1;
                this.tail = null;
                this.size = 0;
                return new SplitResult<>(firstHalf, secondHalf);
            }

            Node<T> slow = head;
            Node<T> fast = head;
            while (fast.next != head && fast.next.next != head) {
                fast = fast.next.next;
                slow = slow.next;
            }

            Node<T> secondHead = slow.next;
            Node<T> oldTail = this.tail;

            // Close first half: head -> ... -> slow -> head
            slow.next = head;
            firstHalf.tail = slow;
            firstHalf.size = (this.size + 1) / 2;

            // Close second half: secondHead -> ... -> oldTail -> secondHead
            oldTail.next = secondHead;
            secondHalf.tail = oldTail;
            secondHalf.size = this.size - firstHalf.size;

            // Detach original wrapper
            this.tail = null;
            this.size = 0;

            return new SplitResult<>(firstHalf, secondHalf);
        }

        @Override
        public String toString() {
            if (tail == null) {
                return "[]";
            }
            StringBuilder sb = new StringBuilder("[");
            Node<T> head = tail.next;
            Node<T> current = head;
            do {
                sb.append(current.data).append(" -> ");
                current = current.next;
            } while (current != head);
            sb.append("(head)]");
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        CircularLinkedList<Integer> cll = new CircularLinkedList<>();
        cll.addLast(10);
        cll.addLast(20);
        cll.addLast(40);
        System.out.println("Initial CLL: " + cll);

        // Test Q13
        cll.insertAt(2, 30);
        cll.insertAt(0, 5);
        System.out.println("[Q13] After inserting 30 at index 2 and 5 at index 0: " + cll);

        // Test Q14
        Integer removedHead = cll.deleteAt(0);
        Integer removedTail = cll.deleteAt(cll.size() - 1);
        System.out.println("[Q14] Deleted head (" + removedHead + ") and tail (" + removedTail + "): " + cll);

        // Test Q15
        System.out.println("[Q15] Index of 20: " + cll.search(20));
        System.out.println("[Q15] Index of 99: " + cll.search(99));

        // Test Q16 (Odd count: 5 nodes -> 3 + 2)
        cll.addLast(40);
        cll.addLast(50);
        System.out.println("\n[Q16] Before odd split (" + cll.size() + " nodes): " + cll);
        CircularLinkedList.SplitResult<Integer> oddSplit = cll.splitIntoTwoHalves();
        System.out.println("      First Half  (" + oddSplit.firstHalf.size() + "): " + oddSplit.firstHalf);
        System.out.println("      Second Half (" + oddSplit.secondHalf.size() + "): " + oddSplit.secondHalf);

        // Test Q16 (Even count: 4 nodes -> 2 + 2)
        CircularLinkedList<Integer> evenList = new CircularLinkedList<>();
        evenList.addLast(1);
        evenList.addLast(2);
        evenList.addLast(3);
        evenList.addLast(4);
        System.out.println("\n[Q16] Before even split (" + evenList.size() + " nodes): " + evenList);
        CircularLinkedList.SplitResult<Integer> evenSplit = evenList.splitIntoTwoHalves();
        System.out.println("      First Half  (" + evenSplit.firstHalf.size() + "): " + evenSplit.firstHalf);
        System.out.println("      Second Half (" + evenSplit.secondHalf.size() + "): " + evenSplit.secondHalf);
    }
}