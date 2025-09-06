package com.Preparation.DSAlgo;

import java.util.HashSet;
import java.util.Set;

import static com.Preparation.DSAlgo.PopularityService.EMPTY_STRING;

public class Node {
    private int voteCount;
    private final Set<String> contentIds;
    private Node prev, next;

    public Node(String contentId, int voteCount) {
        this.contentIds = new HashSet<>();
        this.voteCount = voteCount;
        contentIds.add(contentId);
        this.prev = null;
        this.next = null;
    }

    public Node getPrev() {
        return prev;
    }

    public Node getNext() {
        return next;
    }

    public void setPrev(Node prev) {
        this.prev = prev;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    public void addContent(String contentId) {
        this.contentIds.add(contentId);
    }

    public int removeContentId(String contentId) {
        this.contentIds.remove(contentId);
        return this.contentIds.size();
    }

    public String getContent() {
        if (this.contentIds.isEmpty())
            return EMPTY_STRING;
        return this.contentIds.iterator().next(); //return random contentId
    }

    public int getVoteCount() {
        return voteCount;
    }

    public void remove() {
        if (this.prev != null)
            this.prev.next = this.next;
        if (this.next != null)
            this.next.prev =  this.prev;
    }

    public boolean isEmpty() {
        return this.contentIds.isEmpty();
    }

    public void setVoteCount(int newCount) {
        this.voteCount = newCount;
    }

    public boolean adjustVoteCountIfPossible(String contentId, int newCount) {
        if (this.contentIds.contains(contentId) && this.contentIds.size() == 1) {
            this.voteCount = newCount;
            return true;
        }
        return false;
    }
}
