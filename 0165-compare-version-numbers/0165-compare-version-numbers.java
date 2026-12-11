class Solution {
  public int compareVersion(String version1, String version2) {
String [] v1 = version1.split("\\.");
    String [] v2 = version2.split("\\.");
    List<Integer> list1 = new ArrayList<>();
       List<Integer> list2 = new ArrayList<>();
       for(int i=0;i<v1.length;i++){
        list1.add(Integer.parseInt(v1[i]));
       }
        for(int i=0;i<v2.length;i++){
        list2.add(Integer.parseInt(v2[i]));
       }
    if(v1.length<v2.length){
      int r=  v2.length-v1.length;
      for(int j=0;j<r;j++){
        list1.add(0);
      }}else  if(v2.length<v1.length){
      int r=  v1.length-v2.length;
      for(int j=0;j<r;j++){
        list2.add(0);
      }
    } int g=0;
    while(g<list1.size()){
if(list1.get(g)<list2.get(g)){
    return -1;
}else if(list2.get(g)<list1.get(g)){return 1;
}g++;
    }

   
    return 0;
  }
}