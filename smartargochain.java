class SegmentTree {

    int[] tree;
    int n;

    SegmentTree(int[] stock) {

        n = stock.length;
        tree = new int[4 * n];

        build(stock, 1, 0, n - 1);
    }

    void build(int[] stock, int node, int start, int end) {

        if (start == end) {
            tree[node] = stock[start];
        } else {

            int mid = (start + end) / 2;

            build(stock, 2 * node, start, mid);
            build(stock, 2 * node + 1, mid + 1, end);

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    int query(int node, int start, int end, int l, int r) {

        if (r < start || end < l)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
                + query(2 * node + 1, mid + 1, end, l, r);
    }

    int getTotalStock(int left, int right) {
        return query(1, 0, n - 1, left, right);
    }
}

public class smartargochain {

    public static void main(String[] args) {

        int[] warehouseStock = {120, 150, 100, 180, 200};

        System.out.println("Warehouse Stocks");
        System.out.println("W1 = 120");
        System.out.println("W2 = 150");
        System.out.println("W3 = 100");
        System.out.println("W4 = 180");
        System.out.println("W5 = 200");

        SegmentTree st = new SegmentTree(warehouseStock);

        int total = st.getTotalStock(0, 4);

        System.out.println("\nTotal Stock from Warehouse 1 to 5 = " + total);

        int partial = st.getTotalStock(1, 3);

        System.out.println("Total Stock from Warehouse 2 to 4 = " + partial);
    }
}