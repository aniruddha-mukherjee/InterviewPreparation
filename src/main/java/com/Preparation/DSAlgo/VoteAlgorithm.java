package com.Preparation.DSAlgo;


import java.util.*;

public class VoteAlgorithm {
    public static List<String> rankCandidates(List<List<String>> votes) {
        if(votes == null || votes.size() == 0)
            return Collections.emptyList();

        Map<String,Integer> candidateVoteCount = new HashMap<>();

        for (List<String> singleRoundVote: votes) {
            int weight = singleRoundVote.size();
            for(String singleVote: singleRoundVote) {
                Integer currentWeight = candidateVoteCount.getOrDefault(singleVote,0);
                Integer newWeight = currentWeight + weight;
                weight--;
                candidateVoteCount.put(singleVote,newWeight);
            }
        }

        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(candidateVoteCount.entrySet());

        sorted.sort((e1,e2) -> {
            int diff =  Integer.compare(e2.getValue(),e1.getValue());
            if (diff == 0)
                return Character.compare(e2.getKey().charAt(0), e1.getKey().charAt(0));
            return diff;
        });

        List<String> result  = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : sorted) {
            result.add(entry.getKey());
        }
        return result;
    }
}
