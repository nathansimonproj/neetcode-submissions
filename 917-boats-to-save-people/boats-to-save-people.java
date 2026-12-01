class Solution {
    public int numRescueBoats(int[] people, int limit) {
        

        int l = 0;
        int r = people.length - 1;
        int boats = 0;

        Arrays.sort(people);

        while(l <= r) {

            int curr = people[l] + people[r];

            if(curr <= limit) {
                l++;
            }

            boats++;
            r--;
        }

        return boats;   
    }


    /*

        peple[i] = weight of ith person

        infinite number of boats

        limit weight

        sort the input 

        try the lowest and the highest person

        if greater, then the higher person needs their own boat, assign and move on

        move l and r ptrs closer to each other

    */
}