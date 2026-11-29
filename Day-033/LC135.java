class Solution {
    public int candy(int[] ratings) {
        int candies[] = new int [ratings.length];

        for(int i = 0; i < ratings.length; i++) {
            candies[i] = 1;
        }

        for(int i = 0; i < ratings.length - 1; i++) {
            if(ratings[i] < ratings[i+1] && candies[i] >= candies[i+1]) {
                candies[i+1] = candies[i] + 1;
            } else if(ratings[i] > ratings[i+1] && candies[i] <= candies[i+1]) {
                candies[i] = candies[i+1] + 1;
            }
        }

        for(int i = ratings.length - 1; i >= 1; i--) {
            if(ratings[i] < ratings[i-1] && candies[i] >= candies[i-1]) {
                candies[i-1] = candies[i] + 1;
            } else if(ratings[i] > ratings[i-1] && candies[i] <= candies[i-1]) {
                candies[i] = candies[i-1] + 1;
            }
        }

        int candy = 0;
        

        for(int i = 0; i < candies.length; i++) {
            candy += candies[i];
        }

        return candy;
    }
}