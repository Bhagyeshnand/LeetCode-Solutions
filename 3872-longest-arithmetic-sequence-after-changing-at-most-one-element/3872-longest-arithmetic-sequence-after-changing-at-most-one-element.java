class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int [] left = new int[n];
        int [] right = new int[n];

        int d = nums[1] - nums[0];
        int c = 2;

        left[0] = 1;

        for(int i=1;i<n;i++) {

            if((nums[i] - nums[i-1])==d) {

                left[i] = c;
                c++;
            }else {
                d= (nums[i] - nums[i-1]);
                c = 2;
                left[i] = c++;
            }
        }

        
        right[n-1] = 1;
        d = nums[n-2] - nums[n-1];
        c = 2;

        for(int i=n-2; i>=0; i--) {

            if((nums[i] - nums[i+1]) == d ) {
                right[i] = c;
                c++;
            }else {

                d = (nums[i] - nums[i+1]);
                c = 2;
                right[i] = c++;
            }
        }


        int max = 3;

        max = Math.max(max, right[1] + 1);
        max = Math.max(max, left[n-2] + 1);

        for(int i=1; i<n-1; i++) {

            max = Math.max(max, left[i-1] + 1);
            max = Math.max(max, right[i+1] + 1);

            if((nums[i+1] - nums[i-1])%2 == 0) {

                int diff = (nums[i+1] - nums[i-1])/2;           

                int p = 1;
                int q = 1;

                if (i >= 2 && nums[i-1] - nums[i-2] == diff) {
                    p = left[i-1];
                }

                if (i+2 < n && nums[i+2] - nums[i+1] == diff) {
                    q = right[i+1];
                }

                max = Math.max(max, p + q + 1);
            

                // if(i>=2 && i<= (n-3)) {

                //     if((nums[i-1]-nums[i-2] == diff) && (nums[i+2]-nums[i+1]==diff)) {

                //         max = Math.max (max, (left[i-1]+right[i+1]+1));
                //     }
                   
                // }else 
                // if (i == 1) {
                //     if (nums[i+2] - nums[i+1] == diff) {
                //         max = Math.max(max, left[i-1] + right[i+1] + 1);
                //     }
                // }
                // else if (i == n-2) {
                //     if (nums[i-1] - nums[i-2] == diff) {
                //         max = Math.max(max, left[i-1] + right[i+1] + 1);
                //     }
                // }
            }
        }

        // System.out.println(Arrays.toString(left));
        // System.out.println(Arrays.toString(right));

        return max;

    }
}