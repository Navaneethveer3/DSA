class FenwickTree {
    int n;
    int[] bit;  // Binary Indexed Tree array

    FenwickTree(int size) {
        n = size;
        bit = new int[n + 1]; // 1-indexed
    }

    // Point update: add 'val' at position 'index'
    void update(int index, int val) {
        for (int i = index + 1; i <= n; i += i & -i) {
            bit[i] += val;
        }
    }

    // Prefix query: sum of [0..index]
    int query(int index) {
        int sum = 0;
        for (int i = index + 1; i > 0; i -= i & -i) {
            sum += bit[i];
        }
        return sum;
    }

    // Range query: sum of [l..r]
    int queryRange(int l, int r) {
        return query(r) - query(l - 1);
    }
}



🧠 How to adapt this template
- Range sum queries (Leetcode 307)
- Use update(index, diff) to change a value.
- Use queryRange(l, r) to get sum in [l..r].
- Count of smaller numbers after self (Leetcode 315)
- Compress values.
- Traverse from right to left.
- Use query(index-1) to count how many smaller values seen.
- Use update(index, +1) to insert current value.
- Frequency queries / inversion count
- Same as above: treat BIT as a frequency table.
- query(x) gives count of numbers ≤ x.
- Other sum-like operations
- If you need min/max, BIT isn’t ideal — use Segment Tree.
- But for sums, counts, prefix totals, BIT is perfect.

✅ Complexity
- Update: O(log n)
- Query: O(log n)
- Space: O(n)

🧩 Mental model
- bit[i] stores partial sums for a range of length i & -i.
- Updates propagate upward, queries accumulate downward.
- It’s literally a prefix sum array with bit tricks to make updates efficient.

👉 With this one template, you can solve all sum/frequency prefix problems efficiently.
Would you like me to show a dry run of this BIT on [5,2,6,1] so you can see how updates and queries play out step by step?
