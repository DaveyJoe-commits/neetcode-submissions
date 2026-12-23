class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int scolor = image[sr][sc];
        Set<List<Integer>> visited = new HashSet<>();
        btfill(image, sr,sc,color,scolor,visited);
        return image;
    }

    public void btfill(int[][] image, int sr, int sc, int color, int scolor, Set<List<Integer>> visited){
        if(sr < 0 || sc < 0 || sr > image.length - 1 || sc > image[0].length - 1 || image[sr][sc]!=scolor || visited.contains(new ArrayList<>(List.of(sr,sc))))
            return;
        
        if(image[sr][sc] == scolor)
            image[sr][sc] = color;
        visited.add(new ArrayList<>(List.of(sr,sc)));
        btfill(image, sr+1,sc,color,scolor,visited);
        btfill(image, sr-1,sc,color,scolor,visited);
        btfill(image, sr,sc+1,color,scolor,visited);
        btfill(image, sr,sc-1,color,scolor,visited);
        visited.remove(new ArrayList<>(List.of(sr,sc)));
        return;
    }
}