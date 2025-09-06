package com.Inmemory.BST;

public class NodeUtil {

    public static Node insert(Node root,int num){

        if(root==null){
            Node node=new Node(num);
            return node;
        }

        Node curr=root;
        if(root.getData()>num){
            root.setLeft(insert(root.getLeft(),num));
        }
        else if(root.getData()<num){
            root.setRight(insert(root.getRight(),num));
        }

        return root;
    }
    public static boolean search(Node root, int num){
        if(root==null){
            return false;
        }

        if(root.getData()>num){
            return search(root.getLeft(),num);
        }
        else if(root.getData()<num){
            return search(root.getRight(),num);
        }
        else {
            return true;
        }
    }
    public static void print(Node root){
        if(root==null){
            return;
        }
        print(root.getLeft());
        System.out.print(root.getData()+" ");
        print(root.getRight());
        return;
    }
}
