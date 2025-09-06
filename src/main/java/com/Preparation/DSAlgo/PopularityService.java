package com.Preparation.DSAlgo;

import java.util.HashMap;

public class PopularityService {
    public static final String EMPTY_STRING = "";
    private final HashMap<String, Node> idToBucket;
    private Node head, tail;
    private Node oneVote;

    public PopularityService() {
        this.idToBucket = new HashMap<>();
        this.head = null;
        this.tail = null;
        this.oneVote = null;
    }

    private boolean isEmpty() {
        return head == null && tail == null;
    }

    private void addFirstNode(Node node) {
        this.head = node;
        this.tail = node;
        this.oneVote = head;
    }

    private void insertAfterNode(Node currentNode, String contentId, int newCount) {
        Node newNode = generateNewNode(contentId, newCount);
        //update the pointers
        if (currentNode != null)
            newNode.setNext(currentNode.getNext());
        newNode.setPrev(currentNode);
        if (currentNode != null)
            currentNode.setNext(newNode);
        if (newNode.getNext() != null) newNode.getNext().setPrev(newNode);

        checkAndUpdateTail(currentNode, newNode);
        currentNode = removeContentFromNode(currentNode, contentId);
    }

    private void insertBeforeNode(Node currentNode, String contentId, int newCount) {
        Node newNode = generateNewNode(contentId, newCount);
        //update the pointers
        newNode.setNext(currentNode);
        newNode.setPrev(currentNode.getPrev());
        if (currentNode != null)
            currentNode.setPrev(newNode);

        if (newNode.getPrev() != null) newNode.getPrev().setNext(newNode);

        checkAndUpdateHead(currentNode, newNode);
        currentNode = removeContentFromNode(currentNode,contentId);

    }

    private Node generateNewNode(String contentId, int newCount) {
        Node newNode = new Node(contentId, newCount);
        this.idToBucket.put(contentId, newNode);

        if (oneVote == null && newCount ==1)
            oneVote = newNode;
        return newNode;
    }

    private void checkAndUpdateTail(Node currentNode, Node newNode) {
        if (this.tail == currentNode) this.tail = newNode;
    }

    private void checkAndUpdateHead(Node currentNode, Node newNode) {
        if (this.head == currentNode) this.head = newNode;
    }

    public void increase(String contentId) {
        if (!this.idToBucket.containsKey(contentId)) {
            if (isEmpty()) { //init
                Node newNode = generateNewNode(contentId, 1);
                addFirstNode(newNode);
            } else {
                if (oneVote != null) {
                    oneVote.addContent(contentId);
                    idToBucket.put(contentId, oneVote);
                } else {
                    moveContentToPrevNode(contentId, 1, this.head);
                }

            }
        } else {
            Node identifiedNode = this.idToBucket.get(contentId);
            int count = identifiedNode.getVoteCount();
            int newCount = count + 1;
            moveContentToNextNode(contentId, newCount, identifiedNode);
        }

    }

    private void moveContentToNextNode(String contentId, int newCount, Node identifiedNode) {
        Node nextNode = identifiedNode.getNext();
        if (nextNode == null || (nextNode != null && nextNode.getVoteCount() > newCount)) {
            if (identifiedNode.adjustVoteCountIfPossible(contentId, newCount)) {
                if (oneVote == identifiedNode)
                    resetOneVoteNode();
            } else
                insertAfterNode(identifiedNode, contentId, newCount);
            return;
        }

        if (nextNode.getVoteCount() == newCount) {
            removeContentFromNode(identifiedNode, contentId);
            nextNode.addContent(contentId);
            this.idToBucket.put(contentId, nextNode);
        }
    }

    private void resetOneVoteNode() {
        oneVote = null;
    }

    private Node removeContentFromNode(Node node, String contentId ) {
        int remainingContentCount = node.removeContentId(contentId);
        if (this.idToBucket.get(contentId) == node)
            this.idToBucket.remove(contentId);
         if (remainingContentCount == 0) {
             removeNode(node);
             return null;
         }
         return node;
    }


    private void removeNode(Node identifiedNode) {
        if (!identifiedNode.isEmpty()) 
            return;

        Node newHead = identifiedNode.getPrev() == null ? identifiedNode.getNext() : identifiedNode.getPrev();
        checkAndUpdateHead(identifiedNode, newHead);

        Node newTail = identifiedNode.getNext() == null ? identifiedNode.getPrev() : identifiedNode.getNext();
        checkAndUpdateTail(identifiedNode, newTail);
        if (oneVote == identifiedNode)
            resetOneVoteNode();

        identifiedNode.remove();
    }

    public void decrease(String contentId) {
        if (!this.idToBucket.containsKey(contentId)) {
            //nothing to do
        } else {
            Node identifiedNode = this.idToBucket.get(contentId);
            int count = identifiedNode.getVoteCount();
            int newCount = count - 1;
            if (newCount == 0)
                removeContentFromNode(identifiedNode, contentId);
            else
                moveContentToPrevNode(contentId, newCount, identifiedNode);
        }
    }

    private void moveContentToPrevNode(String contentId, int newCount, Node identifiedNode) {
        Node prevNode = identifiedNode.getPrev();
        if (prevNode == null || (prevNode != null && prevNode.getVoteCount() < newCount)) {
            if (identifiedNode.adjustVoteCountIfPossible(contentId, newCount)) {
                if (oneVote == identifiedNode)
                    resetOneVoteNode();
            } else
                insertBeforeNode(identifiedNode, contentId, newCount);
            return;
        }

        if (prevNode.getVoteCount() == newCount) {
           removeContentFromNode(identifiedNode, contentId);
            prevNode.addContent(contentId);
            this.idToBucket.put(contentId, prevNode);
        }
    }

    public String getMostPopular() {
        if (isEmpty()) return EMPTY_STRING;

        return this.tail.getContent();
    }
}
