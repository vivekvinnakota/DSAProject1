public class TravelFlowSegmentTree {

    static int[] tree;

    static void build(int[] arr, int node, int start, int end) {

        if (start == end)
            tree[node] = arr[start];
        else {

            int mid = (start + end) / 2;

            build(arr, 2 * node, start, mid);
            build(arr, 2 * node + 1, mid + 1, end);

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    static int query(int node, int start,
                     int end, int l, int r) {

        if (r < start || end < l)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
                + query(2 * node + 1,
                mid + 1, end, l, r);
    }

    public static void main(String[] args) {

        int seats[] =
                {20,15,18,10,25,30,12,22};

        tree = new int[32];

        build(seats,1,0,seats.length-1);

        System.out.println(
                "Total Seats Available = "
                        + query(1,0,
                        seats.length-1,2,5));
    }
}