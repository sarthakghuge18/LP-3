// package daa;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

class Item {
    int value;
    float weight;
    Item(int v, float w) { this.value = v; this.weight = w; }
}

public class A3 {

    private static double fractionalKnapsack(int[] values, float[] weights, int W) {
        Item[] items = new Item[values.length];
        for (int i = 0; i < values.length; i++) items[i] = new Item(values[i], weights[i]);

        Arrays.sort(items, new Comparator<Item>() {
            public int compare(Item a, Item b) {
                double r1 = (double) a.value / a.weight;
                double r2 = (double) b.value / b.weight;
                return Double.compare(r2, r1); // descending
            }
        });

        double profit = 0.0;
        float rem = W;
        int i = 0;

        while (i < items.length && rem > 0) {
            if (items[i].weight <= rem) {
                profit += items[i].value;
                rem -= items[i].weight;
                i++;
            } else {
                double fraction = (double) rem / items[i].weight;
                profit += items[i].value * fraction;
                break;
            }
        }
        return profit;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of items: ");
        int n = sc.nextInt();

        int[] val = new int[n];
        float[] wt = new float[n];

        System.out.println("Enter values: ");
        for (int i = 0; i < n; i++) val[i] = sc.nextInt();

        System.out.println("Enter weights: ");
        for (int i = 0; i < n; i++) wt[i] = sc.nextFloat();

        System.out.println("Enter knapsack capacity: ");
        int W = sc.nextInt();

        double result = fractionalKnapsack(val, wt, W);
        System.out.println("Maximum profit: " + result);
        sc.close();
    }
}
