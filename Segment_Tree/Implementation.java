class SegmentTree {
    int n;
    int[] tree;

    // You can replace this with long[], custom Node[], etc. depending on what you store
    SegmentTree(int size) {
        n = size;
        tree = new int[4 * n]; // safe size
    }

    // Merge function: define how two child nodes combine
    int merge(int leftVal, int rightVal) {
        // Example: sum
        return leftVal + rightVal;

        // For min: return Math.min(leftVal, rightVal);
        // For max: return Math.max(leftVal, rightVal);
        // For frequency counts: return leftVal + rightVal;
    }

    // Build from array
    void build(int[] arr, int node, int l, int r) {
        if (l == r) {
            tree[node] = arr[l];
            return;
        }
        int mid = (l + r) / 2;
        build(arr, 2*node+1, l, mid);
        build(arr, 2*node+2, mid+1, r);
        tree[node] = merge(tree[2*node+1], tree[2*node+2]);
    }

    // Point update
    void update(int node, int l, int r, int idx, int val) {
        if (l == r) {
            tree[node] = val; // or += val if frequency
            return;
        }
        int mid = (l + r) / 2;
        if (idx <= mid) update(2*node+1, l, mid, idx, val);
        else update(2*node+2, mid+1, r, idx, val);
        tree[node] = merge(tree[2*node+1], tree[2*node+2]);
    }

    // Range query
    int query(int node, int l, int r, int ql, int qr) {
        if (qr < l || ql > r) return identity(); // identity element
        if (ql <= l && r <= qr) return tree[node];
        int mid = (l + r) / 2;
        int leftAns = query(2*node+1, l, mid, ql, qr);
        int rightAns = query(2*node+2, mid+1, r, ql, qr);
        return merge(leftAns, rightAns);
    }

    // Identity element depends on operation
    int identity() {
        // For sum: return 0
        // For min: return +∞
        // For max: return -∞
        return 0;
    }
}



🧠 How this becomes “common”
- Merge function → defines the operation (sum, min, max, gcd, frequency).
- Identity element → defines the neutral value for out‑of‑range queries.
- Update logic → point update vs. range update (with lazy propagation).
The skeleton (build, update, query) never changes. You only swap out the merge and identity depending on the problem.

🚀 Variants you can handle with this one template
- Range sum queries → merge = sum, identity = 0.
- Range min queries → merge = min, identity = +∞.
- Range max queries → merge = max, identity = −∞.
- Frequency counts (like Leetcode 315) → merge = sum, identity = 0, update = increment.
- Lazy propagation for range updates → extend with a lazy[] array, but the skeleton remains the same.

👉 With this template, you don’t need to relearn Segment Tree for each variant. You just plug in the right merge function and identity element.
Would you like me to extend this into a lazy propagation version as well, so you can handle range updates (like “add +5 to all elements in [l,r]”) using the same skeleton?
