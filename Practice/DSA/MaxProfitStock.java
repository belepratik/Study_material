package DSA;

/**
 * Maximum Profit in Buy and Sell Stock
 * 
 * Problem: You are given an array where each element represents the stock price for a given day.
 * You need to find the maximum profit you can make by buying one share on one day and selling it on a future day.
 * If you cannot make any profit, return 0.
 * 
 * Example:
 * Input: prices = [7, 1, 5, 3, 6, 4]
 * Output: 5
 * Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6 - 1 = 5
 */
public class MaxProfitStock {

    /**
     * Brute Force Approach - O(n²)
     * Check every possible buy and sell combination
     */
    public static int maxProfitBruteForce(int[] prices) {
        if (prices == null || prices.length <= 1) {
            return 0;
        }

        int maxProfit = 0;
        
        for (int i = 0; i < prices.length - 1; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                int profit = prices[j] - prices[i];
                maxProfit = Math.max(maxProfit, profit);
            }
        }
        
        return maxProfit;
    }
    
    /**
     * Optimized One-Pass Solution - O(n)
     * Keep track of minimum price seen so far and maximum profit possible
     */
    public static int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) {
            return 0;
        }
        
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        
        for (int price : prices) {
            // If we find a new minimum price, update it
            if (price < minPrice) {
                minPrice = price;
            } 
            // Check if selling at current price gives better profit
            else {
                int currentProfit = price - minPrice;
                maxProfit = Math.max(maxProfit, currentProfit);
            }
        }
        
        return maxProfit;
    }
    
    /**
     * Follow-up: Find the best days to buy and sell
     * Returns an array [buyDay, sellDay] (0-indexed)
     */
    public static int[] bestBuySellDays(int[] prices) {
        if (prices == null || prices.length <= 1) {
            return new int[]{-1, -1}; // No valid buy-sell days
        }
        
        int minPriceDay = 0;
        int maxProfitDay = 0;
        int minPrice = prices[0];
        int maxProfit = 0;
        
        for (int i = 1; i < prices.length; i++) {
            // If we find a new minimum price, update it
            if (prices[i] < minPrice) {
                minPrice = prices[i];
                minPriceDay = i;
            } 
            // Check if selling at current price gives better profit
            else {
                int currentProfit = prices[i] - minPrice;
                if (currentProfit > maxProfit) {
                    maxProfit = currentProfit;
                    maxProfitDay = i;
                }
            }
        }
        
        // If no profit is possible
        if (maxProfit == 0) {
            return new int[]{-1, -1};
        }
        
        // Find the actual minimum day that gives the max profit
        int actualBuyDay = minPriceDay;
        for (int i = minPriceDay; i < maxProfitDay; i++) {
            if (prices[i] < prices[actualBuyDay]) {
                actualBuyDay = i;
            }
        }
        
        return new int[]{actualBuyDay, maxProfitDay};
    }
    
    public static void main(String[] args) {
        // Test case 1
        int[] prices1 = {7, 1, 5, 3, 6, 4};
        System.out.println("Test Case 1:");
        System.out.println("Prices: " + arrayToString(prices1));
        System.out.println("Max Profit (Brute Force): " + maxProfitBruteForce(prices1));
        System.out.println("Max Profit (Optimized): " + maxProfit(prices1));
        
        int[] bestDays = bestBuySellDays(prices1);
        if (bestDays[0] != -1) {
            System.out.println("Buy on day " + (bestDays[0] + 1) + " at price " + prices1[bestDays[0]]);
            System.out.println("Sell on day " + (bestDays[1] + 1) + " at price " + prices1[bestDays[1]]);
            System.out.println("Profit: " + (prices1[bestDays[1]] - prices1[bestDays[0]]));
        } else {
            System.out.println("No profit possible");
        }
        
        // Test case 2
        int[] prices2 = {7, 6, 4, 3, 1};
        System.out.println("\nTest Case 2:");
        System.out.println("Prices: " + arrayToString(prices2));
        System.out.println("Max Profit (Optimized): " + maxProfit(prices2));
        
        // Test case 3
        int[] prices3 = {2, 4, 1, 7, 5, 10};
        System.out.println("\nTest Case 3:");
        System.out.println("Prices: " + arrayToString(prices3));
        System.out.println("Max Profit (Optimized): " + maxProfit(prices3));
        
        bestDays = bestBuySellDays(prices3);
        if (bestDays[0] != -1) {
            System.out.println("Buy on day " + (bestDays[0] + 1) + " at price " + prices3[bestDays[0]]);
            System.out.println("Sell on day " + (bestDays[1] + 1) + " at price " + prices3[bestDays[1]]);
            System.out.println("Profit: " + (prices3[bestDays[1]] - prices3[bestDays[0]]));
        }
    }
    
    // Helper method to display arrays
    private static String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
