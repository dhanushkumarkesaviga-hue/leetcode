class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int togas =0 ; int tocost =0;
        for(int i=0;i<gas.length;i++){
            togas+=gas[i];
        }   for(int i=0;i<gas.length;i++){
            tocost+=cost[i];
        }
        if(togas<tocost){
            return -1;
        } int start =0;
        int curgas=0;
        for(int i=0;i<gas.length;i++){
            curgas=curgas+ gas[i]-cost[i];
if(curgas<0){
    start =i+1;
    curgas=0;
}
        }
   return start; }
}