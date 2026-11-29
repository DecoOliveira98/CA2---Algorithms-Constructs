package model;

import java.util.*;

public class EmployeeTree {

    // One node of the tree: stores an employee and up to two children
    private static class Node {
        Employee data;
        Node left;
        Node right;

        Node(Employee data) {
            this.data = data;
        }
    }

    private Node root;
    private int count = 0;

    // Level-order insertion: fills left first, then right,
    // then moves on to the next node in level order
    public void insert(Employee employee) {
        Node newNode = new Node(employee);
        count++;

        if (root == null) {
            root = newNode;
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            if (current.left == null) {
                current.left = newNode;
                return;
            }
            if (current.right == null) {
                current.right = newNode;
                return;
            }
            // Both children are taken: check the next nodes in level order
            queue.add(current.left);
            queue.add(current.right);
        }
    }

    // Level-order traversal: returns one list of employees per level
    public List<List<Employee>> levelOrder() {
        List<List<Employee>> levels = new ArrayList<>();
        if (root == null) {
            return levels;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int nodesInThisLevel = queue.size();
            List<Employee> level = new ArrayList<>();

            for (int i = 0; i < nodesInThisLevel; i++) {
                Node node = queue.poll();
                level.add(node.data);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            levels.add(level);
        }
        return levels;
    }

    // Height = number of levels (a tree with only the root has height 1)
    public int height() {
        return levelOrder().size();
    }

    // Total number of nodes
    public int size() {
        return count;
    }
}