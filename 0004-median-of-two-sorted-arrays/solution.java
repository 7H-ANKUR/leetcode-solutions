class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        ArrayList<Integer> merge= new ArrayList<>();
        int i=0;
        int j=0;
        double med;
        while(i<nums1.length && j<nums2.length){
            if(nums1[i]<nums2[j]){
                merge.add(nums1[i]);
                i++;
            }
            else{
                merge.add(nums2[j]);
                j++;
            }
        }
        while(i<nums1.length){
            merge.add(nums1[i]);
            i++;
        }
        while(j<nums2.length){
            merge.add(nums2[j]);
            j++;
        }
        int n=merge.size();
        if(n % 2==0){
            med=((merge.get(n/2))+(merge.get(n/2)-1))/2.0;
        }else{
            med=merge.get(n/2);
        }
        
        return med;

    
        
    }
}