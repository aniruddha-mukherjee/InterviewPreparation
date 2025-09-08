package com.Preparation.Code.Design.AgentRating;

import java.util.HashMap;
import java.util.Map;

public class AgentRating {
    //private Agent agent;
    private long ratingSum;
    private long ratingCount;

    private Map<Integer, Integer> ratingsMap ;

    public AgentRating() {
      //  this.agent = agent;
        this.ratingSum =0;
        this.ratingCount=0;
        this.ratingsMap = new HashMap<>();
    }

    public void giveRating(int no) {
        if (no <1 || no >5)
            throw new IllegalArgumentException("Invalid Rating");
        this.ratingCount++;
        this.ratingSum+=no;
        int existingValue = this.ratingsMap.getOrDefault(no,0);
        this.ratingsMap.put(no, existingValue +1);
    }

    public double getAverageRating() {
        double average = this.ratingSum / (double) this.ratingCount;
        return Math.round(average * 100.00)/100.00;
    }

   /*
    public double getMedianRating() {
        int medianIdx =  this.ratingCount/2;
        int cumSum= 0;
        int i=1;
        for(i=1;i<=5;i++) {
            cumSum += ratingsMap.get(i);
            if(medianIdx > cumSum)
                continue;
            else
                break;
        }
        if (this.ratingCount %2 == 1) {
            //odd
            medianIdx = medianIdx +1;
            if (cumSum>medianIdx) {
                return i;
            } else {
                return i+1;
            }
        } else {
            //even
            int firstNumber = i;
            int secondNumber;
            if (cumSum>medianIdx+1) {
                secondNumber = i;
            } else {
                secondNumber = i+1;
            }
            return Math.round( (firstNumber+secondNumber)/2.00 * 100.00/ 100.00);
        }
    }
    */

    public double getMedianRating(){
        long count = this.ratingCount;
        if (count == 0 )
            return 0.0;
        long t1, t2=0;

        if (count%2 ==1 ){ //odd
            t1= t2= (count+1) / 2;
        } else {
            t1 = count/2;
            t2 =  t1+1;
        }

        long cumSum = 0, m1 = -1, m2 = -1;

        for(int rating = 1; rating<=5; rating++) {
            long frequency = this.ratingsMap.getOrDefault(rating,0);
            cumSum += frequency;
            if (m1 ==-1 && cumSum >= t1)
                m1= rating;
            if (m2== -1 && cumSum >= t2)
                m2= rating;
            if (m1 != -1 && m2 != -1)
                break;
        }
        double median = (m1 + m2) / 2.0;
        return roundOff(median);
    }

    private double roundOff(Double d) {
        return Math.round( d * 100.00) / 100.00;
    }

}
