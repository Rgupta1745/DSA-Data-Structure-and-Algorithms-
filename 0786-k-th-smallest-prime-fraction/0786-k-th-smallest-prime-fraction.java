class Solution {

    public int[] kthSmallestPrimeFraction(int[] arr, int k) {

        int n = arr.length;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(
                (double) arr[a[0]] / arr[a[1]],
                (double) arr[b[0]] / arr[b[1]]
            )
        );

        // Add the first fraction of every group
        for(int j = 1; j < n; j++) {
            pq.offer(new int[]{0, j});
        }

        // Remove k-1 smallest fractions
        for(int i = 1; i < k; i++) {

            int[] curr = pq.poll();

            int numerator = curr[0];
            int denominator = curr[1];

            // Move to the next numerator
            if(numerator + 1 < denominator) {

                pq.offer(new int[]{
                    numerator + 1,
                    denominator
                });
            }
        }

        int[] ans = pq.poll();

        return new int[]{
            arr[ans[0]],
            arr[ans[1]]
        };
    }
}