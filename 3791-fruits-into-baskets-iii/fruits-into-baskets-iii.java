
    // public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
    //     ArrayList<Integer> list = new ArrayList<>();
    //     int n = fruits.length;
    //     int cnt = n;
    //     for (int a:baskets){
    //         list.add(a);
    //     }
    //     for(int i=0;i<n;i++){
    //         int j=0;
    //         while(list.get(j)<=fruits[i]&& j<n-1){
    //             j++;
    //         }
    //         if(list.get(j)>fruits[i]){
                
    //             list.remove(j);
                
    //         }
    //     }
    //     return cnt;
        
    // }
    
    // public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
    //     ArrayList<Integer> list = new ArrayList<>();

    //     int n = fruits.length;
    //     int cnt = n;

    //     for (int a : baskets) {
    //         list.add(a);
    //     }

    //     for (int i = 0; i < n; i++) {
    //         int j = 0;

    //         while (j < list.size() && list.get(j) < fruits[i]) {
    //             j++;
    //         }

    //         if (j < list.size()) {
    //             list.remove(j);
    //             cnt--;
    //         }
    //     }

    //     return cnt;
    // }
// }
class Solution {
    int[] tree;
    int size;

    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int n = baskets.length;
        size = n;
        tree = new int[4 * n];

        build(baskets, 0, 0, n - 1);

        int cnt = 0;

        for (int fruit : fruits) {
            if (!place(fruit, 0, 0, n - 1)) {
                cnt++;
            }
        }

        return cnt;
    }

    void build(int[] baskets, int node, int start, int end) {
        if (start == end) {
            tree[node] = baskets[start];
            return;
        }

        int mid = (start + end) / 2;

        build(baskets, 2 * node + 1, start, mid);
        build(baskets, 2 * node + 2, mid + 1, end);

        tree[node] = Math.max(
            tree[2 * node + 1],
            tree[2 * node + 2]
        );
    }

    boolean place(int fruit, int node, int start, int end) {

        if (tree[node] < fruit) {
            return false;
        }

        if (start == end) {
            tree[node] = 0;
            return true;
        }

        int mid = (start + end) / 2;

        boolean placed;

        if (tree[2 * node + 1] >= fruit) {
            placed = place(fruit, 2 * node + 1, start, mid);
        } else {
            placed = place(fruit, 2 * node + 2, mid + 1, end);
        }

        tree[node] = Math.max(
            tree[2 * node + 1],
            tree[2 * node + 2]
        );

        return placed;
    }
}
