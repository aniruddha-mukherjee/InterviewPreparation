package com.Inmemory.BST;

public class BSTManager {
    private static final BSTManager INSTANCE = new BSTManager();
    private Node root = null;

    private BSTManager() {
    }

//    public static BSTManager getInstance() {
//        if (INSTANCE == null) {
//            synchronized (BSTManager.class) {
//                if (INSTANCE == null) {
//                    INSTANCE = new BSTManager();
//                }
//            }
//
//        }
//        return INSTANCE;

    //    }
    public static BSTManager getInstance() {
        return INSTANCE;
    }

    public Node insert(int num) {
        if (root == null) {
            root = new Node(num);
            return root;
        }
        return NodeUtil.insert(root, num);

    }

    public boolean search(int num) {

        return NodeUtil.search(root, num);
    }

    public void print() {
        if (root == null) {
            return;
        }
        NodeUtil.print(root);
    }

}
