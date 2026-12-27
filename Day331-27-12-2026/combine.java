class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        recurse(1 , n , k , list);
        return ans ;
    }

    void recurse(int i , int n , int k , ArrayList<Integer> list ){
        if(list.size()== k ){
            ArrayList<Integer> ls = new ArrayList<>(list);
            ans.add(ls);
            return;
        }

        // if(i> n) return ;

        for(int s = i ; s <= n ; s++){
            list.add(s);
            recurse(s+1 , n , k , list);
            list.remove(list.size()-1);
        }
    }
}
