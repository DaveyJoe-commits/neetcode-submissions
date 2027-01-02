class PrefixTreeNode{
    Map<Character, PrefixTreeNode> children = new HashMap<>();
    boolean word = false;

    public PrefixTreeNode(){

    }
}

class PrefixTree {

    PrefixTreeNode root;

    public PrefixTree() {
        root = new PrefixTreeNode();
    }

    public void insert(String word) {
        PrefixTreeNode curr = root;
        for(char c : word.toCharArray()){
            if(curr.children.get(c)==null)
                curr.children.put(c, new PrefixTreeNode());
            curr = curr.children.get(c);
        }
        curr.word = true;
    }

    public boolean search(String word) {
        PrefixTreeNode curr = root;
        for(char c : word.toCharArray()){
            if(curr.children.get(c)==null)
                return false;
            curr = curr.children.get(c);
        }
        return curr.word;
    }

    public boolean startsWith(String prefix) {
        PrefixTreeNode curr = root;
        for(char c : prefix.toCharArray()){
            if(curr.children.get(c)==null)
                return false;
            curr = curr.children.get(c);
        }
        return true;
    }
}
