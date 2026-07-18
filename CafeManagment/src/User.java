class OrderLinkedList {
    private Node head; // The first node of the linked list, which stores the first order.
    private int orderCounter; // A counter to generate unique order IDs.

    // Constructor to initialize the linked list
    public OrderLinkedList() {
        this.head = null; // Initially, head is null
        this.orderCounter = 1; // Start order IDs from 1.
    }

    // Method to add a new order to the linked list
    public void addOrder(String dish, int orderID, String orderDetails, int totalPrice, String address, int paymentMethod) {
        // Create a new node with the given order details
        Node newNode = new Node(orderID, orderDetails);

        // If the list is empty (head is null), the new node becomes the head of the list
        if (head == null) {
            head = newNode;
        } else {
            // Otherwise, traverse the list until the end and add the new node at the end
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next; // Move to the next node
            }
            temp.next = newNode; // Add the new node after the last node
        }
    }

    // Inner Node class to represent each order in the linked list
    private static class Node {
        int orderID; // Store the unique order ID
        String orderDetails; // Store the details of the order (dish, total price, etc.)
        Node next; // Reference to the next node in the list (null if it's the last node)

        // Constructor for creating a new node with order ID and details
        public Node(int orderID, String orderDetails) {
            this.orderID = orderID;
            this.orderDetails = orderDetails;
            this.next = null; // Initially, the next node is null
        }
    }
}
