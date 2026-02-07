package newpackage;

/**
 *
 * @author mohammed
 */

import java.util.*;
import java.util.function.Consumer;

public class BinaryTree<E> {

    private class Node {

        E value;
        Node left, right;

        Node(E value) {
            this.value = value;
        }
    }

    private Node root;

    public void add(E value, Comparator<E> c) {
        root = addRec(root, value, c);
    }

    private Node addRec(Node current, E value, Comparator<E> c) {
        if (current == null) {
            return new Node(value);
        }

        if (c.compare(value, current.value) < 0) {
            current.left = addRec(current.left, value, c);
        } else {
            current.right = addRec(current.right, value, c);
        }
        return current;
    }

    public boolean contains(E value, Comparator<E> c) {
        return containsRec(root, value, c);
    }

    private boolean containsRec(Node current, E value, Comparator<E> c) {
        if (current == null) {
            return false;
        }
        int cmp = c.compare(value, current.value);
        if (cmp == 0) {
            return true;
        }
        return cmp < 0
                ? containsRec(current.left, value, c)
                : containsRec(current.right, value, c);
    }

    public void delete(E value, Comparator<E> c) {
        root = deleteRec(root, value, c);
    }

    private Node deleteRec(Node current, E value, Comparator<E> c) {
        if (current == null) {
            return null;
        }

        int cmp = c.compare(value, current.value);
        if (cmp < 0) {
            current.left = deleteRec(current.left, value, c);
        } else if (cmp > 0) {
            current.right = deleteRec(current.right, value, c);
        } else {
            if (current.left == null) {
                return current.right;
            }
            if (current.right == null) {
                return current.left;
            }

            Node smallest = findMin(current.right);
            current.value = smallest.value;
            current.right = deleteRec(current.right, smallest.value, c);
        }
        return current;
    }

    private Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public void inOrder(Consumer<E> action) {
        inOrderRec(root, action);
    }

    private void inOrderRec(Node node, Consumer<E> action) {
        if (node != null) {
            inOrderRec(node.left, action);
            action.accept(node.value);
            inOrderRec(node.right, action);
        }
    }

    public void preOrder(Consumer<E> action) {
        preOrderRec(root, action);
    }

    private void preOrderRec(Node node, Consumer<E> action) {
        if (node != null) {
            action.accept(node.value);
            preOrderRec(node.left, action);
            preOrderRec(node.right, action);
        }
    }

    public void postOrder(Consumer<E> action) {
        postOrderRec(root, action);
    }

    private void postOrderRec(Node node, Consumer<E> action) {
        if (node != null) {
            postOrderRec(node.left, action);
            postOrderRec(node.right, action);
            action.accept(node.value);
        }
    }

    public void breadthTraverse(Consumer<E> action) {
        if (root == null) {
            return;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node node = queue.poll();
            action.accept(node.value);
            if (node.left != null) {
                queue.add(node.left);
            }
            if (node.right != null) {
                queue.add(node.right);
            }
        }
    }

    public void rangeSearch(E min, E max, Comparator<E> c, Consumer<E> action) {
        rangeSearchRec(root, min, max, c, action);
    }

    private void rangeSearchRec(Node node, E min, E max, Comparator<E> c, Consumer<E> action) {
        if (node == null) {
            return;
        }
        if (c.compare(min, node.value) < 0) {
            rangeSearchRec(node.left, min, max, c, action);
        }
        if (c.compare(min, node.value) <= 0 && c.compare(max, node.value) >= 0) {
            action.accept(node.value);
        }
        if (c.compare(max, node.value) > 0) {
            rangeSearchRec(node.right, min, max, c, action);
        }
    }

    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }
}
