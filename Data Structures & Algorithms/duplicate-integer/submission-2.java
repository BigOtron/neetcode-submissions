class Solution {
    public boolean hasDuplicate(int[] nums) {
        LinkedList[] set = new LinkedList[1024];
        for (int i = 0; i < nums.length; i++) {
            int hash = nums[i] ^ (nums[i] >>> 16);
            int index = (1024 - 1) & hash;
            if (set[index] == null) {
                set[index] = new LinkedList();
                set[index].addToTail(nums[i]);
            } else {
                LinkedList list = set[index];
                Node temp = list.head;
                while (temp != null) {
                    if (temp.value == nums[i]) {
                        return true;
                    } else {
                        temp = temp.next;
                    }
                }
                list.addToTail(nums[i]);
            }
        }

        return false;
    }
}

class Node {
    int value;
    Node next;

    Node(int value) {
        this.value = value;
    }
}

class LinkedList {
    Node head;
    Node tail;

    void addToTail(int num) {
        Node node = new Node(num);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
    }
}